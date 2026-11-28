/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment4rover;

/**
 * Idle State implementation of the State Interface
 * @author daghankoc
 * @version 1.0
 */
public class IdleState implements State {

    /**
    * Flip switch method which would switch the state to movement state
    * @param rover Rover object
    */
    @Override
    public void flipSwitch(Rover rover) {
        rover.setState(new MovementState());
    }

    /**
    * Left press method in the Idle State
    * @param rover Rover object
    * @param seconds how  many seconds it was pressed
    */
    @Override
    public void leftPress(Rover rover, int seconds) {
        if (seconds == 10) {
            rover.setState(new CameraState("16mm camera"));
        } else if (seconds == 5) {
            rover.setState(new CameraState("Color camera"));
        }
    }

    /**
    * Left double press method in the Idle State
    * @param rover Rover object
    */
    @Override
    public void leftDoublePress(Rover rover) {

        rover.setState(new DrillState());
    }
}