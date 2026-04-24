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
public class ElectricEngine implements Engine {

    private int internalSpeed = 0;

    @Override
    public void start() {
        System.out.println("ElectricEngine started.");
    }

    @Override
    public void stop() {
        System.out.println("ElectricEngine stopped.");
    }

    @Override
    public void setSpeed(int speed) {
        System.out.println("ElectricEngine advised of car speed: " + speed + " km/h");
        this.internalSpeed = speed;
    }

    @Override
    public void increase() {
        internalSpeed++;
        System.out.println("ElectricEngine internal speed increased to " + internalSpeed + " km/h");
    }

    @Override
    public void decrease() {
        if (internalSpeed > 0) {
            internalSpeed--;
        }
        System.out.println("ElectricEngine internal speed decreased to " + internalSpeed + " km/h");
    }
}

