import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        printTypeInfo();
    }

    public static void printTypeInfo() {

        System.out.println("Тип: byte");
        System.out.println("  Розмір: " + Byte.SIZE + " біт (" + Byte.BYTES + " байт)");
        System.out.println("  Мінімальне значення: " + Byte.MIN_VALUE);
        System.out.println("  Максимальне значення: " + Byte.MAX_VALUE);
        System.out.println();

        System.out.println("Тип: short");
        System.out.println("  Розмір: " + Short.SIZE + " біт (" + Short.BYTES + " байт)");
        System.out.println("  Мінімальне значення: " + Short.MIN_VALUE);
        System.out.println("  Максимальне значення: " + Short.MAX_VALUE);
        System.out.println();

        System.out.println("Тип: int");
        System.out.println("  Розмір: " + Integer.SIZE + " біт (" + Integer.BYTES + " байт)");
        System.out.println("  Мінімальне значення: " + Integer.MIN_VALUE);
        System.out.println("  Максимальне значення: " + Integer.MAX_VALUE);
        System.out.println();

        System.out.println("Тип: long");
        System.out.println("  Розмір: " + Long.SIZE + " біт (" + Long.BYTES + " байт)");
        System.out.println("  Мінімальне значення: " + Long.MIN_VALUE);
        System.out.println("  Максимальне значення: " + Long.MAX_VALUE);
        System.out.println();

        System.out.println("Тип: float");
        System.out.println("  Розмір: " + Float.SIZE + " біт (" + Float.BYTES + " байт)");
        System.out.println("  Мінімальне значення: " + Float.MIN_VALUE);
        System.out.println("  Максимальне значення: " + Float.MAX_VALUE);
        System.out.println();

        System.out.println("Тип: double");
        System.out.println("  Розмір: " + Double.SIZE + " біт (" + Double.BYTES + " байт)");
        System.out.println("  Мінімальне значення: " + Double.MIN_VALUE);
        System.out.println("  Максимальне значення: " + Double.MAX_VALUE);
        System.out.println();

        System.out.println("Тип: char");
        System.out.println("  Розмір: " + Character.SIZE + " біт (" + Character.BYTES + " байт)");
        System.out.println("  Мінімальне значення: " + (int) Character.MIN_VALUE);
        System.out.println("  Максимальне значення: " + (int) Character.MAX_VALUE);
        System.out.println();

        System.out.println("Тип: boolean");
        System.out.println("  Розмір: залежить від JVM");
        System.out.println("  Можливі значення: true / false");
        System.out.println();
    }
}
