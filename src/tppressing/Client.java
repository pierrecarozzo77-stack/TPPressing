package tppressing;
import java.util.Objects;

/*
* LE HOUEROU Mael
* CAROZZO Pierre
*/

public class Client { //ceci est la classe Client elle permet d'enregistrer un client 
    private String nom;
    private String tel;
    private String email;

    public Client(String nom, String tel) {
        this.nom = nom;
        this.tel = tel;
        this.email = null;
    }

    public Client(String nom, String tel, String email) {
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }

    // MODIFICATION : Ajout des getters pour accéder aux attributs privés depuis l'extérieur
    public String getNom() { return nom; }
    public String getTel() { return tel; }
    public String getEmail() { return email; }

    public String toString() {
        String s = "Client : " + nom + ", tel. " + tel;
        if (email != null) {
            s += ", email : " + email;
        }
        return s;
    }

    public boolean placerApres(Client autre) {
        int cmp = nom.compareTo(autre.nom);
        if (cmp == 0) {
            cmp = tel.compareTo(autre.tel);
        }
        return cmp > 0;
    }

    public String versFichier() {
        String s = nom + ":" + tel;
        if (email != null) {
            s += ":" + email;
        }
        return s;
    }
}

