// Name: EMMANUEL YEBOAH AGYEI / Student ID: 22487735 / Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Accra-Circle"),
            new Taxi("GT-2222-20", 8.0, true),
            new IntercityBus("AS-3000-21", 45, 20.0, "STC"),
            new VipBus("VR-4444-22", 35, 25.0, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s | Fare: GHS %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20));
        }
    }
}
