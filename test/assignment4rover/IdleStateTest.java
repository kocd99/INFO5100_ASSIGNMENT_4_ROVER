/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package assignment4rover;


import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Test Suite for the Idle State
 * @author daghankoc
 * @version 1.0
 */
public class IdleStateTest {

    public IdleStateTest() {}

    @Test
    public void testSelectColorCamera() {

        Rover rover = new Rover();
        rover.currentState.flipSwitch(rover);
        rover.currentState.leftPress(rover, 5);

        //check if instance of camera state cause creating a new state object each time
        assertTrue(rover.currentState instanceof CameraState);

        CameraState camera = (CameraState) rover.currentState;

        assertEquals("Color camera", camera.getCameraName());
    }

    @Test
    public void testSelect16mmCamera() {

        Rover rover = new Rover();
        rover.currentState.flipSwitch(rover);
        rover.currentState.leftPress(rover, 10);

        //check if instance of camera state cause creating a new state object each time
        assertTrue(rover.currentState instanceof CameraState);

        CameraState camera = (CameraState) rover.currentState;

        assertEquals("16mm camera", camera.getCameraName());
    }

    @Test
    public void testSelectDrill() {

        Rover rover = new Rover();
        rover.currentState.flipSwitch(rover);
        rover.currentState.leftDoublePress(rover);
        
        //check if instance of drill state cause creating a new state object each time
        assertTrue(rover.currentState instanceof DrillState);
    }

    
    @Test
    public void testFlipSwitch() {

        Rover rover = new Rover();
        
        rover.currentState.flipSwitch(rover);
        //check if instance of idle state cause creating a new state object each time
        assertTrue(rover.currentState instanceof IdleState);
        rover.currentState.flipSwitch(rover);
        //check if instance of movement state cause creating a new state object each time
        assertTrue(rover.currentState instanceof MovementState);
    }
}
