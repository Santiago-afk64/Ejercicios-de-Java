import java.util.Scanner;

public class SumaAritmetica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese dato 1");
        double dato1 = sc.nextDouble();
        System.out.println("Ingrese dato 2");
        double dato2 = sc.nextDouble();
        System.out.println("Ingrese dato 3");
        double dato3 = sc.nextDouble();
        System.out.println("Ingrese dato 4");
        double dato4 = sc.nextDouble();

        double suma = dato1 + dato2 + dato3 + dato4;
        double mediaAritmetica = suma / 4;

        System.out.println("La suma es: " + suma);
        System.out.println("La media aritmetica: " + mediaAritmetica);

        sc.close();
    }
}