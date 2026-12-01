public class Bike implements Comparable<Bike>, Cloneable {
    private static int _id = -1;

    private final int id;
    private String brand;
    private String type;
    private int year;
    private int size;
    private int rentNum;

    
    public Bike() {
        _id++;
        this.id = _id;
    }

    public Bike(String brand, String type, int year, int size, int rentNum) {
        _id++;
        this.id = _id;
        this.brand = brand;
        this.type = type;
        this.year = year;
        this.size = size;
        this.rentNum = rentNum;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getRentNum() {
        return rentNum;
    }

    public void setRentNum(int rentNum) {
        this.rentNum = rentNum;
    }

    @Override 
    public int compareTo(Bike b) {
        return Integer.compare(this.id, b.id);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Bike b) {
            return this.id == b.id;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public Bike clone() throws CloneNotSupportedException {
        return (Bike) super.clone();
    }

    @Override
    public String toString() {
        return "ID=" + id +
                ", Brand=" + brand +
                ", Type=" + type +
                ", Year=" + year +
                ", Size=" + size +
                ", Rentals" + rentNum;
    }
}