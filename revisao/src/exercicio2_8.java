import java.util.Scanner;

import java.util.Locale;
public class exercicio2_8 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Double xa, xb, gst;

        System.out.println("Digite os quilometros percorridos: ");
        xa = sc.nextDouble();
        System.out.println("Digite a quantidade de gasolina gasta: ");
        xb = sc.nextDouble();
    
        gst = xa / xb;

        System.out.printf("O gasto médio de gasolina por quilometro é %.3f%n", gst);
    sc.close();
    }
}
