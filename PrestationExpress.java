/**
* LE HOUEROU Mael
* CAROZZO Pierre
*/
package tppressing;
 
/**
*
* @author pierr
*/
public class PrestationExpress extends Prestation {
 
    private boolean repassage; // true si le vêtement doit être repassé
 
    public PrestationExpress(char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }
 
    public String toString() {
        if (this.repassage == true) {
            String s = ("Le vetement doit etre repasse");
            return s;
        } else {
            return ("Le vetement ne doit pas etre repasse");
        }
    }
    public double prixRepassage(double[][] tabTarifs) {
        return repassage ? tabTarifs[3][indiceCategorie()] : 0;
    }
}

