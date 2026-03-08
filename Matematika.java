
package latihan;

// @author Dimas Indrawijaya
 
public class Matematika {
    protected int hasil;
    
    void setPertambahan(int a, int b) {
        this.hasil = a + b;
    }

    void setPengurangan(int a, int b) {
        this.hasil = a - b;
    }

    void setPerkalian(int a, int b) {
        this.hasil = a * b;
    }

    void setPembagian(int a, int b) {
        this.hasil = a / b;
    }
    
    int getHasil(){
        return hasil;
    }  
}

