/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package assignment4rover;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Test Suite for the Drill State
 * @author daghankoc
 * @version 1.0
 */
public class DrillStateTest {
    
    public DrillStateTest() {}

    @Test
    public void testDrillOnOff() {

        Rover rover = new Rover();
        rover.currentState.flipSwitch(rover);
        rover.currentState.leftDoublePress(rover);

        DrillState drill = (DrillState) rover.currentState;

        assertEquals("off", drill.getDrill());

        drill.leftPress(rover, 1);
        assertEquals("on", drill.getDrill());

        drill.leftPress(rover, 1);
        assertEquals("off", drill.getDrill());
    }

    @Test
    public void testReturnToIdle() {

        Rover rover = new Rover();
        rover.currentState.flipSwitch(rover);
        rover.currentState.leftDoublePress(rover);

        DrillState drill = (DrillState) rover.currentState;

        drill.leftPress(rover, 1);
        drill.rightPress(rover, 1);

        assertEquals("off", drill.getDrill());
        //check if instance of idle state cause creating a new state object each time
        assertTrue(rover.currentState instanceof IdleState);
    }

    @Test
    public void testAutomaticDrillShutdown() {

        Rover rover = new Rover();
        rover.currentState.flipSwitch(rover);
        rover.currentState.leftDoublePress(rover);

        DrillState drill = (DrillState) rover.currentState;

        drill.leftPress(rover, 1);
        assertEquals("on", drill.getDrill());

        drill.flipSwitch(rover);

        assertEquals("off", drill.getDrill());
        //check if instance of movement state cause creating a new state object each time
        assertTrue(rover.currentState instanceof MovementState);
    }
}
