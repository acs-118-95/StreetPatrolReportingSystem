import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Select the vehicle: ");
        System.out.println("1. E-Scooter");
        System.out.println("2. E-Bike");
        System.out.println("3. E-Bike Light");
        System.out.println("4. View All Reports");
        System.out.println("Enter the number: ");

        int number = sc.nextInt();
        sc.nextLine();

        while (number != 1 && number != 2 && number != 3 && number != 4){
            System.out.println("Invalid Selection. Select a valid number.");
            number = sc.nextInt();
            sc.nextLine();
        }

        ReportsManager manager = new ReportsManager();
        manager.loadReports();

        //Displays saved reports
        if (number == 4){
            manager.viewReports();
            return;
        }

        System.out.println("Enter Your Vehicle ID: ");
        String vehicleID = sc.nextLine();

        //Validating user input by not accepting empty spaces
        while (vehicleID.trim().equals("")){
            System.out.println("Invalid Input. Please Enter Your Vehicle ID");
            vehicleID = sc.nextLine();
        }

        //Prevents duplicate reports for the same vehicle
        if (manager.isDuplicate(vehicleID)){
            System.out.println("Vehicle ID already exists.");
            return;
        }

        //Display the defects
        if (number == 1){
            ScooterReport.defectTypes();
        } else{
            EBikeReport.defectTypes();
        }

        //Prompts user to enter defect number
        System.out.println("Enter Your Defect: ");

        int defectnum = sc.nextInt();
        sc.nextLine();

        // Validating the input
        while (defectnum < 1 || defectnum > 10) {
            System.out.println("Invalid selection. Please select a valid number.");
            defectnum = sc.nextInt();
            sc.nextLine();
        }

        String defect;

        String[] scooterDefects = {
                "License plate damage.", "Reflector damage.", "Indicator damage.",
                "Headlight damage.", "Taillight damage.", "Fender damage.", "Tyre damage.",
                "Brake damage.", "Handle misalignment.", "Other."
        };

        String[] bikeDefects = {
                "Basket damage.", "Headlight damage.", "Taillight damage.", "Seat damage.",
                "Pedal damage.", "Reflector damage.", "Tyre damage.", "Brake damage.",
                "Fender damage.", "Other."
        };

        //Selects the defect from the array list
        if (number == 1) {
            defect = scooterDefects[defectnum - 1];
        } else {
            defect = bikeDefects[defectnum - 1];
        }

        if (defectnum == 10) {
            System.out.println("Please describe the issue:");
            defect = sc.nextLine();

            //Validating user input by not accepting empty spaces
            while (defect.trim().equals("")){
                System.out.println("Invalid Input. Please Enter Your Defect");
                defect = sc.nextLine();
            }
        }

        System.out.println("Enter Your Location: ");
        String location = sc.nextLine();

        //Validating user input by not accepting empty spaces
        while (location.trim().equals("")){
            System.out.println("Invalid Input. Please Enter Your Location");
            location = sc.nextLine();
        }

        //Vehicle report is created, and details are displayed and saved
        if  (number == 1){
            ScooterReport scooter = new ScooterReport(vehicleID, defect, location);
            scooter.displayInfo();

            manager.addReport(scooter);
            manager.saveReports();

        } else if (number == 2){
            EBikeReport bike = new EBikeReport(vehicleID, defect, location);
            bike.displayInfo();

            manager.addReport(bike);
            manager.saveReports();

        } else {
            EBikeLightReport bikeLight = new EBikeLightReport(vehicleID, defect, location);
            bikeLight.displayInfo();

            manager.addReport(bikeLight);
            manager.saveReports();
        }

    }
}
