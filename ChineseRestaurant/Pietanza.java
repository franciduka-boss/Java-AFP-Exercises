public class Pietanza {

    private String name;
    private int quantity;
    private double unitCost;

    public Pietanza() {
    }

    public Pietanza(String name, int quantity, double unitCost) {
        this.name = name;
        this.quantity = quantity;
        this.unitCost = unitCost;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(double unitCost) {
        this.unitCost = unitCost;
    }

    public double getTotalCost() {
        return quantity * unitCost;
    }

    @Override
    public String toString() {
        return name + " x" + quantity +
                " (€" + unitCost + ")";
    }
}