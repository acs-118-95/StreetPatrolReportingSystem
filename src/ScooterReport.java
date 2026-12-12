public class ScooterReport {
    private String vehicleID;
    private String defect;
    private String location;

    public ScooterReport(String vehicleID, String defect, String location){
        this.vehicleID = vehicleID;
        this.defect = defect;
        this.location = location;
    }

    public void displayInfo() {
        System.out.println("Vehicle ID: " + vehicleID);
        System.out.println("Defect: " + defect);
        System.out.println("Location: " + location);
    }
}
