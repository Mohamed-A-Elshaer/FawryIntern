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
public interface Engine {

    void start();

    void stop();

    void setSpeed(int speed);

    void increase();

    void decrease();
}

