import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Vehicle ID: ");
        String vehicleID = sc.nextLine();
        System.out.println("Enter Your Defect: ");
        String defect = sc.nextLine();
        System.out.println("Enter Your Location: ");
        String location = sc.nextLine();

        ScooterReport scooter = new ScooterReport(vehicleID, defect, location);
        scooter.displayInfo();

    }
}
