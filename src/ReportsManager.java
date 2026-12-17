import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;

public class ReportsManager {

    private ArrayList<PatrolReport> defReports = new ArrayList<>();

    public void addReport(PatrolReport report) {
        defReports.add(report);
    }

    //Checks if the vehicle id is already in the saved reports
    public boolean isDuplicate(String vehicleId) {
        for (PatrolReport existingReport : defReports) {
            if (existingReport.getVehicleID().equalsIgnoreCase(vehicleId)) {
                return true;
            }
        }
        return false;
    }

    //Saves the report to the text file
    public void saveReports() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("reports.txt"));

            for (PatrolReport report : defReports) {
                bw.write(report.getVehicleType());
                bw.newLine();
                bw.write(report.getVehicleID());
                bw.newLine();
                bw.write(report.getDefect());
                bw.newLine();
                bw.write(report.getLocation());
                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {
            System.out.println("Error while saving reports." + e.getMessage());
        }
    }

    //Loads the already saved report
    public void loadReports() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("reports.txt"));
            String vehicleType;
            while ((vehicleType = br.readLine()) != null) {
                String vehicleID = br.readLine();
                String defect = br.readLine();
                String location = br.readLine();

                if ("E-Scooter".equalsIgnoreCase(vehicleType)) {
                    ScooterReport scooterLoad = new ScooterReport(vehicleID, defect, location);
                    defReports.add(scooterLoad);
                } else if ("E-Bike".equalsIgnoreCase(vehicleType)) {
                    EBikeReport bikeLoad = new EBikeReport(vehicleID, defect, location);
                    defReports.add(bikeLoad);
                } else {
                    EBikeLightReport lightLoad = new EBikeLightReport(vehicleID, defect, location);
                    defReports.add(lightLoad);
                }

            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error while loading reports." + e.getMessage());
        }
    }

    //Lets the user view the saved report
    public void viewReports() {
        for  (PatrolReport savedReports : defReports) {
            savedReports.displayInfo();
        }
    }
    }

