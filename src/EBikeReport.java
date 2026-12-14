public class EBikeReport extends PatrolReport{

    public EBikeReport(String vehicleID, String defect, String location) {
        super(vehicleID, defect, location);
    }

    @Override
    public String getVehicleType() {
        return "E-Bike";
    }

    public static void defectTypes(){
        System.out.println("Select the issue: ");
        System.out.println("1. Basket damage.");
        System.out.println("2. Headlight damage.");
        System.out.println("3. Taillight damage.");
        System.out.println("4. Seat damage.");
        System.out.println("5. Pedal damage.");
        System.out.println("6. Reflector damage.");
        System.out.println("7. Tyre damage.");
        System.out.println("8. Brake damage.");
        System.out.println("9. Fender damage.");
        System.out.println("10. Other.");
    }

}
