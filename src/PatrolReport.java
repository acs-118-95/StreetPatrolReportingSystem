public abstract class PatrolReport {
    private String vehicleID;
    private String defect;
    private String location;

    public PatrolReport(String vehicleID, String defect, String location) {
        this.vehicleID = vehicleID;
        this.defect = defect;
        this.location = location;
    }

    public abstract String getVehicleType();

    public String getVehicleID() {
        return vehicleID;
    }
    public String getDefect() {
        return defect;
    }
    public String getLocation() {
        return location;
    }

    //Displays the details for both new and saved reports.
    public void displayInfo() {
        System.out.println("Vehicle Type: " + getVehicleType());
        System.out.println("Vehicle ID: " + vehicleID);
        System.out.println("Defect: " + defect);
        System.out.println("Location: " + location);
    }

}
