package assignment4rover;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * State for Rover interface
 * @author daghankoc
 * @version 1.0
 */
public interface State {

    /**
    * Method to be overriden by the state
    * @param rover rover to use the state with
    */
    void flipSwitch(Rover rover);

    /**
    * Method to be overriden by the state
    * @param rover rover to use the state with
    * @param seconds seconds pressed
    */
    default void leftPress(Rover rover, int seconds) {
    }

    /**
    * Method to be overriden by the state
    * @param rover rover to use the state with
    * @param seconds seconds pressed
    */
    default void rightPress(Rover rover, int seconds) {
    }

    /**
    * Method to be overriden by the state
    * @param rover rover to use the state with
    */
    default void leftDoublePress(Rover rover) {
    }

    /**
    * Method to be overriden by the state
    * @param rover rover to use the state with
    */
    default void speedReachedZero(Rover rover) {
    }
}