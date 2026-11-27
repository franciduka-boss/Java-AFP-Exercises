public class EBike extends Bike {

    private String engineBrand;
    private int enginePower;
    private int batteryPower;

    public EBike() {
        super();
    }

    public EBike(String brand, String type, int year,
                 int size, int rentNum,
                 String engineBrand,
                 int enginePower,
                 int batteryPower) {
        
        super(brand, type, year, size, rentNum);

        this.engineBrand = engineBrand;
        this.enginePower = enginePower;
        this.batteryPower = batteryPower;
    }

    public String getEngineBrand() {
        return engineBrand;
    }

    public void setEngineBrand(String engineBrand) {
        this.engineBrand = engineBrand;
    }

    public int getEnginePower() {
        return enginePower;
    }

    public void setEnginePower(int enginePower) {
        this.enginePower = enginePower;
    }

    public int getBatteryPower() {
        return batteryPower;
    }

    public void setBatteryPower(int batteryPower) {
        this.batteryPower = batteryPower;
    }

    @Override
    public String toString() {
        return "[EBike] " +
                super.toString() +
                ", EngineBrand=" + engineBrand +
                ", EnginePower=" + enginePower +
                ", BatteryPower=" + batteryPower;
    }
}