import java.util.ArrayList;

public class Rental {

    private final ArrayList<Bike> available;
    private final ArrayList<Bike> rented;

    public Rental() {
        available = new ArrayList<>();
        rented = new ArrayList<>();
    }

    public void addMuscolarBike(String brand, String type,
                                int year, int size,
                                int rentNum,
                                int front, int back) {

        available.add(
            new MuscolarBike(
                brand, type, year, 
                size, rentNum, 
                front, back
            )
        );
    }

    public void addEBike(String brand, String type,
                        int year, int size,
                        int rentNum,
                        String engineBrand,
                        int enginePower,
                        int batteryPower) {
        
        available.add(
            new EBike(
                brand, type, year, 
                size, rentNum, 
                engineBrand, 
                enginePower, 
                batteryPower
            )
        );
    }

    public Bike findAvailBike(int id) {
        for (Bike b : available) {
            if (b.getId() == id) {
                return b;
            }
        }

        return null;
    }

    public Bike findRentedBike(int id) {
        for (Bike b : rented) {
            if (b.getId() == id) {
                return b;
            }
        }

        return null;
    }

    public ArrayList<Bike> getAllWithin(int year1, int year2) {

        ArrayList<Bike> result = new ArrayList<>();

        for (Bike b : available) {
            if (b.getYear() >= year1 && b.getYear() <= year2)
                result.add(b);
        }

        for (Bike b : rented) {
            if (b.getYear() >= year1 && b.getYear() <= year2)
                result.add(b);
        }

        return result;
    }

    public Boolean rentBike(int id) {

        Bike b = findAvailBike(id);

        if (b == null)
            return false;

        available.remove(b);
        rented.add(b);

        b.setRentNum(b.getRentNum() + 1);

        return true;
    }

    public Boolean returnBike(int id) {

        Bike b = findRentedBike(id);

        if (b == null)
            return false;

        rented.remove(b);
        available.add(b);

        return true;
    }

    public void printAvailable() {
        
        if (available.isEmpty()) {
            System.out.println("No available bikes.");
            return;
        }

        for (Bike b : available)
            System.out.println(b);
    }

    public void printRented() {
        
        if (rented.isEmpty()) {
            System.out.println("No rented bikes.");
            return;
        }

        for (Bike b : rented)
            System.out.println(b);
    }
}