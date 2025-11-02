import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
     static void main(String[] args){

         List<Vehicle> rentedVehicle = new ArrayList<>();
         Scanner input = new Scanner(System.in);

         boolean t = true;
         while (t){
             System.out.println("Vehicle Rental System");
             System.out.println("1 - Rent a Car " +
                     "\n2 - Rent a Bike " +
                     "\n3 - Rent a Truck " +
                     "\n4 - View Rented Vehicles " +
                     "\n5 - Exit");
             
             int userChoice = input.nextInt();
             switch (userChoice){
                 case 1:
                     input.nextLine();
                     System.out.print("Enter a Car Model :");
                     String carModel = input.nextLine();
                     System.out.print("Enter a Rental Days :");
                     int rentalDays = input.nextInt();
                     Vehicle car = new Car(carModel , rentalDays);
                     car.displayDetails();
                     rentedVehicle.add(car);
                     break;
                 case 2:
                     input.nextLine();
                     System.out.print("Enter a Bike Model :");
                     String bikeModel = input.nextLine();
                     System.out.print("Enter a Rental hours :");
                     int rentalHour = input.nextInt();
                     Vehicle bike = new Bike(bikeModel , rentalHour);
                     bike.displayDetails();
                     rentedVehicle.add(bike);
                     break;
                 case 3:
                     input.nextLine();
                     System.out.print("Enter a Truck Model :");
                     String truckModel = input.nextLine();
                     System.out.print("Enter a Rental Week :");
                     int rentalWeek = input.nextInt();
                     Vehicle truck = new Truck(truckModel , rentalWeek);
                     truck.displayDetails();
                     rentedVehicle.add(truck);
                     break;
                 case 4:
                     System.out.println("--Rented Vehicles--");
                     for (Vehicle v : rentedVehicle){
                         v.displayDetails();
                         System.out.println("-----");
                     }
                     break;
                 default:
                     t = false;
             }
         }


    }
}