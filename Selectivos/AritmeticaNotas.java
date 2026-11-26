import java.util.Scanner;

public class AritmeticaNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(String.valueOf("Ingrese nota parcial 1"));
        double N1 = sc.nextDouble();

        while (N1 < 0  ||  N1 > 10) {
            System.out.println(String.valueOf("La nota no puede menor que 0 ni mayor a 10"));
            System.out.println(String.valueOf("Ingrese nota parcial 1"));
            N1 = sc.nextDouble();
        }
        System.out.println(String.valueOf("Ingrese nota parcial 2"));
        double N2 = sc.nextDouble();
        while (N2 < 0  ||  N2 > 10) {
            System.out.println(String.valueOf("La nota no puede menor que 0 ni mayor a 10"));
            System.out.println(String.valueOf("Ingrese nota parcial 2"));
            N2 = sc.nextDouble();
        }
        System.out.println(String.valueOf("Ingrese nota parcial 3"));
        double N3 = sc.nextDouble();
        while (N3 < 0  ||  N3 > 10) {
            System.out.println(String.valueOf("La nota no puede menor que 0 ni mayor a 10"));
            System.out.println(String.valueOf("Ingrese nota parcial 3"));
            N3 = sc.nextDouble();
        }
        double P = (N1*0.30) + (N2*0.30) + (N3*0.40);
        if (P >= 7) {
            System.out.println("El estudiante aprueba y su promedio es:" + P);
        } else {
            System.out.println("El estudiante no aprueba y su promedio es:" + P);
        }
        sc.close();
    }
}
