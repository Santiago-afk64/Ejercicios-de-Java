import java.util.Scanner;

public class DecimalBinario {
static String concat(Object a, Object b) { return String.valueOf(a) + String.valueOf(b); }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int NUM = sc.nextInt();
        int RES = sc.nextInt();
        String BIN = sc.next();
        NUM = 0;
        RES = 0;
        BIN = "";

        System.out.println(String.valueOf("Ingrese un numero entero decimal no negativo:"));
        NUM = sc.nextInt();
        while (NUM < 0) {
            System.out.println(String.valueOf("El numero debe ser no negativo"));
            System.out.println(String.valueOf("Ingrese un numero entero decimal no negativo:"));
            NUM = sc.nextInt();
        }
        BIN = "";
        if (NUM == 0) {
            BIN = "0";
        } else {
            while (NUM > 0) {
                RES = NUM % 2;
                BIN = concat(String.valueOf(RES), BIN);
                NUM = (int) ((int)Math.floor(NUM / 2));
            }
        }
        System.out.println(String.valueOf("Representacion binaria: ") + String.valueOf(BIN));
        sc.close();
    }
}
