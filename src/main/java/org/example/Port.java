package org.example;

public class Port {
    private String id;
    private boolean isActive;
    private String connectedDevice;

    public Port(String id) {
        this.id = id;
        this.isActive = false;
        this.connectedDevice = null;
    }

    public String getId() {
        return id;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getConnectedDevice() {
        return connectedDevice;
    }

    public void setConnectedDevice(String device) {
        this.connectedDevice = device;
    }
}
