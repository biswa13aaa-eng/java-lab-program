import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        float base, height;
        double areaCm, areaInch;

        System.out.print("Enter base in cm: ");
        base = sc.nextFloat();

        System.out.print("Enter height in cm: ");
        height = sc.nextFloat();

        areaCm = 0.5 * base * height;
        areaInch = areaCm / (2.54 * 2.54);

        System.out.println("Area in sq inches = " + areaInch);
        System.out.println("Area in sq cm = " + areaCm);

        sc.close();
    }
}