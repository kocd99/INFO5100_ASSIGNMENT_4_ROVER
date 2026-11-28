/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package assignment4rover;

/**
 * Rover State implementation Demo Class
 * @author daghankoc
 * @version 1.0
 */
public class Assignment4Rover {

    /**
     * Main demo method
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Rover rover = new Rover();

        // Movement
        MovementState movement = (MovementState) rover.currentState;

        movement.leftPress(rover, 2);
        System.out.println(movement.getMovDirection());

        movement.rightPress(rover, 5);
        System.out.println(movement.getMovDirection());

        movement.rightPress(rover, 2);
        System.out.println(movement.getMovDirection());

        movement.speedReachedZero(rover);
        System.out.println(movement.getMovDirection());

        // Switch to device mode
        movement.flipSwitch(rover);
        IdleState device = (IdleState) rover.currentState;

        // Camera
        device.leftPress(rover, 10);
        CameraState camera = (CameraState) rover.currentState;

        camera.leftPress(rover, 5);
        camera.leftPress(rover, 1);
        camera.rightPress(rover, 1);

        // Drill
        device = (IdleState) rover.currentState;
        device.leftDoublePress(rover);

        DrillState drill = (DrillState) rover.currentState;

        drill.leftPress(rover, 1);
        System.out.println(drill.getDrill());

        drill.flipSwitch(rover);
        System.out.println(drill.getDrill());
    }
    
}
