public class EBikeLightReport extends EBikeReport{

    public EBikeLightReport(String vehicleId, String defect, String location){
        super(vehicleId, defect, location);
    }

    @Override
    public String getVehicleType() {
        return "E-Bike Light";
    }

}
