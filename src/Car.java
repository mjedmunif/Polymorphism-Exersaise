import java.util.List;

public class Car implements Vehicle{

    private String model;
    private int days;
    private final double dailyRate = 50;

    public Car(String model , int days){
        this.days = days;
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public int getDays() {
        return days;
    }


    public void setModel(String model) {
        this.model = model;
    }

    public void setDays(int days) {
        this.days = days;
    }

    @Override
    public double calculateRentalCost() {
        return dailyRate * days;
    }

    @Override
    public void displayDetails() {
        System.out.println("Car model: " + model);
        System.out.println("Daily Rental: " + dailyRate +"$");
        System.out.println("Rental cost: " + calculateRentalCost());
    }
}
