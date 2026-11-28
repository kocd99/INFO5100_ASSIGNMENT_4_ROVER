/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package assignment4rover;


import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Test Suite for the Camera State
 * @author daghankoc
 * @version 1.0
 */
public class CameraStateTest {
    
    public CameraStateTest() {}

    @Test
    public void testCameraOperations() {

        Rover rover = new Rover();
        rover.currentState.flipSwitch(rover);
        rover.currentState.leftPress(rover, 10);

        CameraState camera = (CameraState) rover.currentState;

        camera.leftPress(rover, 5);
        assertEquals("temporizer", camera.getCameraEvent());

        camera.leftPress(rover, 1);
        assertEquals("picture", camera.getCameraEvent());
    }

    @Test
    public void testReturnToIdle() {

        Rover rover = new Rover();
        rover.currentState.flipSwitch(rover);
        rover.currentState.leftPress(rover, 10);

        rover.currentState.rightPress(rover, 1);

        //check if instance of idle state cause creating a new state object each time
        assertTrue(rover.currentState instanceof IdleState);
    }
}
