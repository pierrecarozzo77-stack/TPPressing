/*
- LE HOUEROU Mael
- CAROZZO Pierre
 */
package tppressing;

import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author pierr
 */
public class TPPressing {
    public static void main(String[] args) throws IOException {
        
        // Creation automatique des fichiers s'ils n'existent pas encore sur l'ordinateur
        new FileWriter("clients.txt", true).close();
        new FileWriter("depots.txt", true).close();

        double[][] tarifs = {
            {8, 12, 14},          // lavage
            {4, 4.20, 4.40},      // sechage
            {3, 4.50, 5.25},      // detachage
            {5, 5, 8}             // repassage
        };
        
        Etablissement pressing = new Etablissement("Pressing Express", tarifs);

        // Chargement des fichiers texte au demarrage
        pressing.depuisFichierClients();
        pressing.depuisFichierDepot();
        System.out.println("Donnees chargees avec succes depuis les fichiers.");

        // Tests de la classe Client
        /*Client c1 = new Client("Dupont", "0612345678");
        Client c2 = new Client("Martin", "0698765432", "martin@mail.fr");
        System.out.println(c1);
        System.out.println(c2);

        // Tests des prestations 
        Prestation[] prestations = {
            new PrestationStandard('A'),
            new PrestationExpress('B', true),
            new PrestationExpress('B', false),
            new PrestationStandard('C'),
            new PrestationIntensive('C', 2)
        };
        for (Prestation p : prestations) {
            System.out.println(p);
        }

        // Tests de la gestion des clients
        System.out.println(c2.placerApres(c1));   // Martin apres Dupont : true
        System.out.println(c1.placerApres(c2));   // false
        pressing.ajouter("Martin", "0698765432", "martin@mail.fr");
        pressing.ajouter("Dupont", "0612345678");
        pressing.ajouter("Durand", "0611111111");
        pressing.ajouter("Dupont", "0600000000");
        pressing.ajouter("Dupont", "0612345678");   // doublon : ignore
        System.out.println(pressing.rechercher("Durand", "0611111111"));  // trouve
        System.out.println(pressing.rechercher("Durand", "0699999999"));  // null

        // Tests des depots et du calcul des prix
        Client dupont = pressing.rechercher("Dupont", "0612345678");
        if (dupont != null) {
            double p1 = pressing.ajouter(dupont, 'B', true);    // express B repasse : 21,20
            double p2 = pressing.ajouter(dupont, 'C');          // standard C : 31,65
            double p3 = pressing.ajouter(dupont, 'C', 2);       // intensive C, vin : 35,50
            System.out.printf("Prix : %.2f EUR / %.2f EUR / %.2f EUR%n", p1, p2, p3);
        }
        pressing.afficher();

        // Tests des methodes lister
        java.time.LocalDate aujourdhui = java.time.LocalDate.now();
        pressing.lister(aujourdhui);                                  
        pressing.lister(aujourdhui.minusDays(1));                     
        pressing.lister("Dupont", "0612345678", aujourdhui.minusDays(2), aujourdhui);   
        pressing.lister("Dupont", "0612345678", aujourdhui.minusDays(9), aujourdhui.minusDays(5)); 
        pressing.lister("Inconnu", "000", aujourdhui, aujourdhui);  */  

        // Menu interactif : depots et retraits
        java.util.Scanner sc = Etablissement.SC; //ceci est l'automatisation du TP
        String choix = "";
        while (!choix.equals("0")) {
            System.out.println();
            System.out.println("1 : deposer  2 : retirer  3 : afficher  0 : quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextLine().trim();
            if (choix.equals("1")) {
                pressing.deposer();
            } else if (choix.equals("2")) {
                pressing.retirer();
            } else if (choix.equals("3")) {
                pressing.afficher();
            }
        }

        // Sauvegarde dans les fichiers texte avant de quitter
        pressing.versFichierClients();
        pressing.versFichierDepot();
        System.out.println("Donnees sauvegardees avec succes dans les fichiers. Au revoir !");
    }
}