import java.util.Scanner;

import java.util.Locale;
public class exercicio2_7 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Double  xb, h, vt;

        System.out.println("Digite o nome da pessoa: ");
        String xa = sc.nextLine();
        System.out.println("Digite o valor recebido por hora: ");
        xb = sc.nextDouble();
        System.out.println("Digite a quantidade de horas trabalhadas: ");
        h = sc.nextDouble();

        vt = xb * h;

        System.out.printf("O total do pagamento será de %.2f%n", vt);
    
    sc.close();
    }
}
