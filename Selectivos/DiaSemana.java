import java.util.Scanner;

public class DiaSemana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Numero del 1 al 7:");
        int n = sc.nextInt();

        if (n <= 7) {
            if (n == 1) {
                System.out.println("Lunes");
            }
            if (n == 2) {
                System.out.println("Martes");
            }
            if (n == 3) {
                System.out.println("Miercoles");
            }
            if (n == 4) {
                System.out.println("Jueves");
            }
            if (n == 5) {
                System.out.println("Viernes");
            }
            if (n == 6) {
                System.out.println("Sábado");
            }
            if (n == 7) {
                System.out.println("Domingo");
            }
        }else{
            System.out.println("Numero fuera del rango");
        }
        sc.close();
    }
}
