public class Truck implements Vehicle{

   private String type;
   private int week;



    @Override
    public double calculateRentalCost() {
        return 500 * week;
    }

    @Override
    public void displayDetails() {
        System.out.println("Truck type: " + type);
        System.out.println("Weekly Rental: " + 500 +"$");
        System.out.println("Rental cost: " + calculateRentalCost());
    }

    public Truck(String type, int week) {
        this.type = type;
        this.week = week;
    }

    public String getType() {
        return type;
    }

    public int getWeek() {
        return week;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setWeek(int week) {
        this.week = week;
    }

}
