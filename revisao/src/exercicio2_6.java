import java.util.Scanner;

import java.util.Locale;
public class exercicio2_6 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Double xa, PI;

        System.out.println("Digite o valor do raio do circulo: ");
        xa = sc.nextDouble();

        PI = Math.PI * xa * xa;

        System.out.printf("A área do circulo é %.3f%n", PI);
    
    sc.close();
    }
}
