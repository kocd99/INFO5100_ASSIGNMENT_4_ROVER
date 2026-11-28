/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package assignment4rover;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Test Suite for the Movement State
 * @author daghankoc
 * @version 1.0
 */
public class MovementStateTest {
    
    public MovementStateTest() {}

    @Test
    public void testForwardMovement() {

        Rover rover = new Rover();

        MovementState state = (MovementState) rover.currentState;

        state.leftPress(rover, 1);
        assertEquals("accelerating", state.getMovDirection());
        state.rightPress(rover, 5);
        assertEquals("constant", state.getMovDirection());
        state.rightPress(rover, 1);
        assertEquals("decelerating", state.getMovDirection());
        state.speedReachedZero(rover);
        assertEquals("idle", state.getMovDirection());
    }
    
    @Test
    public void testBackwardMovement() {

        Rover rover = new Rover();

        MovementState state = (MovementState) rover.currentState;

        state.leftPress(rover, 5);
        assertEquals("backward", state.getMovDirection());
        state.rightPress(rover, 1);
        assertEquals("idle", state.getMovDirection());
    }
}
    
