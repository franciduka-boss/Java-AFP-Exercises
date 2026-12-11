package Esame;

public class SoftwareRepair 
        extends RepairTicket {

    private String operatingSystem;
    private boolean dataRecovery;
    private double recoveryFee;

    public SoftwareRepair() {
        super();
    }

    public SoftwareRepair(String customer, 
                          String device, 
                          int priority, 
                          double hours, 
                          String operatingSystem, 
                          boolean dataRecovery, 
                          double recoveryFee) {
        
        super(customer, 
              device, 
              priority, 
              hours);
        
        this.operatingSystem = 
                operatingSystem;

        this.dataRecovery = 
                dataRecovery;

        this.recoveryFee = 
                recoveryFee;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(
            String operatingSystem) {

        this.operatingSystem = 
                operatingSystem;
    }

    public boolean isDataRecovery() {
        return dataRecovery;
    }

    public void setDataRecovery(
            boolean dataRecovery) {

        this.dataRecovery = 
                dataRecovery;
    }

    public double getRecoveryFee() {
        return recoveryFee;
    }

    public void setRecoveryFee(
            double recoveryFee) {

        this.recoveryFee = 
                recoveryFee;
    }

    @Override
    public double getCost() {

        double total = super.getCost();

        if (dataRecovery)
            total += recoveryFee;

        return total;
    }

    @Override
    public String toString() {

        return "[SoftwareRepair] " +
               super.toString() +
               ", OS=" + operatingSystem +
               ", DataRecovery=" + dataRecovery +
               ", RecoveryFee=" + recoveryFee;
    }
}