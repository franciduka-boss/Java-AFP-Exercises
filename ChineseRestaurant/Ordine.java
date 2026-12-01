import java.util.ArrayList;

public class Ordine implements Comparable<Ordine>, Cloneable {

    private static int unique_id = -1;

    private final int id;
    private int priority;
    private ArrayList<Pietanza> pietanze;

    public Ordine() {
        unique_id++;
        this.id = unique_id;
        this.priority = 0;
        this.pietanze = new ArrayList<>();
    }

    public Ordine(int priority,
                  ArrayList<Pietanza> pietanze) {

        unique_id++;
        this.id = unique_id;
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

        double total = 0;

        for (Pietanza p : pietanze) {
            total += p.getCost();
        }

        return total;
    }

    @Override
    public int compareTo(Ordine o) {
        return Integer.compare(this.priority,
                               o.priority);
    }

    @Override
    public boolean equals(Object obj) {

        if (obj instanceof Ordine o) {
            return this.id == o.id;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public Ordine clone() throws CloneNotSupportedException {

        try {
            return (Ordine) super.clone();
        }
        catch (CloneNotSupportedException e) {
            return null;
        }
    }

    @Override
    public String toString() {

        return "ID=" + id +
               ", Priority=" + priority +
               ", Pietanze=" + pietanze;
    }
}