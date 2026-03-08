
package latihan;

// @author Dimas Indrawijaya
 
public class KonversiSuhu {
    protected double konversi;
    
    void celciusToFahrenheit(double celcius) {
        this.konversi = (celcius * 9/5) + 32;
    }
    
    void celciusToReamur(double celcius) {
        this.konversi = celcius * 4/5;
    }
    
    double getHasilKonversi() {
        return konversi;
    }
}
