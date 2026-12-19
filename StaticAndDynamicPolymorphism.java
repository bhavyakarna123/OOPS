package OOPS;
import java.util.*;

abstract class Car3 {
    protected String brand;
    protected String model;
    protected boolean isEngineOn;
    protected int currentSpeed;

    public Car3(String brand, String model){
        this.brand = brand;
        this.model = model;
        this.isEngineOn = false;
        this.currentSpeed = 0;
    }

    public void startEngine(){
        isEngineOn = true;
        System.out.println(brand + " " + model + " : Engine started.");
    }

    public void stopEngine(){
        isEngineOn = false;
        currentSpeed = 0;
        System.out.println(brand + " " + model + " : Engine turned off.");
    }

    public abstract void accelerate();
    public abstract void accelerate(int speed);
    public abstract void brake();
}

class ManualCar3 extends Car3{

    private int currentGear;

    public ManualCar3(String brand, String model){
        super(brand, model);
        this.currentGear = 0;
    }

    public void shiftGear(int gear){
        currentGear = gear;
        System.out.println(brand + " " + model + " : Shifted to gear " + currentGear);
    }

    @Override
    public void accelerate(){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Cannot accelerate! Engine is off.");
            return;
        }
        currentSpeed += 20;
        System.out.println(brand + " " + model + " : Accelerating to " + currentSpeed + "km/h");
    }

    @Override
    public void accelerate(int speed){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Cannot accelerate! Engine is off.");
            return;
        }
        currentSpeed += speed;
        System.out.println(brand + " " + model + " : Accelerating to " + currentSpeed + "km/h");
    }

    @Override
    public void brake(){
        currentSpeed -= 20;
        if(currentSpeed < 0){
            currentSpeed = 0;
        }
        System.out.println(brand + " " + model + " : Braking! Speed is now " + currentSpeed + "km/h");
    }
}

class ElectricCar3 extends Car3{

    private int batteryLevel;

    public ElectricCar3(String brand, String model){
        super(brand,model);
        this.batteryLevel=100;
    }

    public void chargeBattery(){
        batteryLevel = 100;
        System.out.println(brand + " " + model + " : Battery fully charged!");
    }

    @Override
    public void accelerate(){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Cannot accelerate! Engine is off.");
            return;
        }
        if(batteryLevel <= 0){
            System.out.println(brand + " " + model + " : Battery dead! Cannot accelerate.");
            return;
        }
        batteryLevel -= 10;
        currentSpeed += 15;
        System.out.println(brand + " " + model + " : Accelerating to " + currentSpeed + " km/h. Battery at " + batteryLevel + "%.");
    }

    @Override
    public void accelerate(int speed){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Cannot accelerate! Engine is off.");
            return;
        }
        if(batteryLevel <= 0){
            System.out.println(brand + " " + model + " : Battery dead! Cannot accelerate.");
            return;
        }
        batteryLevel -= 10 + speed;
        currentSpeed += speed;
        System.out.println(brand + " " + model + " : Accelerating to " + currentSpeed + " km/h. Battery at " + batteryLevel + "%.");
    }

    @Override
    public void brake(){
        currentSpeed -= 15;
        if(currentSpeed < 0){
            currentSpeed = 0;
        }
        System.out.println(brand + " " + model + " : Regenerative braking! Speed is now " + currentSpeed + " km/h. Battery at " + batteryLevel + "%.");
    }
}
public class StaticAndDynamicPolymorphism {
    public static void main(String[] args) {

        Car3 myManualCar = new ManualCar3("Ford", "Mustang");
        myManualCar.startEngine();
        myManualCar.accelerate();
        myManualCar.accelerate();
        myManualCar.brake();
        myManualCar.stopEngine();

        System.out.println("----------------------------");

        Car3 myElectricCar = new ElectricCar3("Tesla","Model S");
        myElectricCar.startEngine();
        myElectricCar.accelerate();
        myElectricCar.accelerate();
        myElectricCar.brake();
        myElectricCar.stopEngine();
    }
}
