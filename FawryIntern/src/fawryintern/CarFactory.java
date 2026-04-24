/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fawryintern;

/**
 *
 * @author moham
 */
public class CarFactory {

  
    public static Car createCar(EngineType type) {
        Car car = new Car();
        installEngine(car, type);
        return car;
    }

    public static void installEngine(Car car, EngineType type) {
        Engine engine = createEngine(type);
        car.setEngine(engine);
    }

  
    private static Engine createEngine(EngineType type) {
        switch (type) {
            case GAS:return new GasEngine();
            case ELECTRIC:return new ElectricEngine();
            case HYBRID:return new HybridEngine();
            default:
                throw new IllegalArgumentException("Unknown engine type: " + type);
        }
    }

  
}

