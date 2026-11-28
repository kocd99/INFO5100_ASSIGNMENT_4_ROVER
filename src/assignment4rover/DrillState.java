/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment4rover;

/**
 * Drill State implementation of the State Interface
 * @author daghankoc
 * @version 1.0
 */
public class DrillState implements State {

    private String drill = "off";

    /**
    * flip switch for the drill state
    * turns the drill of and change the state to movement
    * @param rover rover object
    */
    @Override
    public void flipSwitch(Rover rover) {
        drill = "off";
        rover.setState(new MovementState());
    }

    /**
    * left press for the drill state
    * @param rover rover object
    * @param seconds seconds pressed
    */
    @Override
    public void leftPress(Rover rover, int seconds) {

        if (drill.equals("off")) {
            drill = "on";
        } else {
            drill = "off";
        }
    }

    /**
    * right press for the Drill state
    * @param rover rover object
    * @param seconds seconds pressed
    */
    @Override
    public void rightPress(Rover rover, int seconds) {
        drill = "off";
        rover.setState(new IdleState());
    }

    /**
    * get drill method for testing
    * @return drill status string
    */
    public String getDrill() {
        return drill;
    }
}
