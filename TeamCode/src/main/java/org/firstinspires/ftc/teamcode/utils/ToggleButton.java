package org.firstinspires.ftc.teamcode.utils;

public class ToggleButton{
    private boolean previousState;
    private boolean isActive;

    public ToggleButton(boolean initialActiveState){
        this.isActive = initialActiveState;
    }

    public void update(boolean buttonPressed){
        if(buttonPressed && !previousState){
            isActive = !isActive;
        }
        previousState = buttonPressed;
    }
    public boolean get(){
        return isActive;
    }


}