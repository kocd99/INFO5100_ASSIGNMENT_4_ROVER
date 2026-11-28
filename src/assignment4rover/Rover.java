/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment4rover;

/**
 * Rover class which is the Context of the State pattern in this implementation
 * @author daghankoc
 * @version 1.0
 */
public class Rover {

    /**
    * Current active state attribute
    * default movement state start
    */
    public State currentState = new MovementState();

    /**
    * Rover class which is the Context of the State pattern in this implementation
    * @param state state to set
    */
    public void setState(State state) {
        currentState = state;
    }
    
    /**
    * This method returns the current state of the context
    * @return current state of the context
    */
    public State getState() {
        return currentState;
    }
}