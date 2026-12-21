/**
* LE HOUEROU Mael
* CAROZZO Pierre
*/
package tppressing;
 
/**
*
* @author pierr
*/
public class PrestationIntensive extends PrestationStandard {
 
    private static final double[] MAJORATIONS = {0.10, 0.20, 0.30, 0.40};
    private static final String[] NOMS_TACHES = {"sueur", "vin", "graisse", "encre"};
 
    private int typeTache;
 
    public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }
 
    public String toString() {
        return ( super.toString()+ " Le type de tache est : "+ typeTache);
    }
    private double majoration(){
        return MAJORATIONS[typeTache -1];
    }
    public double lavage(double[][] tabTarifs){
        return super.lavage(tabTarifs)*(1+majoration());
    }
    public double detachage(double[][] tabTarifs){
        return super.detachage(tabTarifs)*(1+majoration());
    }
}




