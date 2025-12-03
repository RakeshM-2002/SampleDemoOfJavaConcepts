import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SampleDemoApp {

    public static void main(String[] args) {


        System.out.println("Enter a Commands example: run abstract,  run interface, run inheritance, run multiple, run generic, exit");

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("\n -->");
            String cmd = sc.nextLine().trim().toLowerCase();

            switch (cmd) {
                case "run abstract":
                    DemoClass.abstractDemo();
                    break;

                case "run interface":
                    DemoClass.interfaceDemo();
                    break;

                case "run inheritance":
                    DemoClass.inheritanceDemo();
                    break;

                case "run multiple":
                    DemoClass.multipleInterfaceDemo();
                    break;

                case "run generic":
                    DemoClass.genericDemo();
                    break;

                case "exit":
                    System.out.println("Exiting");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid command. Enter valid commands");
            }
        }
    }
}


class DemoClass {

    static void abstractDemo() {
        System.out.println("\n Abstract Class Example");

        Vehicle c = new Car("Toyota");
        Vehicle b = new Bike("Yezdi");

        c.start();
        b.start();

        c.showInfo();
        b.showInfo();
    }

    static void interfaceDemo() {
        System.out.println("\n Interface Example");

        Drivable d = new Car("BMW");
        d.drive();
        d.fuel();
    }

    static void inheritanceDemo() {
        System.out.println("\n Inheritance example");

        ElectricCar e = new ElectricCar("Tata EV", 90);
        e.start();
        e.charge();
    }

    static void multipleInterfaceDemo() {
        System.out.println("\n Multiple Interfaces implement example");

        SmartPhone s = new SmartPhone();
        s.takePhoto();
        s.playSong();
    }

    static void genericDemo() {
        System.out.println("\n Generics example");

        Garage<Vehicle> g = new Garage<>();
        g.park(new Car("Skoda"));
        g.park(new Bike("Hero"));

        g.showAll();
    }
}



abstract class Vehicle {
    private final String name;

    Vehicle(String name) {
        this.name = name;
    }

    public abstract void start();

    public void showInfo() {
        System.out.println("Vehicle Name: " + name);
    }

    public String getName() {
        return name;
    }
}

class Car extends Vehicle implements Drivable {

    Car(String name) {
        super(name);
    }

    @Override
    public void start() {
        System.out.println("Car " + getName() + " started");
    }

    @Override
    public void drive() {
        System.out.println("Car is moving");
    }
}

class Bike extends Vehicle implements Drivable {

    Bike(String name) {
        super(name);
    }

    @Override
    public void start() {
        System.out.println("Bike " + getName() + " started");
    }

    @Override
    public void drive() {
        System.out.println("Bike is moving");
    }
}

class ElectricCar extends Car {

    private final int battery;

    ElectricCar(String name, int battery) {
        super(name);
        this.battery = battery;
    }

    public void charge() {
        System.out.println("Charging battery (" + battery + ")");
    }
}


interface Drivable {
    void drive();

    default void fuel() {
        System.out.println("Low Fuel");
    }
}

interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playSong();
}


class SmartPhone implements Camera, MusicPlayer {

    @Override
    public void takePhoto() {
        System.out.println("Photo clicked");
    }

    @Override
    public void playSong() {
        System.out.println("Playing a song");
    }
}


class Garage<T extends Vehicle> {

    private final List<T> parked = new ArrayList<>();

    public void park(T v) {
        parked.add(v);
        System.out.println("Parked: " + v.getName());
    }

    public void showAll() {
        System.out.println("Vehicles in garage:");
        for (T v : parked) {
            v.showInfo();
        }
    }
}
