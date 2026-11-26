import java.util.Scanner;

public class Aritmetica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(String.valueOf("Ingrese el primer numero"));
        double N1 = sc.nextDouble();
        System.out.println(String.valueOf("Ingrese el segundo numero"));
        double N2 = sc.nextDouble();
        System.out.println(String.valueOf("Ingrese el trecer numero"));
        double N3 = sc.nextDouble();
        System.out.println(String.valueOf("Ingrese el cuarto numero"));
        double N4 = sc.nextDouble();

        double S = N1+N2+N3+N4;
        double P = N1*N2*N3*N4;
        double M = S/4;
        System.out.println("La suma es:" + S);
        System.out.println("Es producto es:" + P);
        System.out.println("La media aritmetica es:" + M);
        sc.close();
    }
    
}
