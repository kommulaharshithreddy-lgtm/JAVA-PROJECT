
import java.util.*;
import java.io.*;

interface Rentable {
    void rent() throws Exception;
    void returnItem() throws Exception;
}

class Vehicle implements Rentable {
    private int id;
    private String model;
    private double pricePerDay;
    private boolean isAvailable;

    Vehicle(int id, String model, double pricePerDay) {
        this.id = id;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }

    public int getId() { return id; }
    public String getModel() { return model; }
    public double getPricePerDay() { return pricePerDay; }
    public boolean isAvailable() { return isAvailable; }

    public void displayInfo() {
        System.out.println(id + ". " + model + " - Rs." + pricePerDay +
                "/day - " + (isAvailable ? "Available" : "Rented"));
    }

    @Override
    public void rent() throws Exception {
        if (!isAvailable) throw new Exception("Car is already rented!");
        isAvailable = false;
    }

    @Override
    public void returnItem() throws Exception {
        if (isAvailable) throw new Exception("Car was not rented!");
        isAvailable = true;
    }
}

class RentalDatabase {
    private List<Vehicle> vehicles = new ArrayList<>();

    // Added array concept: store vehicle names separately
    private String[] vehicleNames;

    RentalDatabase() {
        vehicles.add(new Vehicle(1, "Maruti Swift", 1200));
        vehicles.add(new Vehicle(2, "Hyundai i20", 1500));
        vehicles.add(new Vehicle(3, "Tata Nexon", 2000));
        vehicles.add(new Vehicle(4, "Toyota Innova", 2500));
        vehicles.add(new Vehicle(5, "Mahindra Thar", 2700));
        vehicles.add(new Vehicle(6, "Polo GT", 2000));

        // Fill array with same models (array concept)
        vehicleNames = new String[] {
                "Maruti Swift",
                "Hyundai i20",
                "Tata Nexon",
                "Toyota Innova",
                "Mahindra Thar",
                "Polo GT"
        };
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public String[] getVehicleNames() {
        return vehicleNames; // New array getter
    }

    public void saveLog(String message) {
        try (FileWriter fw = new FileWriter("rental_log.txt", true)) {
            fw.write(message + "\n");
        } catch (IOException e) {
            System.out.println("Error saving log.");
        }
    }
}

public class CarRentalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RentalDatabase db = new RentalDatabase();
        int choice;

        do {
            System.out.println("\n===== Car Rental System =====");
            System.out.println("1. View Available Cars");
            System.out.println("2. Rent a Car");
            System.out.println("3. Return a Car");
            System.out.println("4. Display Car Names (Array)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Cars:");
                    for (Vehicle v : db.getVehicles()) {
                        v.displayInfo();
                    }
                    break;

                case 2:
                    System.out.print("\nEnter Car ID to rent: ");
                    int rentId = sc.nextInt();
                    if (rentId >= 1 && rentId <= db.getVehicles().size()) {
                        Vehicle selected = db.getVehicles().get(rentId - 1);
                        try {
                            selected.rent();
                            System.out.println("You rented: " + selected.getModel());
                            db.saveLog("Rented: " + selected.getModel());
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                    } else {
                        System.out.println("Invalid Car ID.");
                    }
                    break;

                case 3:
                    System.out.print("\nEnter Car ID to return: ");
                    int returnId = sc.nextInt();
                    if (returnId >= 1 && returnId <= db.getVehicles().size()) {
                        Vehicle selected = db.getVehicles().get(returnId - 1);
                        try {
                            selected.returnItem();
                            System.out.println("You returned: " + selected.getModel());
                            db.saveLog("Returned: " + selected.getModel());
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                    } else {
                        System.out.println("Invalid Car ID.");
                    }
                    break;

                case 4:
                    System.out.println("\nCar Names from Array (Example of Array Concept):");
                    for (String name : db.getVehicleNames()) {
                        System.out.println("- " + name);
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the Car Rental System!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}