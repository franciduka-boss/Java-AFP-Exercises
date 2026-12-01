public class MuscolarBike extends Bike {
    
    private int numGearFront;
    private int numGearBack;

    public MuscolarBike() {
        super();
    }

    public MuscolarBike(String brand, String type, int year,
                        int size, int rentNum,
                        int numGearFront, int numGearBack) {
        
        super(brand, type, year, size, rentNum);
        this.numGearFront = numGearFront;
        this.numGearBack = numGearBack;
    }

    public int getNumGearFront() {
        return numGearFront;
    }

    public void setNumGearFront(int numGearFront) {
        this.numGearFront = numGearFront;
    }

    public int getNumGearBack() {
        return numGearBack;
    }

    public void setNumGearBack(int numGearBack) {
        this.numGearBack = numGearBack;
    }

    @Override
    public String toString() {
        return "[MuscolarBike] " + 
                super.toString() +
                ", FrontGear=" + numGearFront +
                ", BackGear=" + numGearBack;
    }
}