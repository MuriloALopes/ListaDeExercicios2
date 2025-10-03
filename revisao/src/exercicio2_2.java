import java.util.Scanner;

import java.util.Locale;
public class exercicio2_2 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);
    
        Double xa, xb, area, perim, diagon;
        System.out.println("Digite a altura do terreno: ");
        xa = sc.nextDouble();
        
        System.out.println("Digite o comprimento do terreno: ");
        xb = sc.nextDouble();

        area = xa * xb;

        perim = 2 * (xa + xb);

        diagon = Math.sqrt(Math.pow(xa, 2) + Math.pow(xb, 2));

        System.out.printf("Área do terreno é = %.4f%n", area);

        System.out.printf("Área do terreno é = %.4f%n", perim);

        System.out.printf("Área do terreno é = %.4f%n", diagon);
    
        sc.close();
    }
}
