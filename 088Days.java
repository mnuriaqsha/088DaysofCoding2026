import java.util.Scanner;

public class Day88 {
    static void status(String a, boolean n, int u){    
        
        System.out.println("Nama: "+a);
        System.out.println("Umur: "+u);
        if (u>=18 && u<=40) {
            System.out.println("Dewasa");
            n = true;
        } else if (u>=41 && u<=99){
            System.out.println("Tua");
            n = true;
        } else if (u>=0 && u <=17){
            System.out.println("Kid");
            n = true;
    } else {
        System.out.println("Kagak ada");
    }
        System.out.println("Hidup? : "+n);
    }
    
    public static void main (String []args){
        Scanner hi = new Scanner (System.in);
        String a;
        int u;
        boolean n = false;
        
        System.out.print("Masukkan nama: ");
        a = hi.nextLine();
        System.out.print("Masukkan umur: ");
        u = hi.nextInt();
        
        status(a, n, u);
        
    }
    
}
