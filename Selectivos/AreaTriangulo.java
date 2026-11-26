import java.util.Scanner;

public class AreaTriangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese valor a:");
        int a = sc.nextInt();
        System.out.println("Ingrese valor b:");
        int b = sc.nextInt();

        if (a > 0 && b > 0) {
            int Area = (b * a) / 2;
            System.out.println("El area es:" + Area);
        }else{
            System.out.println("Error: Ingrese almenos un valor");
        }
        sc.close();
    }
}
