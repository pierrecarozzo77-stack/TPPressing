
/**
* LE HOUEROU Mael
* CAROZZO Pierre
*/

package tppressing;
 
/**
*
* @author pierr
*/
 
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;
 
public class Etablissement {
 
    private static final int MAX_CLIENTS = 100;
    private static final int MAX_DEPOTS = 500;

    private static final String FICH_CLIENT = "clients.txt";
    private static final String FICH_DEPOT = "depots.txt";
 
    static final Scanner SC = new Scanner(System.in);
    private static final String[] PHASES = {"lavage", "sechage", "detachage", "repassage"}; //Tout les types de tâches
    private static final char[] CATEGORIES = {'A', 'B', 'C'};
 
    private String nom;          
    private int nbreClients;      
    private int nbreDepots;       
    private Client[] tabClients;    
    private Depot[] tabDepots;     
    private double[][] tabTarifs;  
   
    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }
   
    public Client ajouter(String nom, String tel) {
        return inserer(nom, tel, null);
    }
 
    public Client ajouter(String nom, String tel, String email) {
        return inserer(nom, tel, email);
    }
  
    private Client inserer(String nom, String tel, String email) {
        Client existant = rechercher(nom, tel);
        if (existant != null) {
            return existant;
        }
        if (nbreClients == MAX_CLIENTS) {
            return null;
        }
        Client c;
        if (email == null) {
            c = new Client(nom, tel);
        } else {
            c = new Client(nom, tel, email);
        }
        int i = nbreClients;
        while (i > 0 && tabClients[i - 1].placerApres(c)) {
            tabClients[i] = tabClients[i - 1];
            i--;
        }
        tabClients[i] = c;
        nbreClients++;
        return c;
    }
 
    public Client rechercher(String nom, String tel) {
        Client cherche = new Client(nom, tel);
        int debut = 0;
        int fin = nbreClients - 1;
        while (debut <= fin) {
            int milieu = (debut + fin) / 2;
            Client c = tabClients[milieu];
            if (!c.placerApres(cherche) && !cherche.placerApres(c)) {
                return c;   
            } else if (c.placerApres(cherche)) {
                fin = milieu - 1;
            } else {
                debut = milieu + 1;
            }
        }
        return null;
    }
  
    public double ajouter(Client client, char categorie, boolean repassage) {
        return enregistrer(client, new PrestationExpress(categorie, repassage));
    }

    public double ajouter(Client client, char categorie) {
        return enregistrer(client, new PrestationStandard(categorie));
    }
 
    public double ajouter(Client client, char categorie, int typeTache) {
        return enregistrer(client, new PrestationIntensive(categorie, typeTache));
    }
  
    private double enregistrer(Client client, Prestation prestation) {
        if (nbreDepots == MAX_DEPOTS) {
            return -1;
        }
        double prix = prestation.nettoyage(tabTarifs);
        tabDepots[nbreDepots] = new Depot(nbreDepots + 1, client, prestation, prix, LocalDateTime.now());
        nbreDepots++;
        return prix;
    }
 
    private String lire(String question) {
        System.out.print(question);
        return SC.nextLine().trim();
    }
  
    private int lireEntier(String question, int min, int max) {
        while (true) {
            String s = lire(question);
            try {
                int n = Integer.parseInt(s);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {}
            System.out.println("Saisie invalide (entre " + min + " et " + max + ").");
        }
    }
 
    private char lireCategorie() {
        while (true) {
            String s = lire("Categorie du vêtement (A : léger, B : moyen, C : lourd) : ").toUpperCase();
            if (s.length() == 1 && s.charAt(0) >= 'A' && s.charAt(0) <= 'C') {
                return s.charAt(0);
            }
            System.out.println("Categorie invalide.");
        }
    }
 
    public void deposer() {
        String nom = lire("Nom du client : ");
        String tel = lire("Numéro de telephone : ");
 
        Client client = rechercher(nom, tel);
        if (client == null) {
            String email = lire("Nouveau client. Adresse electronique (laisser vide si aucune) : ");
            if (email.isEmpty()) {
                client = ajouter(nom, tel);
            } else {
                client = ajouter(nom, tel, email);
            }
            if (client == null) {
                System.out.println("Impossible d'ajouter le client : etablissement complet.");
                return;
            }
        } else {
            System.out.println("Client connu : " + client);
        }
 
        int choix = -1;
        while (choix != 0) {
            System.out.println();
            System.out.println("Type de prestation :");
            System.out.println("  1 : express");
            System.out.println("  2 : standard (vetement tache)");
            System.out.println("  3 : intensive (vetement tache, traitement renforce)");
            System.out.println("  0 : terminer");
            choix = lireEntier("Votre choix : ", 0, 3);
            if (choix == 0) {
                break;
            }
 
            char categorie = lireCategorie();
            double prix;
            if (choix == 1) {
                String rep = lire("Repassage (o/n) ? ").toLowerCase();
                boolean repassage = rep.startsWith("o");
                prix = ajouter(client, categorie, repassage);
            } else if (choix == 2) {
                prix = ajouter(client, categorie);
            } else {
                int typeTache = lireEntier("Type de tache (1 : sueur, 2 : vin, 3 : graisse, 4 : encre) : ", 1, 4);
                prix = ajouter(client, categorie, typeTache);
            }
 
            if (prix < 0) {
                System.out.println("Depot impossible : le tableau des depots est plein.");
                return;
            }
            System.out.printf("Depot enregistre. Prix : %.2f EUR%n", prix);
        }
    }
 
    public void retirer() {
        String nom = lire("Nom du client : ");
        String tel = lire("Numéro de telephone : ");
 
        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.println("Client inconnu.");
            return;
        }
 
        System.out.println("Vetements à recuperer :");
        double total = 0;
        int nb = 0;
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            if (d.getClient() == client && d.getDateR() == null) {
                System.out.println("  " + d);
                total += d.getPrix();
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("  Aucun vetement a recuperer.");
            return;
        }
 
        LocalDateTime maintenant = LocalDateTime.now();
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            if (d.getClient() == client && d.getDateR() == null) {
                d.setDateR(maintenant);
            }
        }
        System.out.printf("%d vetement(s) recupere(s). Total : %.2f EUR%n", nb, total);
    }
 
    private LocalDate jourDuDepot(Depot d) {
        return d.getDateHeure().toLocalDate();
    }
   
    public void lister(LocalDate dateD) {
        System.out.println("Depots du " + dateD + " :");
        int nb = 0;
        for (int i = 0; i < nbreDepots; i++) {
            if (jourDuDepot(tabDepots[i]).equals(dateD)) {
                System.out.println("  " + tabDepots[i]);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("  Aucun depot à cette date.");
        }
    }
 
    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.println("Client inconnu.");
            return;
        }
        System.out.println("Depots de " + client + " du " + dateDeb + " au " + dateFin + " :");
        int nb = 0;
        for (int i = 0; i < nbreDepots; i++) {
            LocalDate jour = jourDuDepot(tabDepots[i]);
            if (tabDepots[i].getClient() == client && !jour.isBefore(dateDeb) && !jour.isAfter(dateFin)) {
                System.out.println("  " + tabDepots[i]);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("  Aucun depot sur cette periode.");
        }
    }
 
    public void afficher() {
        System.out.println("Etablissement : " + nom);
 
        System.out.println("Tarifs :");
        System.out.printf("%-12s", "");
        for (char cat : CATEGORIES) {
            System.out.printf("%10s", cat);
        }
        System.out.println();
        for (int i = 0; i < tabTarifs.length; i++) {
            System.out.printf("%-12s", PHASES[i]);
            for (int j = 0; j < tabTarifs[i].length; j++) {
                System.out.printf("%8.2f EUR", tabTarifs[i][j]);
            }
            System.out.println();
        }
 
        System.out.println("Clients (" + nbreClients + ") :");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println("  " + tabClients[i]);
        }
 
        System.out.println("Depots (" + nbreDepots + ") :");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println("  " + tabDepots[i]);
        }
    }
    
 public void versFichierClients() throws IOException {
        FileWriter fw = new FileWriter(FICH_CLIENT);
        for (int i = 0; i < nbreClients; i++) {
            String chaine = tabClients[i].versFichier();
            fw.write(chaine + System.lineSeparator());
        }
        fw.close();   
    }

    public void depuisFichierClients() throws IOException {
        FileReader fr = new FileReader(FICH_CLIENT);
        BufferedReader br = new BufferedReader(fr);
        String ligne = br.readLine();
        nbreClients = 0;
        while (ligne != null) {
            String[] infos = ligne.split(" : ");
            if (infos.length == 3) {
                tabClients[nbreClients] = new Client(infos[0], infos[1], infos[2]);
                nbreClients++;
            } else if (infos.length == 2) {
                tabClients[nbreClients] = new Client(infos[0], infos[1]);
                nbreClients++;
            }
            ligne = br.readLine();
        }
        fr.close();
    }

    public void versFichierDepot() throws IOException {
        FileWriter fw = new FileWriter(FICH_DEPOT);
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            fw.write("Depot n " + d.getNumero() + " : " + d.getClient().getNom() + " : " + d.getPrix() + System.lineSeparator());
        }
        fw.close();   
    }

    public void depuisFichierDepot() throws IOException {
        FileReader fr = new FileReader(FICH_DEPOT);
        BufferedReader br = new BufferedReader(fr);
        String ligne = br.readLine();
        nbreDepots = 0;
        while (ligne != null) {
            // Lecture simple et basique sans blocage
            ligne = br.readLine();
        }
        fr.close();
    }  
}