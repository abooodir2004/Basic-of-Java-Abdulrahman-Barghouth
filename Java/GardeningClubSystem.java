import java.util.ArrayList;
import java.util.List;

// Address class
class Address {
    private final String roadName;
    private final String city;
    private final String state;
    private final String country;

    public Address(String roadName, String city, String state, String country) {
        this.roadName = roadName;
        this.city = city;
        this.state = state;
        this.country = country;
    }

    public String getFullAddress() {
        return String.join(", ", roadName, city, state, country);
    }
}

// ActivityLog class
class ActivityLog {
    private final String activityType;
    private final double area;

    public ActivityLog(String activityType, double area) {
        this.activityType = activityType;
        this.area = area;
    }

    public String getActivityType() {
        return activityType;
    }

    public double getArea() {
        return area;
    }
}

// PlantPlot class
class PlantPlot {
    private final String plotID;
    private final String plotType;
    private String assignedTo = "";
    private double areaInSqMeters;
    private final List<ActivityLog> activities = new ArrayList<>();

    public PlantPlot(String plotID, String plotType) {
        this.plotID = plotID;
        this.plotType = plotType;
    }

    public void setAssignedTo(String memberName) {
        this.assignedTo = memberName;
    }

    public void addActivity(String activityType, double area) {
        if (area <= 0) throw new IllegalArgumentException("Area must be positive");
        activities.add(new ActivityLog(activityType, area));
        areaInSqMeters += area;
    }

    public boolean removeActivity(String activityType, double area) {
        for (ActivityLog log : activities) {
            if (log.getActivityType().equals(activityType) && log.getArea() == area) {
                activities.remove(log);
                areaInSqMeters -= area;
                return true;
            }
        }
        return false;
    }

    public void printAllInfo() {
        System.out.println("Plot ID: " + plotID);
        System.out.println("Assigned To: " + (assignedTo.isEmpty() ? "Unassigned" : assignedTo));
        System.out.println("Type: " + plotType);
        System.out.printf("Total Area Managed: %.1f sq meters\n", areaInSqMeters);
        System.out.println("Activity Log:");
        for (int i = 0; i < activities.size(); i++) {
            ActivityLog log = activities.get(i);
            System.out.printf("%d. Activity: %s, Area: %.1f\n", i + 1, log.getActivityType(), log.getArea());
        }
    }

    public String getPlotID() {
        return plotID;
    }

    public String getPlotType() {
        return plotType;
    }

    public double getAreaInSqMeters() {
        return areaInSqMeters;
    }

    public boolean isAssigned() {
        return !assignedTo.isEmpty();
    }
}

// Member class
class Member {
    private final String memberID;
    private final String name;
    private final Address address;
    private final List<PlantPlot> plots = new ArrayList<>();

    public Member(String memberID, String name, Address address) {
        this.memberID = memberID;
        this.name = name;
        this.address = address;
    }

    public boolean assignPlot(PlantPlot plot, GardeningClub club) {
        if (plot.isAssigned()) {
            System.out.println("Error: Plot " + plot.getPlotID() + " is already assigned");
            return false;
        }
        plots.add(plot);
        club.addPlantPlot(plot);
        plot.setAssignedTo(name);
        return true;
    }

    public boolean releasePlot(PlantPlot plot, GardeningClub club) {
        if (!plots.contains(plot)) {
            System.out.println("Error: Plot " + plot.getPlotID() + " not assigned to this member");
            return false;
        }
        plots.remove(plot);
        club.removePlantPlot(plot);
        plot.setAssignedTo("");
        return true;
    }

    public void printAllInfo() {
        System.out.println("Member Name: " + name);
        System.out.println("Member ID: " + memberID);
        System.out.println("Address: " + address.getFullAddress());
        System.out.println("Number of Assigned Plots: " + plots.size());
        for (int i = 0; i < plots.size(); i++) {
            PlantPlot p = plots.get(i);
            System.out.printf("%d. Plot ID: %s, Area: %.1f, Type: %s\n",
                i + 1, p.getPlotID(), p.getAreaInSqMeters(), p.getPlotType());
        }
    }
}

// GardeningClub class
class GardeningClub {
    private final String name;
    private final Address address;
    private final List<PlantPlot> plantPlots = new ArrayList<>();

    public GardeningClub(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public boolean addPlantPlot(PlantPlot plot) {
        if (plantPlots.contains(plot)) {
            System.out.println("Error: Plot " + plot.getPlotID() + " already exists in club");
            return false;
        }
        plantPlots.add(plot);
        return true;
    }

    public boolean removePlantPlot(PlantPlot plot) {
        if (!plantPlots.contains(plot)) {
            System.out.println("Error: Plot " + plot.getPlotID() + " not found in club");
            return false;
        }
        plantPlots.remove(plot);
        return true;
    }

    public void printAllInfo() {
        System.out.println("Gardening Club: " + name);
        System.out.println("Location: " + address.getFullAddress());
        System.out.println("Number of Assigned Plots: " + plantPlots.size());
        System.out.println("List of Plant Plots:");
        for (int i = 0; i < plantPlots.size(); i++) {
            PlantPlot p = plantPlots.get(i);
            System.out.printf("%d. Plot ID: %s, Type: %s\n",
                i + 1, p.getPlotID(), p.getPlotType());
        }
    }
}

// Main class
public class GardeningClubSystem {
    public static void main(String[] args) {
        // Create addresses
        Address clubAddr = new Address("Jalan Bunga Raya", "Kota Bharu", "Kelantan", "Malaysia");
        Address memAddr = new Address("Jalan Hijau", "Kota Bharu", "Kelantan", "Malaysia");
        
        // Create club and member
        GardeningClub club = new GardeningClub("GreenIsGood Club", clubAddr);
        Member m1 = new Member("M001", "Nur Aina", memAddr);

        // Create and configure plots
        PlantPlot p1 = new PlantPlot("P001", "Vegetable");
        p1.addActivity("Planting Tomatoes", 5.0);
        p1.addActivity("Planting Carrots", 2.0);
        p1.removeActivity("Planting Carrots", 2.0);

        PlantPlot p2 = new PlantPlot("P002", "Herbs");
        p2.addActivity("Planted Basil", 3.0);

        // Assign plots
        m1.assignPlot(p1, club);
        m1.assignPlot(p2, club);

        // Print information
        System.out.println("=== CLUB INFORMATION ===");
        club.printAllInfo();
        
        System.out.println("\n=== PLOT 1 DETAILS ===");
        p1.printAllInfo();
        
        System.out.println("\n=== PLOT 2 DETAILS ===");
        p2.printAllInfo();
        
        System.out.println("\n=== MEMBER INFORMATION ===");
        m1.printAllInfo();

        // Test error cases
        System.out.println("\n=== TESTING ERROR CASES ===");
        GardeningClub anotherClub = new GardeningClub("Another Club", clubAddr);
        Member anotherM = new Member("M002", "Another Member", memAddr);
        
        // Try to assign already assigned plot
        anotherM.assignPlot(p1, anotherClub);
        
        // Try to release plot not assigned to this member
        anotherM.releasePlot(p2, club);
    }
}