public class ScooterReport extends PatrolReport {

    public ScooterReport(String vehicleID, String defect, String location){
        super(vehicleID, defect, location);
    }

    @Override
    public String getVehicleType() {
        return "E-Scooter";
    }

    public static void defectTypes(){
        System.out.println("Select the issue: ");
        System.out.println("1. License plate damage.");
        System.out.println("2. Reflector damage.");
        System.out.println("3. Indicator damage.");
        System.out.println("4. Headlight damage.");
        System.out.println("5. Taillight damage.");
        System.out.println("6. Fender damage.");
        System.out.println("7. Tyre damage.");
        System.out.println("8. Brake damage.");
        System.out.println("9. Handle misalignment.");
        System.out.println("10. Other.");
    }
}
