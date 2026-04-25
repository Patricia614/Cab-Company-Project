import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;


public class CabCompany {

    private Map<String, Vehicle> vehicles;

    /**
     * Store the vehicles.
     * @param theVehicles The company's vehicles.
     */
    public CabCompany(ArrayList<Vehicle> theVehicles) {
        vehicles = new HashMap<>();
        for (Vehicle v : theVehicles) {
            vehicles.put(v.getId(), v);
        }
    }

    public void listAllVehicles() {
        for (Vehicle v : vehicles.values()) {
            System.out.println(v);
        }
    }

    public int getTotalTakings(String id) {
        Vehicle v = vehicles.get(id);
        if (v == null) {
            return 0;
        }
        return v.getTakings();
    }

    public void readBookings(String bookingsFilename) throws IOException {
        Path filePath = Paths.get(bookingsFilename);
        List<String> lines = Files.readAllLines(filePath);

        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(",");
            if (parts.length < 3) {
                continue;
            }

            String vehicleId = parts[0].trim();
            String pickup = parts[1].trim();
            String destination = parts[2].trim();

            Booking booking = new Booking(vehicleId, pickup, destination);
            Vehicle v = vehicles.get(vehicleId);
            if (v != null) {
                v.addBooking(booking);
            }
        }
    }

    public void writeReport(String reportFilename) {
        StringBuilder sb = new StringBuilder();
        sb.append("Cab Company Report").append(System.lineSeparator());

        int totalTakings = 0;

        for (Vehicle v : vehicles.values()) {
            int takings = v.getTakings();
            int journeys = v.getBookings().size();
            totalTakings += takings;

            if (v instanceof Cab cab) {
                sb.append("Cab ")
                        .append(cab.getId())
                        .append(" driven by ")
                        .append(cab.getDriverName())
                        .append(" had ")
                        .append(journeys)
                        .append(" journeys and made £")
                        .append(takings)
                        .append(System.lineSeparator());
            } else if (v instanceof Bus bus) {
                sb.append("Bus ")
                        .append(bus.getId())
                        .append(" had ")
                        .append(journeys)
                        .append(" journeys and made £")
                        .append(takings)
                        .append(System.lineSeparator());
            }
        }

        sb.append("Total takings for the day £")
                .append(totalTakings)
                .append(System.lineSeparator());

        try {
            Files.writeString(Paths.get(reportFilename), sb.toString());
        } catch (IOException e) {
            System.out.println("Error writing report: " + e.getMessage());
        }
    }

    public void listAllBookings() {
        for (Vehicle v : vehicles.values()) {
            System.out.println("Bookings for " + v + ":");
            for (Booking b : v.getBookings()) {
                System.out.println("  " + b);
            }
        }
    }
}
