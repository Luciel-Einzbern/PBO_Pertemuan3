
package latihan;

// @author Dimas Indrawijaya
 
public class DemoKonversiSuhu {
    public static void main(String[] args){
        KonversiSuhu2 konversi = new KonversiSuhu2();
     
        double celcius = 28;
        
        System.out.println("==== Program Konversi Suhu ====");
        System.out.printf("Nilai Suhu : %.2f ", celcius);
        System.out.printf("Celcius\n");
        System.out.println("------------ Konversi ---------");
        konversi.celciusToFahrenheit(celcius);
        System.out.printf("Celcius to Fahrenheit : %.2f\n", konversi.getHasilKonversi());
        
        double fahrenheit = konversi.getHasilKonversi();
                
        konversi.celciusToReamur(celcius);
        System.out.printf("Celcius to Reamur     : %.2f\n", konversi.getHasilKonversi());
        konversi.fahrenheitToReamur(fahrenheit);
        System.out.printf("Fahrenheit to Reamur  : %.2f\n", konversi.getHasilKonversi());
    }  
}
