import java.util.Scanner;  

public class UnitConverter {

    // Method to convert kilometers to miles
    public static double convertKmToMiles(double km) {
        double km2miles = 0.621371;
        double miles = km * km2miles;
        return miles;
    }

    public static void main(String[] args) {

       
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter the distance in kilometers: ");
        double km = sc.nextDouble();


        double miles = convertKmToMiles(km);

        
        System.out.println("Distance in miles: " + miles);


        sc.close();
    }
}