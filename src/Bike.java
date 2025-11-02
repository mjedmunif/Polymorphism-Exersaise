public class Bike implements Vehicle{

    private String brand;
    private int hour;

    public Bike(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }

    @Override
    public double calculateRentalCost() {
        return 10 * hour;
    }

    @Override
    public void displayDetails() {
        System.out.println("Bike bran: " + brand);
        System.out.println("Hourly Rental: " +10+"$");
        System.out.println("Rental cost: " + calculateRentalCost());
    }

    public String getBrand() {
        return brand;
    }

    public int getHour() {
        return hour;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }


}
