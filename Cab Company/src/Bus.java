import java.util.Arrays;
import java.util.List;


public class Bus extends Vehicle {

    private int pricePerStop;
    private String[] route;

    public Bus(String id, int pricePerStop, String[] route) {
        super(id);
        this.pricePerStop = pricePerStop;
        this.route = route;
    }

    public int getPricePerStop() {
        return pricePerStop;
    }

    public String[] getRoute() {
        return route;
    }

    @Override
    public String toString() {
        return "Bus " + getId() + " has the route " + String.join(", ", route);
    }

    @Override
    public int getTakings() {
        int total = 0;
        List<String> routeList = Arrays.asList(route);

        for (Booking b : getBookings()) {
            int pickupIndex = routeList.indexOf(b.pickupLocation());
            int destinationIndex = routeList.indexOf(b.destination());

            if (pickupIndex == -1 || destinationIndex == -1) {
                continue;
            }

            int stops;
            if (destinationIndex >= pickupIndex) {
                stops = destinationIndex - pickupIndex;
            } else {
                stops = route.length - (pickupIndex - destinationIndex);
            }

            total += stops * pricePerStop;
        }

        return total;
    }
}
