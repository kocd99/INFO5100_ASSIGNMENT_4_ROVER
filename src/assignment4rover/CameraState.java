/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment4rover;

/**
 * Camera State implementation of the State Interface
 * @author daghankoc
 * @version 1.0
 */
public class CameraState implements State {

    /**
    * attribute for the camera type
    */
    private String cameraName;
    
    /**
    * attribute to catch the last camera event and use it in testing
    */
    private String cameraEvent;

    //creating the concrete class with the camera name
    public CameraState(String cameraName) {
        this.cameraName = cameraName;
    }

    /**
    * flip switch for the movement state
    * @param rover rover object
    */
    @Override
    public void flipSwitch(Rover rover) {
        rover.setState(new MovementState());
    }

    /**
    * left press state for the camera state
    * @param rover rover object
    * @param seconds seconds pressed
    */
    @Override
    public void leftPress(Rover rover, int seconds) {
        if (seconds == 5) {
            System.out.println(cameraName +" temporizer activated");
            cameraEvent = "temporizer";
        } else {
            System.out.println(cameraName + " picture taken");
            cameraEvent = "picture";
        }
    }

    /**
    * right press state for the camera state change to idle
    * @param rover rover object
    * @param seconds seconds pressed
    */
    @Override
    public void rightPress(Rover rover, int seconds) {
        rover.setState(new IdleState());
    }

    /**
    * right press state for the camera state change to idle
    * @return camera name string
    */
    public String getCameraName() {
        return cameraName;
    }
    
    /**
    * get the camera event last occurred (used for testing)
    * @return string for the camera event
    */
    public String getCameraEvent() {
        return cameraEvent;
    }
}