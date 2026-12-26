public class PrintJob extends CafeService {
    private int pages;

    // Logic to choose the correct Enum based on boolean input from Main
    public PrintJob(String id, String name, int pages, boolean isColor) {
        super(id, name, isColor ? ServiceType.PRINTING_COLOR : ServiceType.PRINTING_BW);
        this.pages = pages;
    }

    @Override
    public double calculateCost() {
        double costPerPage;
        
        if (getType() == ServiceType.PRINTING_COLOR) {
            costPerPage = 0.50;
        } else {
            costPerPage = 0.10;
        }
        return pages * costPerPage;
    }

    @Override
    public String getSummary() {
        return "Printing: " + pages + " pages (" + getType() + ")";
    }
}