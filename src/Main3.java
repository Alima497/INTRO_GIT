import java.util.ArrayList;
import java.util.List;

abstract class Courier {
    private final String courierId;

    public Courier(String courierId) {
        this.courierId = courierId;
    }

    public String getCourierId() {
        return courierId;
    }

    public abstract double calculateFee(double distanceKm);

}
class BikeCourier extends Courier {
    public static final double MAX_DISTANCE_KM = 10;

    public BikeCourier(String courierId) {
        super(courierId);
    }

    @Override
    public double calculateFee(double distanceKm) {
        if (distanceKm > MAX_DISTANCE_KM) {
            throw new IllegalArgumentException("Bike courier: distance too long");
        }
        return 100 + 15 * distanceKm;
    }
}

class CarCourier extends Courier {
    private final boolean hasRefrigerator;

    public CarCourier(String courierId, boolean hasRefrigerator) {
        super(courierId);
        this.hasRefrigerator = hasRefrigerator;
    }

    @Override
    public double calculateFee(double distanceKm) {
        double fee = 200 + 25 * distanceKm;
        if (hasRefrigerator) {
            fee += 150;
        }
        return fee;
    }
}

class ElectricCarCourier extends CarCourier {
    private final double batteryKwh;

    public ElectricCarCourier(String courierId, boolean hasRefrigerator, double batteryKwh) {
        super(courierId, hasRefrigerator);
        this.batteryKwh = batteryKwh;
    }

    @Override
    public double calculateFee(double distanceKm) {
        return super.calculateFee(distanceKm) * 0.9; // 10% eco discount
    }
}

class DroneCourier extends Courier {
    private final double rangeKm;

    public DroneCourier(String courierId, double rangeKm) {
        super(courierId);
        this.rangeKm = rangeKm;
    }

    @Override
    public double calculateFee(double distanceKm) {
        if (distanceKm > rangeKm) {
            throw new IllegalArgumentException("Drone courier: out of range");
        }
        return 300 + 40 * distanceKm;
    }
}

public class Main3 {
    public static void main(String[] args) {
        List<Courier> fleet = new ArrayList<>();
        fleet.add(new BikeCourier("B-1"));
        fleet.add(new CarCourier("C-1", true));
        fleet.add(new ElectricCarCourier("E-1", false, 60));
        fleet.add(new DroneCourier("D-1", 10));

        double[] orders = {5, 12, 3};

        for (Courier courier : fleet) {
            for (double km : orders) {
                try {
                    double fee = courier.calculateFee(km);
                    System.out.printf("%s %.0f km -> %.2f%n",
                            courier.getCourierId(), km, fee);
                } catch (IllegalArgumentException e) {
                    System.out.println("rejected: " + e.getMessage());
                }
            }
        }


    }
}