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
public class HybridEngine implements Engine {

    private final GasEngine     gasEngine     = new GasEngine();
    private final ElectricEngine electricEngine = new ElectricEngine();

    private Engine activeEngine;

    private int internalSpeed = 0;

    public HybridEngine() {
        activeEngine = electricEngine;
    }


    @Override
    public void start() {
        System.out.println("HybridEngine starting. handing off to active engine.");
        activeEngine.start();
    }

    @Override
    public void stop() {
        System.out.println("HybridEngine stopping. handing off to active engine.");
        activeEngine.stop();
    }

    @Override
    public void setSpeed(int speed) {
        System.out.println("HybridEngine advised of car speed: " + speed + " km/h");

        if (speed >= 50 && activeEngine == electricEngine) {
            System.out.println("HybridEngine speed >= 50. switching from Electric to Gas.");
            electricEngine.stop();
            gasEngine.start();
            activeEngine = gasEngine;

        } else if (speed < 50 && activeEngine == gasEngine) {
            System.out.println("HybridEngine speed < 50. switching from Gas to Electric.");
            gasEngine.stop();
            electricEngine.start();
            activeEngine = electricEngine;
        }

        this.internalSpeed = speed;
        activeEngine.setSpeed(speed);
    }

    @Override
    public void increase() {
        internalSpeed++;
        activeEngine.increase();
    }

    @Override
    public void decrease() {
        if (internalSpeed > 0) {
            internalSpeed--;
        }
        activeEngine.decrease();
    }
}

