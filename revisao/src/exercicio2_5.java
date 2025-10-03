import java.util.Scanner;

import java.util.Locale;
public class exercicio2_5 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);
        
        Double xa, xb, qunt, troco;
        
        System.out.println("Digite o valor: ");
        xa = sc.nextDouble();
        
        System.out.println("Digite o total comprado: ");
        qunt = sc.nextDouble();

        System.out.println("Digite o pagamento: ");
        xb = sc.nextDouble();

        troco = xb - (xa * qunt); 

        System.out.printf("Troco é = %.2f%n", troco);

        sc.close();
    }
}
