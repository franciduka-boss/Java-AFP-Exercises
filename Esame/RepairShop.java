package Esame;

import java.util.ArrayList;
import java.util.Collections;

public class RepairShop {

    private ArrayList<RepairTicket> pending;
    private ArrayList<RepairTicket> completed;
    private double revenue;

    public RepairShop() {
        
        pending = new ArrayList<>();
        completed = new ArrayList<>();
        revenue = 0;
    }

    public void addHardwareRepair(
            String customer,
            String device,
            int priority,
            double hours,
            String part,
            double partCost,
            boolean warranty) {
        
        pending.add(
                new HardwareRepair(
                        customer,
                        device,
                        priority,
                        hours,
                        part,
                        partCost,
                        warranty));
    }

    public void addSoftwareRepair(
            String customer,
            String device,
            int priority,
            double hours,
            String operatingSystem,
            boolean dataRecovery,
            double recoveryFee) {
        
        pending.add(
                new SoftwareRepair(
                        customer,
                        device,
                        priority,
                        hours,
                        operatingSystem,
                        dataRecovery,
                        recoveryFee));
    }

    public RepairTicket findPending(int id) {

        for (RepairTicket r : pending) {

            if (r.getId() == id)
                return r;
        }
    
        return null;
    }

    public RepairTicket findCompleted(int id) {

        for (RepairTicket r : completed) {

            if (r.getId() == id)
                return r;
        }
    
        return null;
    }

    public ArrayList<RepairTicket>
    getAllWithinPriority(int p1,
                         int p2) {

        ArrayList<RepairTicket> result =
                new ArrayList<>();

        for (RepairTicket r : pending) {

            if (r.getPriority() >= p1 &&
                r.getPriority() <= p2)

                result.add(r);
        }

        for (RepairTicket r : completed) {

            if (r.getPriority() >= p1 &&
                r.getPriority() <= p2)

                result.add(r);
        }

        Collections.sort(result);

        return result;
    }

    public boolean completeRepair(
            int id,
            String technician,
            double hourlyRate) {

        RepairTicket repair =
                findPending(id);

        if (repair == null)
            return false;

        repair.setTechnician(
                technician);

        repair.setHourlyRate(
                hourlyRate);

        completed.add(repair);
        pending.remove(repair);

        updateRevenue(
                repair.getCost());

        return true;
    }

    public double getCost(int id) {

        RepairTicket repair =
                findCompleted(id);

        if (repair == null)
            return -1;

        return repair.getCost();
    }

    public void updateRevenue(
            double amount) {

        revenue += amount;
    }

    public double getRevenue() {
        return revenue;
    }

    public void printPending() {

        Collections.sort(pending);

        for (RepairTicket r : pending)
            System.out.println(r);
    }

    public void printCompleted() {

        Collections.sort(completed);

        for (RepairTicket r : completed) {

            System.out.println(
                    r + " | Cost = €" +
                    r.getCost());
        }
    }
}