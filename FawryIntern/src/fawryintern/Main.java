package fawryintern;

import fawryintern.Car;
import fawryintern.CarFactory;
import fawryintern.EngineType;

public class Main {

    public static void main(String[] args) {

        separator("GAS ENGINE CAR");
        testCar(CarFactory.createCar(EngineType.GAS));

        separator("ELECTRIC ENGINE CAR");
        testCar(CarFactory.createCar(EngineType.ELECTRIC));

        separator("HYBRID ENGINE CAR (demonstrates engine switching at 50 km/h)");
        testHybridCar();

        separator("ENGINE REPLACEMENT DEMO");
        testEngineReplacement();
    }

  
    private static void testCar(Car car) {
        car.start();
        car.accelerate();  
        car.accelerate();   
        car.accelerate();   
        car.brake();       
        car.brake();        
        car.brake();       
        car.stop();
    }

   
    private static void testHybridCar() {
        Car car = CarFactory.createCar(EngineType.HYBRID);
        car.start();

       
        car.accelerate();   
        car.accelerate();   
        car.accelerate();   
        car.accelerate();   

        
        car.brake();        
        car.brake();        
        car.brake();        
        car.brake();        

        car.stop();
    }

    private static void testEngineReplacement() {
        System.out.println(">> Creating a Gas car, then upgrading it to Hybrid.");
        Car car = CarFactory.createCar(EngineType.GAS);

        car.start();
        car.accelerate();   
        car.brake();        
        car.stop();

        System.out.println("\n>> Replacing engine with Hybrid...");
        CarFactory.installEngine(car, EngineType.HYBRID);

        car.start();
        car.accelerate();   
        car.accelerate();   
        car.accelerate();   
        car.brake();        
        car.brake();        
        car.brake();        
        car.stop();
    }


    private static void separator(String title) {
        String line = new String(new char[60]).replace("\0", "=");
        System.out.println("\n" + line);
        System.out.println("  " + title);
        System.out.println(line);
    }
}