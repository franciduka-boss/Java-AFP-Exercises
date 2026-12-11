package Esame;

public class HardwareRepair
        extends RepairTicket {

    private String part;
    private double partCost;
    private boolean warranty;

    public HardwareRepair() {
        super();
    }

    public HardwareRepair(String customer, 
                          String device, 
                          int priority, 
                          double hours, 
                          String part, 
                          double partCost, 
                          boolean warranty) {
        
        super(customer, 
              device, 
              priority, 
              hours);
        
        this.part = part;
        this.partCost = partCost;
        this.warranty = warranty;
    }

    public String getPart() {
        return part;
    }

    public void setPart(String part) {
        this.part = part;
    }

    public double getPartCost() {
        return partCost;
    }

    public void setPartCost(double partCost) {
        this.partCost = partCost;
    }

    public boolean isWarranty() {
        return warranty;
    }

    public void setWarranty(boolean warranty) {
        this.warranty = warranty;
    }

    @Override
    public double getCost() {
        
        double total = super.getCost();

        if (!warranty)
            total += partCost;
        
        return total;
    }

    @Override
    public String toString() {
        
        return "[HardwareRepair] " +
                super.toString() + 
                 ", Part: " + part + 
                 ", PartCost: " + partCost + 
                 ", Warranty: " + warranty;
    }
}