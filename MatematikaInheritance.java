
package latihan;

// @author Dimas Indrawijaya
 
public class MatematikaInheritance {
    public static void main(String[] args) {
        Matematika2 mtk = new Matematika2();
        
        mtk.setPertambahan(20, 10);
        System.out.println("Pertambahan : 20 + 10 = " + mtk.getHasil());
        
        mtk.setPengurangan(10, 5);
        System.out.println("Pengurangan : 10 - 5 = " + mtk.getHasil());
        
        mtk.setPerkalian(10, 3);
        System.out.println("Perkalian   : 10 * 3 = " + mtk.getHasil());
        
        mtk.setPembagian(20, 2);
        System.out.println("Pembagian   : 20 / 2 = " + mtk.getHasil());
        
        mtk.setModulus(20, 2);
        System.out.println("Modulus     : 20 % 2 = " + mtk.getHasil());
    }
}
