import java.util.Scanner;

public class AreaRectangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el valor de la altura:");
        double h = sc.nextDouble();
        System.out.println("Ingrese valor de la base:");
        double g = sc.nextDouble();

        if (h > 0 && g > 0) {
            double area = h * g;
            System.out.println("El area es:" + area);
        }else{
            System.out.println("Error:Ingrese valores");
        }
        sc.close();
    }    
}
