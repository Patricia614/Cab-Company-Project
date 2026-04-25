import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class Main {

    /**
     * The main method for the cab company program.
     * Three arguments are required:
     * 1. The name of the file of vehicle details.
     * 2. The name of the file of bookings.
     * 3. The name of the file for the report.
     * @param args The program arguments.
     * @throws IOException If there is an error reading the files.
     */
    public static void main(String[] args)
            throws IOException {
        if (args.length != 3) {
            System.out.println(
                    "There should be three program arguments: " +
                            "the name of the vehicles file, " +
                            "the name of the bookings file and " +
                            "the name of the output file for the report.");
            System.exit(1);
        } else {
            System.out.printf("Using files: %s, %s and %s%n", args[0], args[1], args[2]);
        }
        String vehiclesFilename = args[0];
        String bookingsFilename = args[1];
        String reportFilename = args[2];

        ArrayList<Vehicle> theVehicles = readVehicleDetails(vehiclesFilename);


        System.out.println("\ntest part 1: Vehicles read from file:");
        for (Vehicle v : theVehicles) {
            System.out.println(v);
        }

        CabCompany cabCompany = new CabCompany(theVehicles);


        System.out.println("\ntest part 2: List all vehicles from CabCompany:");
        cabCompany.listAllVehicles();

        cabCompany.readBookings(bookingsFilename);

        System.out.println("\ntest part 3: List all bookings:");
        cabCompany.listAllBookings();


        System.out.println("\ntest part 4: Takings for some vehicles:");
        System.out.println("Takings for MB4: £" + cabCompany.getTotalTakings("MB4"));
        System.out.println("Takings for Cant1: £" + cabCompany.getTotalTakings("Cant1"));
        System.out.println("Takings for Uni1: £" + cabCompany.getTotalTakings("Uni1"));

        cabCompany.writeReport(reportFilename);

        System.out.println("\ntest part 5: Results of writing the report.");
        List<String> reportLines = Files.readAllLines(Paths.get(reportFilename));
        for (String line : reportLines) {
            System.out.println(line);
        }
    }

    /**
     * Decode the vehicle details and create a Vehicle object.
     * Code generated with AI assistance (Part 1).
     * @param vehicleDetails The details of the vehicle.
     * @return The Vehicle object created from the details.
     */
    private static Vehicle decodeVehicleDetails(String vehicleDetails) {
        String[] parts = vehicleDetails.split(",");
        if (parts.length == 0) {
            return null;
        }

        String type = parts[0].trim();

        if (type.equals("C")) {
            if (parts.length < 4) {
                return null;
            }
            String id = parts[1].trim();
            String driverName = parts[2].trim();
            int price = Integer.parseInt(parts[3].trim());
            return new Cab(id, driverName, price);
        } else if (type.equals("B")) {
            if (parts.length < 4) {
                return null;
            }
            String id = parts[1].trim();
            int pricePerStop = Integer.parseInt(parts[2].trim());
            String routeString = parts[3].trim();
            String[] route = routeString.split(":");
            return new Bus(id, pricePerStop, route);
        } else {
            return null;
        }
    }


    /**
     * Read the file of vehicle details.
     * DO NOT CHANGE THIS METHOD
     * @param vehiclesFilename The name of the file of vehicle details.
     * @throws IOException If there is an error reading the file.
     */
    private static ArrayList<Vehicle> readVehicleDetails(String vehiclesFilename)
            throws IOException {
        Path filePath = Paths.get(vehiclesFilename);
        List<String> lines = Files.readAllLines(filePath);
        ArrayList<Vehicle> theVehicles = new ArrayList<>();
        for (String vehicleDetails : lines) {
            vehicleDetails = vehicleDetails.trim();
            Vehicle aVehicle = decodeVehicleDetails(vehicleDetails);
            if (aVehicle != null) {
                theVehicles.add(aVehicle);
            }
        }
        return theVehicles;
    }
}


