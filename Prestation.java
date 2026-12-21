/**
* LE HOUEROU Mael
* CAROZZO Pierre
*/
package tppressing;
 
/**
*
* @author pierr
*/
public abstract class Prestation {
 
    char categorie;
 
    public Prestation(char categorie) {
        this.categorie = categorie;
    }
 
 
    protected int indiceCategorie() {
        return categorie - 'A';
    }
 
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][indiceCategorie()];
    }
 
    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][indiceCategorie()];
    }
 
    public double detachage(double[][] tabTarifs) {
        return 0;
    }
 
    public double prixRepassage(double[][] tabTarifs) {
        return 0;
    }
 
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs)
                + detachage(tabTarifs) + prixRepassage(tabTarifs);
    }
 
    public String toString() {
        String s = ("La categorie choisie est " + categorie);
        return s;
    }
}