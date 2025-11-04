package org.example;

import java.util.HashMap;
import java.util.Map;

public class NetworkSwitch {
    private String id;
    private int totalPorts;
    private int freePorts;
    private Map<String, Port> ports;

    public NetworkSwitch(String id, int totalPorts) {
        this.id = id;
        this.totalPorts = totalPorts;
        this.freePorts = 0;
        this.ports = new HashMap<>();
    }

public void addPort(Port port) {
    if (ports.size() >= totalPorts) {
        throw new IllegalStateException("Cannot add more ports. Maximum capacity reached.");
    }
    ports.put(port.getId(), port);
       freePorts++;
}

    public boolean connectDevice(String portId, String deviceName) {
        Port port = ports.get(portId);
        if (port == null) {
            return false;
        }
        if (port.isActive()) {
            return false;
        }
        port.setActive(true);
        port.setConnectedDevice(deviceName);
        freePorts--;
        System.out.println(freePorts + " connect method");
        return true;
    }

    public boolean disconnectDevice(String portId) {
        Port port = ports.get(portId);
        if (port == null || !port.isActive()) {
            return false;
        }
        port.setActive(false);
        port.setConnectedDevice(null);
        freePorts++;
        return true;
    }

    public int getFreePortsCount() {
        return freePorts;
    }

    public int getTotalPortsCount() {
        return totalPorts;
    }
}