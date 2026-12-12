import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Select the vehicle: ");
        System.out.println("1. E-Scooter");
        System.out.println("2. E-Bike");
        System.out.println("Enter the number: ");

        int number = sc.nextInt();
        sc.nextLine();

        if (number != 1 && number != 2){
            System.out.println("Invalid Selection");
            return;
        }

        System.out.println("Enter Your Vehicle ID: ");
        String vehicleID = sc.nextLine();
        System.out.println("Enter Your Defect: ");
        String defect = sc.nextLine();
        System.out.println("Enter Your Location: ");
        String location = sc.nextLine();

        if  (number == 1){
            ScooterReport scooter = new ScooterReport(vehicleID, defect, location);
            scooter.displayInfo();
        } else if  (number == 2){
            EBikeReport bike = new EBikeReport(vehicleID, defect, location);
            bike.displayInfo();
        } else {
            System.out.println("Invalid Selection");
        }

    }
}
