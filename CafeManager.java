import java.util.*;

public class CafeManager {
    // Collection framework requirement
    private ArrayList<CafeService> services;

    public CafeManager() {
        this.services = new ArrayList<CafeService>();
    }

    public void addService(CafeService s) {
        // Check for duplicate ID before adding
        if (findService(s.getServiceID()) == null) {
            services.add(s);
        } else {
            System.out.println("  >> Error: ID " + s.getServiceID() + " already exists!");
        }
    }

    public CafeService findService(String id) {
        // Loop through list to find object by ID
        for (CafeService s : services) {
            // .trim() removes spaces, equalsIgnoreCase ignores capitals
            if (s.getServiceID().trim().equalsIgnoreCase(id.trim())) {
                return s;
            }
        }
        return null; // Returns null if nothing matches
    }

    public void removeService(String id) {
        CafeService s = findService(id);
        if (s != null) {
            services.remove(s);
        }
    }

    public void sortServicesByCost() {
        if (services.isEmpty()) {
            System.out.println("  >> No active services to display.");
            return;
        }

        // Uses the compareTo method in CafeService
        Collections.sort(services);

        System.out.println("\n  --- CURRENT ACTIVE SERVICES (Sorted by Cost) ---");
        System.out.println("  ID    | TYPE             | CUSTOMER   | COST");
        System.out.println("  --------------------------------------------------");
        
        for (CafeService s : services) {
            System.out.println("  " + s.toString());
        }
    }

    // Fulfills the "sub-collection" requirement
    public void displayServicesByType(ServiceType targetType) {
        ArrayList<CafeService> subCollection = new ArrayList<CafeService>();
        
        for (CafeService s : services) {
            if (s.getType() == targetType) {
                subCollection.add(s);
            }
        }

        System.out.println("\n  --- SUB-COLLECTION: " + targetType + " SERVICES ---");
        if (subCollection.isEmpty()) {
            System.out.println("  >> No services found for this category.");
        } else {
            for (CafeService s : subCollection) {
                System.out.println("  " + s.toString());
            }
        }
    }
}