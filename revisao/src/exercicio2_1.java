import java.util.Scanner;

import java.util.Locale;
public class exercicio2_1 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Double xa, xb, areax, areaqua, pref;

        System.out.println("Digite a altura do terreno: ");
        xa = sc.nextDouble();
        
        System.out.println("Digite o comprimento do terreno: ");
        xb = sc.nextDouble();
        
        System.out.println("Digite o valor do metro quadrado do terreno:");
        areax = sc.nextDouble();

        areaqua = xa * xb;

        pref = areax * areaqua;

        System.out.printf("Área do terreno é = %.2f%n", areaqua);

        System.out.printf("O valor do terreno é = %.2f%n", pref);

        sc.close();
    }
}
