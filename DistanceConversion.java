import java.util.Scanner;

public class DistanceConversion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        float distanceInFeet;
        double yards, miles;

        System.out.print("Enter distance in feet: ");
        distanceInFeet = sc.nextFloat();

        yards = distanceInFeet / 3;
        miles = yards / 1760;

        System.out.println("Distance in yards = " + yards);
        System.out.println("Distance in miles = " + miles);

        sc.close();
    }
}