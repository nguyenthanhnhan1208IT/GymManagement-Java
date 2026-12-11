




package nguyenthanhnhanGiT2.entity;

public class GymPackage {

    private int packageId;
    private String packageName;
    private int duration;
    private double price;
    private String description;

    public GymPackage() {
    }

    public GymPackage(int packageId, String packageName,
                      int duration, double price, String description) {

        this.packageId = packageId;
        this.packageName = packageName;
        this.duration = duration;
        this.price = price;
        this.description = description;
    }

    public int getPackageId() {
        return packageId;
    }

    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
