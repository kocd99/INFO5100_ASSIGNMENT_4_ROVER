/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment4rover;

/**
 * Movement State implementation of the State Interface
 * @author daghankoc
 * @version 1.0
 */
public class MovementState implements State {

    /**
    * attribute movement direction
    */
    private String movDirection = "idle";

    /**
    * change state to idle state
    * @param rover rover object
    */
    @Override
    public void flipSwitch(Rover rover) {
        rover.setState(new IdleState());
    }

    /**
    * left press for the movement state
    * @param rover rover object
    * @param seconds seconds pressed
    */
    @Override
    public void leftPress(Rover rover, int seconds) {
        if (movDirection.equals("idle")) {
            if (seconds > 3) {
                movDirection = "backward";
            } else {
                movDirection = "accelerating";
            }
        }
    }

    /**
    * right press for the movement state
    * @param rover rover object
    * @param seconds seconds pressed
    */
    @Override
    public void rightPress(Rover rover, int seconds) {

        if (movDirection.equals("backward")) {
            movDirection = "idle";
        } else if (movDirection.equals("accelerating")) {
            if (seconds > 3) {
                movDirection = "constant";
            } else {
                movDirection = "decelerating";
            }

        } else if (movDirection.equals("constant")) {
            movDirection = "decelerating";
        }
    }

    /**
    * left press for the movement state
    * @param rover rover object
    */
    @Override
    public void speedReachedZero(Rover rover) {
        if (movDirection.equals("decelerating")) {
            movDirection = "idle";
        }
    }

    /**
    * get movement direction for testing
    * @return moving direction string
    */
    public String getMovDirection() {
        return movDirection;
    }
}