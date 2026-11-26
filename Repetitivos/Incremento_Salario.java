import java.util.Scanner;

public class Incremento_Salario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double S = sc.nextDouble();
        int A = sc.nextInt();

        S = 1500;
        A = 1;
        while (A <= 6) {
            S = S * 1.10;

            System.out.println(String.valueOf("Salario al finalizar el año ") + String.valueOf(A) + String.valueOf(": $") + String.valueOf(S));
            A = A + 1;
        }
        System.out.println(String.valueOf("Salario final despues de 6 años: $") + String.valueOf(S));
        sc.close();
    }
    
}
