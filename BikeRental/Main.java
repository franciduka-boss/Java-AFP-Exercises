import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            Rental rental = new Rental();
            
            rental.addMuscolarBike("Focus", "MTB",
                    2020, 5, 10, 2, 7);
            
            rental.addMuscolarBike("Atala", "Corsa",
                    2018, 3, 2, 3, 8);
            
            rental.addEBike("Focus", "MTB",
                    2019, 6, 4,
                    "Bosch", 500, 10000);
            
            rental.addEBike("Bianchi", "MTB",
                    2022, 5, 12,
                    "Shimano", 800, 20000);
            
            int choice;
            
            do {
                
                System.out.println("\n===== BIKE RENTAL =====");
                System.out.println("1. Show available bikes");
                System.out.println("2. Show rented bikes");
                System.out.println("3. Add MuscolarBike");
                System.out.println("4. Add EBike");
                System.out.println("5. Search bikes by years");
                System.out.println("6. Rent bike");
                System.out.println("7. Return bike");
                System.out.println("8. Exit");
                
                choice = sc.nextInt();
                
                switch (choice) {
                    
                    case 1 -> rental.printAvailable();
                    
                    case 2 -> rental.printRented();
                    
                    case 3 -> {
                        System.out.println("Brand: ");
                        String brandM = sc.next();
                        
                        System.out.println("Type: ");
                        String typeM = sc.next();
                        
                        System.out.println("Year: ");
                        int yearM = sc.nextInt();
                        
                        System.out.println("Size: ");
                        int sizeM = sc.nextInt();
                        
                        System.out.println("RentNum: ");
                        int rentM = sc.nextInt();
                        
                        System.out.println("Front Gears: ");
                        int front = sc.nextInt();
                        
                        System.out.println("Back Gears: ");
                        int back = sc.nextInt();
                        
                        rental.addMuscolarBike(
                                brandM, typeM,
                                yearM, sizeM,
                                rentM,
                                front, back
                        );
                    }
                    
                    case 4 -> {
                        System.out.println("Brand: ");
                        String brandE = sc.next();
                        
                        System.out.println("Type: ");
                        String typeE = sc.next();
                        
                        System.out.println("Year: ");
                        int yearE = sc.nextInt();
                        
                        System.out.println("Size: ");
                        int sizeE = sc.nextInt();
                        
                        System.out.println("RentNum: ");
                        int rentE = sc.nextInt();
                        
                        System.out.println("Engine Brand: ");
                        String eBrand = sc.next();
                        
                        System.out.println("Engine Power: ");
                        int ePower = sc.nextInt();
                        
                        System.out.println("Battery Power: ");
                        int bPower = sc.nextInt();
                        
                        rental.addEBike(
                                brandE, typeE,
                                yearE, sizeE,
                                rentE,
                                eBrand,
                                ePower,
                                bPower
                        );
                    }
                    
                    case 5 -> {
                        System.out.print("First year: ");
                        int y1 = sc.nextInt();
                        
                        System.out.print("Second year: ");
                        int y2 = sc.nextInt();
                        
                        ArrayList<Bike> list =
                                rental.getAllWithin(y1, y2);
                        
                        for (Bike b : list)
                            System.out.println(b);
                    }
                    
                    case 6 -> {
                        System.out.print("Bike ID: ");
                        int rentId  = sc.nextInt();
                        
                        if (rental.rentBike(rentId))
                            System.out.println("Rental successful");
                        else
                            System.out.println("Bike not found or already rented");
                    }
                    
                    case 7 -> {
                        System.out.print("Bike ID: ");
                        int returnId  = sc.nextInt();
                        
                        if (rental.returnBike(returnId))
                            System.out.println("Return successful");
                        else
                            System.out.println("Bike not found or not rented");
                    }
                    
                    case 8 -> System.out.println("Program closed");
                    
                    default -> System.out.println("Invalid choice");
                }
                
            } while (choice != 8);
        }
    }
}