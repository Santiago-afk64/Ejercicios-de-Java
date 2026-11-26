import java.util.Scanner;

public class Factorial_N {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int X = sc.nextInt();
        int F = sc.nextInt();
        N = 0;
        X = 0;
        F = 0;

        System.out.println(String.valueOf("Ingrese un numero entero"));
        
        if (N < 0) {
            System.out.println(String.valueOf("No existe factorial para numeros negativos"));
        } else {
            X = N;
            F = 1;
            while (X>=1) {
                F = F*X;
                X = X-1;
            }
            System.out.println(String.valueOf("El factorial del numero es:") + String.valueOf(F));
        }
        sc.close();
    }
}
