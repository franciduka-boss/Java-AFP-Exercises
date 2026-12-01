import java.util.ArrayList;

public class Ordine implements Comparable<Ordine>, Cloneable {

    private static int unique_id = -1;

    private int id;
    private int priority;
    private ArrayList<Pietanza> pietanze;

    public Ordine() {
        unique_id++;
        this.id = ++unique_id;
        this.priority = 0;
        this.pietanze = new ArrayList<>();
    }

    public Ordine(int priority, 
                  ArrayList<Pietanza> pietanze) {

            unique_id++;
            this.id = ++unique_id;
            this.priority = priority;
            this.pietanze = pietanze;
    }

    public int getId() {
        return id;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public ArrayList<Pietanza> getPietanze() {
        return pietanze;
    }

    public void setPietanze(ArrayList<Pietanza> pietanze) {
        this.pietanze = pietanze;
    }

    public double getCost() {

        double totalCost = 0;
        
        for (Pietanza p : pietanze) {
            totalCost += p.getTotalCost();
        }

        return totalCost;
    }

    @Override
    
}