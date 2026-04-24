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
public class Car {

    private Engine engine;
    private int speed = 0;

  
    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("Car Engine installed: " + engine.getClass().getSimpleName());
    }

    public Engine getEngine() {
        return engine;
    }

  
    public void start() {
        if (engine == null) {
            System.out.println("Car Cannot start. no engine installed!");
            return;
        }
        speed = 0;
        System.out.println("Car Starting... speed reset to 0.");
        engine.start();
    }


    public void stop() {
        if (engine == null) {
            System.out.println("Car Cannot stop. no engine installed!");
            return;
        }
        if (speed != 0) {
            System.out.println("Car Cannot stop. speed is " + speed
                    + " km/h. Brake to 0 first.");
            return;
        }
        System.out.println("Car Stopping...");
        engine.stop();
    }

    public void accelerate() {
        if (speed < 200) {
            speed += 20;
            System.out.println("Car Accelerated — current speed: " + speed + " km/h");
            engine.setSpeed(speed);
        } else {
            System.out.println("Car Already at maximum speed (200 km/h).");
        }
    }

   
    public void brake() {
        if (speed > 0) {
            speed -= 20;
            if (speed < 0) speed = 0;
            System.out.println("Car Braked. current speed: " + speed + " km/h");
            engine.setSpeed(speed);
        } else {
            System.out.println("Car Already stopped (0 km/h).");
        }
    }

    public int getSpeed() {
        return speed;
    }
}

