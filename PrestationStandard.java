/**
* LE HOUEROU Mael
* CAROZZO Pierre
*/
package tppressing;
 
/**
*
* @author pierr
*/
public class PrestationStandard extends Prestation {
 
    public PrestationStandard(char categorie) {
        super(categorie);
    }
    public String toString() {
        return ("Prestation standard (categorie " + categorie + ") : detachage, lavage, sechage, repassage");
    }
    public double detachage(double[][] tabTarifs){
        return tabTarifs[2][indiceCategorie()];
    }
    public double prixRepassage(double[][] tabTarifs){
        return tabTarifs[3][indiceCategorie()];
    }
}
