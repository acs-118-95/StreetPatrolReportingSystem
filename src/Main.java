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

        if (number == 4){
            manager.viewReports();
            return;
        }



        System.out.println("Enter Your Vehicle ID: ");
        String vehicleID = sc.nextLine();

        if (manager.isDuplicate(vehicleID)){
            System.out.println("Vehicle ID already exists.");
            return;
        }

        if (number == 1){
            ScooterReport.defectTypes();
        } else{
            EBikeReport.defectTypes();
        }

        System.out.println("Enter Your Defect: ");
        int defectnum = sc.nextInt();
        sc.nextLine();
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

        if (number == 1) {
            defect = scooterDefects[defectnum - 1];
        } else {
            defect = bikeDefects[defectnum - 1];
        }

        if (defectnum == 10) {
            System.out.println("Please describe the issue:");
            defect = sc.nextLine();
        }

        System.out.println("Enter Your Location: ");
        String location = sc.nextLine();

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
