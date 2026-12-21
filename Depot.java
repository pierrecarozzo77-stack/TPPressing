/**
* LE HOUEROU Mael
* CAROZZO Pierre
*/
package tppressing;
import java.time.LocalDateTime;
 
public class Depot {
 
    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD; 
    private LocalDateTime dateR; 
    
    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
      this.num = num;
      this.client = client;
      this.prest = prest;
      this.prix = prix; 
      this.dateD = dateD;
      this.dateR = null;
    }
    
    public int getNumero() {
        return num;
    }
 
    public LocalDateTime getDateHeure() {
        return dateD;
    }
 
    public Client getClient() {
        return client;
    }
 
    public Prestation getPrestation() {
        return prest;
    }

    public double getPrix() {
        return prix;
    }
 
    public LocalDateTime getDateR() {
        return dateR;
    }
 
    public void setDateR(LocalDateTime dateR) { 
        this.dateR = dateR;
    } 

    public String toString() {
        return "Depot n " + num + " du " + dateD + " - " + client + " - " + prest;
    }
}
 