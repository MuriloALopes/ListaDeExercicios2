import java.util.Scanner;

import java.util.Locale;
public class exercicio2_4 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in); 
    
        Double xa, xb, SUM;

        System.out.println("Digite o valor 1: ");
        xa = sc.nextDouble();
        
        System.out.println("Digite o valor 2: ");
        xb = sc.nextDouble();

        SUM = xa + xb;

        System.out.printf("SOMA é " + SUM);
        sc.close();
    }
}
