import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class App {

    // Part 1: customers using a Set (no duplicates)
    private static final Set<String> customers = new HashSet<>();

    // Part 2: services using a Map (service name -> price)
    private static final Map<String, Double> services = new HashMap<>();

    public static void main(String[] args) throws Exception {
        System.out.println("Barbershop Management Demo\n");

      
        System.out.println("== Customers (Set) ==");
        addCustomer("Alice");
        addCustomer("Bob");
        addCustomer("Charlie");

        System.out.println("All customers with appointments:");
        displayCustomers();

        System.out.println("Does Bob have an appointment? " + hasAppointment("Bob"));
        System.out.println("Does Eve have an appointment? " + hasAppointment("Eve"));

        System.out.println("Removing Charlie (cancellation)...");
        removeCustomer("Charlie");
        System.out.println("Customers after removal:");
        displayCustomers();

        // Services Map demo
        System.out.println("\n== Services (Map) ==");
        addService("Haircut", 15.00);
        addService("Shave", 10.00);
        addService("Beard Trim", 12.50);

        System.out.println("All services and prices:");
        displayServices();

        System.out.println("Price for Shave: " + getPrice("Shave"));
        System.out.println("Price for Massage: " + getPrice("Massage")); // not present
    }

    // Customer Set helpers
    public static boolean addCustomer(String name) {
        boolean added = customers.add(name);
        if (added) {
            System.out.println("Added customer: " + name);
        } else {
            System.out.println("Customer already has an appointment: " + name);
        }
        return added;
    }

    public static void displayCustomers() {
        if (customers.isEmpty()) {
            System.out.println("(no customers)");
            return;
        }
        for (String c : customers) {
            System.out.println("- " + c);
        }
    }

    public static boolean hasAppointment(String name) {
        return customers.contains(name);
    }

    public static boolean removeCustomer(String name) {
        boolean removed = customers.remove(name);
        if (removed) {
            System.out.println("Removed customer: " + name);
        } else {
            System.out.println("No appointment found for: " + name);
        }
        return removed;
    }

    // Services Map helpers
    public static void addService(String service, double price) {
        services.put(service, price);
        System.out.println(String.format("Added service: %s -> $%.2f", service, price));
    }

    public static void displayServices() {
        if (services.isEmpty()) {
            System.out.println("(no services)");
            return;
        }
        for (Map.Entry<String, Double> e : services.entrySet()) {
            System.out.println(String.format("- %s: $%.2f", e.getKey(), e.getValue()));
        }
    }

    public static String getPrice(String service) {
        Double price = services.get(service);
        if (price == null) {
            return "Service not found";
        }
        return String.format("$%.2f", price);
    }
}
