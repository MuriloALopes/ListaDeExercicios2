import java.util.Scanner;

import java.util.Locale;
public class exercicio2_10 {

    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a duração em segundos: ");
        int totseg = sc.nextInt();

        int horas = totseg / 3600;
        int segres = totseg % 3600;
        int min = segres / 60;
        int segfin = segres % 60;

        System.out.printf("%d:%d:%d%n", horas, min, segfin);


    
    sc.close();
    }
}
