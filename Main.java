public class Main {
    
    // Global Manager Instance
    private static CafeManager manager = new CafeManager();

    public static void main(String[] args) {
        
        // 1. Load Dummy Data for testing
        manager.addService(new ComputerSession("C001", "Alice", ServiceType.GAMING, 120));
        manager.addService(new PrintJob("P001", "Bob", 50, true)); // Color print
        manager.addService(new FoodOrder("F001", "Charlie", "Club Sandwich", 6.50));
        manager.addService(new ScanningJob("S001", "David", 10));

        // 2. Display Welcome Header
        System.out.println("\n\n###############################################");
        System.out.println("#      TECHZONE CAFE MANAGEMENT SYSTEM        #");
        System.out.println("###############################################");

        boolean running = true;
        
        // 3. Main System Loop
        while (running) {
            printMainMenu();
            String choice = In.nextLine().trim();
            
            switch (choice) {
                case "1": handleServiceSubMenu(); break;
                case "2": handleCheckout();       break;
                case "3": handleReportsSubMenu(); break;
                case "4": 
                    System.out.println("\n>> Saving Data... Exiting System. Goodbye!\n");
                    running = false; 
                    break;
                default: 
                    System.out.println("\n>> [ERROR] Invalid selection. Please enter 1, 2, 3, or 4.\n");
            }
        }
    }

    // ==========================================
    //               MENU DISPLAYS
    // ==========================================

    private static void printMainMenu() {
        System.out.println("\n=========================================");
        System.out.println("            MAIN DASHBOARD");
        System.out.println("=========================================");
        System.out.println("  1.  New Service / Order");
        System.out.println("  2.  Checkout (Bill & Remove)");
        System.out.println("  3.  Search & Reports");
        System.out.println("  4.  Exit Application");
        System.out.println("=========================================");
        System.out.print("  Select an option: ");
    }

    private static void printServiceMenu() {
        System.out.println("\n  -----------------------------------");
        System.out.println("        SELECT SERVICE TYPE");
        System.out.println("  -----------------------------------");
        System.out.println("  1. Gaming Session   ($5.00/hr)");
        System.out.println("  2. Browsing Session ($3.00/hr)");
        System.out.println("  3. Print Job");
        System.out.println("  4. Scanning Job");
        System.out.println("  5. Food & Drinks Menu");
        System.out.println("  6. << Back to Main Menu");
        System.out.println("  -----------------------------------");
        System.out.print("  Enter Choice: ");
    }
    
    private static void printFoodMenu() {
        System.out.println("\n      ........... FOOD MENU ...........");
        System.out.println("      1. Club Sandwich      ($6.50)");
        System.out.println("      2. Energy Drink       ($3.00)");
        System.out.println("      3. Salted Chips       ($2.00)");
        System.out.println("      4. Cappuccino         ($4.50)");
        System.out.println("      5. Enter Custom Item...");
        System.out.println("      6. << Done Ordering Food"); 
        System.out.println("      .................................");
        System.out.print("      Select Item: ");
    }

    private static void printReportMenu() {
        System.out.println("\n  -----------------------------------");
        System.out.println("        REPORTS & SEARCH");
        System.out.println("  -----------------------------------");
        System.out.println("  1. Find Service by ID");
        System.out.println("  2. Display All (Sorted by Cost)");
        System.out.println("  3. Filter by Service Type (Sub-collection)");
        System.out.println("  4. << Back to Main Menu");
        System.out.println("  -----------------------------------");
        System.out.print("  Enter Choice: ");
    }

    // ==========================================
    //           SUB-MENU LOGIC
    // ==========================================

    private static void handleServiceSubMenu() {
        boolean back = false;
        while (!back) {
            printServiceMenu();
            String choice = In.nextLine().trim();

            switch (choice) {
                case "1": addComputerSession(ServiceType.GAMING);   back = true; break;
                case "2": addComputerSession(ServiceType.BROWSING); back = true; break;
                case "3": addPrintJob();        back = true; break;
                case "4": addScanningJob();     back = true; break;
                case "5": addFoodOrder();       back = true; break;
                case "6": back = true; break;
                default: System.out.println("   >> Invalid choice. Please enter 1-6.");
            }
        }
    }

    private static void handleReportsSubMenu() {
        boolean back = false;
        while (!back) {
            printReportMenu();
            String choice = In.nextLine().trim();

            switch (choice) {
                case "1": 
                    findService(); 
                    promptEnterKey(); 
                    break;
                case "2": 
                    manager.sortServicesByCost();
                    promptEnterKey(); 
                    break;
                case "3": 
                    manager.displayServicesByType(ServiceType.GAMING);
                    promptEnterKey();
                    break;
                case "4": 
                    back = true; 
                    break;
                default: System.out.println("   >> Invalid choice. Please enter 1-4.");
            }
        }
    }

    // ==========================================
    //           ADD SERVICE METHODS
    // ==========================================

    private static void addComputerSession(ServiceType type) {
        System.out.println("\n  --- NEW " + type + " SESSION ---");
        
        System.out.print("  Enter Service ID: ");
        String id = In.nextLine();
        
        System.out.print("  Enter Customer Name: ");
        String name = In.nextLine();
        
        System.out.print("  Enter Duration (mins): ");
        int duration = In.nextInt();

        manager.addService(new ComputerSession(id, name, type, duration));
        System.out.println("  >> [SUCCESS] " + type + " session started for " + name);
        promptEnterKey();
    }

    private static void addPrintJob() {
        System.out.println("\n  --- NEW PRINT JOB ---");
        
        System.out.print("  Enter Service ID: ");
        String id = In.nextLine();
        
        System.out.print("  Enter Customer Name: ");
        String name = In.nextLine();
        
        System.out.print("  Enter Pages: ");
        int pages = In.nextInt();
        
        System.out.print("  Is it Color? (y/n): ");
        char colorChar = In.nextChar();
        boolean isColor = (colorChar == 'y' || colorChar == 'Y');

        manager.addService(new PrintJob(id, name, pages, isColor));
        System.out.println("  >> [SUCCESS] Print job added for " + name);
        promptEnterKey();
    }

    private static void addScanningJob() {
        System.out.println("\n  --- NEW SCANNING JOB ---");
        
        System.out.print("  Enter Service ID: ");
        String id = In.nextLine();
        
        System.out.print("  Enter Customer Name: ");
        String name = In.nextLine();
        
        System.out.print("  Enter Number of Scans: ");
        int pages = In.nextInt();

        manager.addService(new ScanningJob(id, name, pages));
        System.out.println("  >> [SUCCESS] Scanning job added for " + name);
        promptEnterKey();
    }

    // NEW LOOPED FOOD ORDER FEATURE
    private static void addFoodOrder() {
        System.out.println("\n  --- NEW FOOD ORDER ---");
        
        System.out.print("  Enter Base Service ID (e.g. F002): ");
        String baseId = In.nextLine();
        
        System.out.print("  Enter Customer Name: ");
        String name = In.nextLine();
        
        boolean ordering = true;
        int itemCount = 1;

        while (ordering) {
            printFoodMenu();
            String foodChoice = In.nextLine().trim();
            
            // Exit condition for the loop
            if (foodChoice.equals("6")) {
                System.out.println("  >> Finished adding food items for " + name);
                ordering = false;
                continue; 
            }
            
            String item = "";
            double price = 0.0;

            switch(foodChoice) {
                case "1": item = "Club Sandwich"; price = 6.50; break;
                case "2": item = "Energy Drink";  price = 3.00; break;
                case "3": item = "Salted Chips";  price = 2.00; break;
                case "4": item = "Cappuccino";    price = 4.50; break;
                case "5":
                    System.out.print("      Enter Custom Item Name: ");
                    item = In.nextLine();
                    System.out.print("      Enter Price: $");
                    price = In.nextDouble();
                    break;
                default:
                    System.out.println("      Invalid choice. Defaulting to 'Snack' ($1.00)");
                    item = "Snack";
                    price = 1.00;
            }

            // Create a unique ID for each item (e.g. F002-1, F002-2)
            String uniqueId = baseId + "-" + itemCount;
            
            manager.addService(new FoodOrder(uniqueId, name, item, price));
            System.out.println("  >> [SUCCESS] Ordered " + item + " (Stored as ID: " + uniqueId + ")");
            
            itemCount++;
        }
        promptEnterKey();
    }

    // ==========================================
    //           CHECKOUT & SEARCH
    // ==========================================

    private static void handleCheckout() {
        System.out.println("\n  --- CHECKOUT CUSTOMER ---");
        System.out.print("  Enter Service ID to Checkout: ");
        
        String id = In.nextLine(); 

        CafeService s = manager.findService(id);
        
        if (s != null) {
            double subtotal = s.calculateCost();
            double taxAmount = subtotal * 0.10; 
            double grandTotal = subtotal + taxAmount;
            
            // Manual Rounding
            double finalSub = Math.round(subtotal * 100.0) / 100.0;
            double finalTax = Math.round(taxAmount * 100.0) / 100.0;
            double finalTotal = Math.round(grandTotal * 100.0) / 100.0;

            System.out.println("\n");
            System.out.println("  =======================================");
            System.out.println("             TECHZONE RECEIPT");
            System.out.println("  =======================================");
            System.out.println("    ID:       " + s.getServiceID());
            System.out.println("    Customer: " + s.getCustomerName());
            System.out.println("    Item:     " + s.getSummary());
            System.out.println("  ---------------------------------------");
            System.out.println("    Subtotal:   $" + finalSub);
            System.out.println("    Tax (10%):  $" + finalTax);
            System.out.println("  =======================================");
            System.out.println("    TOTAL PAID: $" + finalTotal);
            System.out.println("  =======================================\n");
            
            manager.removeService(id);
            System.out.println("  >> [SUCCESS] Transaction Completed.");
        } else {
            System.out.println("  >> [ERROR] Service ID not found.");
        }
        promptEnterKey();
    }

    private static void findService() {
        System.out.print("\n  Enter Service ID to Search: ");
        String id = In.nextLine(); 
        
        CafeService s = manager.findService(id);
        
        if (s != null) {
            System.out.println("  >> FOUND: " + s); 
        } else {
            System.out.println("  >> [INFO] No service found with that ID.");
        }
    }

    private static void promptEnterKey() {
        System.out.println("\n  (Press Enter to continue...)");
        In.nextLine(); 
    }
}