package rmiClient;

import java.util.Hashtable;
import javax.naming.Context;
import javax.naming.InitialContext;
import metier.Compte;
import rmiService.IBanque;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            System.out.println("CLIENT BANQUE RMI/JNDI ");

            System.out.println("1. Configuration JNDI...");
            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, 
                   "com.sun.jndi.rmi.registry.RegistryContextFactory");
            env.put(Context.PROVIDER_URL, "rmi://localhost:1099");
            

            System.out.println("2. Création contexte JNDI...");
            Context ctx = new InitialContext(env);
            
            System.out.println("3. Recherche du service 'BanqueService'...");
            IBanque banque = (IBanque) ctx.lookup("BanqueService");
            System.out.println("Connecté au serveur via JNDI !");

            System.out.println("\n4. Tests des opérations :");
            System.out.println("--------------------------");

            System.out.println("\n Création de comptes :");
            Compte c1 = new Compte(3001, 5000.0);
            System.out.println("Compte 3001 : " + banque.creerCompte(c1));
            
            Compte c2 = new Compte(3002, 7500.0);
            System.out.println("Compte 3002 : " + banque.creerCompte(c2));
            
            System.out.println("\n Consultation :");
            System.out.println("Compte 3001 : " + banque.getInfoCompte(3001));
            System.out.println("Compte 3002 : " + banque.getInfoCompte(3002));

            System.out.println("\n Test erreur :");
            System.out.println("Compte 9999 : " + banque.getInfoCompte(9999));

            Compte c3 = new Compte(3001, 10000.0);
            System.out.println("Compte 3001 (existant) : " + banque.creerCompte(c3));
            
            System.out.println("\n TESTS TERMINÉS AVEC SUCCÈS !");
            
        } catch (Exception e) {
            System.err.println(" ERREUR CLIENT : " + e.getMessage());
            e.printStackTrace();
        }
    }
}