package OOPSBASICS;

public class car {
  int noOfWheels;
  String color;
  float maxSpeed;
  float currentFuelLiters;
  int noOfSeats;

public void drive()
{
 System.out.println("Car is Driving ");
 currentFuelLiters--;
}
public void addFuel(float fuel)
{
currentFuelLiters += fuel;
}
 
  
}
