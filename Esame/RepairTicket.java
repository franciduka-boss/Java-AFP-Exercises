package Esame;

public class RepairTicket
        implements Comparable<RepairTicket>,
                   Cloneable {
    
    private static int unique_id = -1;

    private int id;
    private String customer;
    private String device;
    private int priority;
    private double hours;

    private String technician;
    private double hourlyRate;

    public RepairTicket() {

        unique_id++;
        id = unique_id;

        customer = "";
        device = "";
        priority = 0;
        hours = 0;

        technician = "";
        hourlyRate = -1.0;
    }

    public RepairTicket(String customer, 
                        String device, 
                        int priority, 
                        double hours) {

        unique_id++;
        id = unique_id;

        this.customer = customer;
        this.device = device;
        this.priority = priority;
        this.hours = hours;

        technician = "";
        hourlyRate = -1.0;
    }

    public int getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }

    public String getTechnician() {
        return technician;
    }

    public void setTechnician(String technician) {
        this.technician = technician;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public double getCost() {

        if (hourlyRate < 0)
            return 0;
        
        return hours * hourlyRate;
    }

    @Override
    public int compareTo(RepairTicket other) {
        return Integer.compare(
                this.priority, 
                other.priority);
    }

    @Override
    public boolean equals(Object obj) {

        if (obj instanceof RepairTicket) {

            RepairTicket r =
                    (RepairTicket) obj;

            return id == r.id;
        }

        return false;
    }

    @Override
    public RepairTicket clone() {

        try {
            return (RepairTicket) super.clone();
        }
        catch (CloneNotSupportedException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        
        return "ID=" + id +
                ", Customer=" + customer +
                ", Device=" + device +
                ", Priority=" + priority +
                ", Hours=" + hours +
                ", Technician=" + technician;
    }
}