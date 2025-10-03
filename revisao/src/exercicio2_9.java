import java.util.Scanner;

import java.util.Locale;
public class exercicio2_9 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);
        Double va, vb, vc, aq, at, ar;

        System.out.println("Digite o valor A: ");
        va = sc.nextDouble();
        System.out.println("Digite o valor B: ");
        vb = sc.nextDouble();
        System.out.println("Digite o valor C: ");
        vc = sc.nextDouble();

       aq = va * va;

       at = (va * vb) / 2;

       ar = (va + vb) * vc /2;

       System.out.printf("ÁREA DO QUADRADO: %.4f%n", aq);
       System.out.printf("ÁREA DO TRIANGULO: %.4f%n", at);
       System.out.printf("ÁREA DO TRAPEZIO: %.4f%n", ar);
    
    sc.close();
    }
}
