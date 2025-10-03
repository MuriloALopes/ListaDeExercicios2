import java.util.Scanner;

import java.util.Locale;
public class exercicio2_3 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in); 

        Double  xb, yb, med;

        System.out.println("Dados da primeira pessoa: ");
        System.out.println("Digite o nome da pessoa: ");
        String xa = sc.nextLine();
        
        System.out.println("Digite a idade da pessoa: ");
        xb = sc.nextDouble();
        sc.nextLine();

        System.out.println("Dados da segunda pessoa: ");
        System.out.println("Digite o nome da pessoa: ");
        String ya = sc.nextLine(); 
        
        System.out.println("Digite a idade da pessoa: ");
        yb = sc.nextDouble();
    
      med = (xb + yb) / 2;

       System.out.printf("A média das idades de " + xa + " e de " + ya + "é igual a %.1f%n", med);

        sc.close();
    }
}
