package hospital;

public class Ward {

    private String wardId;
    private String wardName;
    private int totalBeds;
    private int availableBeds;

    public Ward(String wardId, String wardName, int totalBeds) {
        this.wardId = wardId;
        this.wardName = wardName;
        this.totalBeds = totalBeds;
        this.availableBeds = totalBeds;
    }

    public String getWardId() {
        return wardId;
    }

    public String getWardName() {
        return wardName;
    }

    public int getTotalBeds() {
        return totalBeds;
    }

    public int getAvailableBeds() {
        return availableBeds;
    }

    public void setAvailableBeds(int n) {
        this.availableBeds = n;
    }

    public void displayInfo() {
        System.out.println("Ward ID        : " + wardId);
        System.out.println("Ward Name      : " + wardName);
        System.out.println("Total Beds     : " + totalBeds);
        System.out.println("Available Beds : " + availableBeds);
        System.out.println("Occupied Beds  : " + (totalBeds - availableBeds));
    }
}