package main.java.Inheritance.SingleInheritance;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: SmartHomeThermostat
 *
 * Explanation:
 * Demonstrates single inheritance with Device as superclass and Thermostat
 * adding temperatureSetting while displaying current status.
 */

class Device {
    // Common smart-home device attributes
    protected final String deviceId;
    protected final String status;

    // Initializes device identity and online/offline status
    Device(String deviceId, String status) {
        this.deviceId = deviceId;
        this.status = status;
    }

    // Prints generic device status
    public void displayStatus() {
        System.out.println("Device ID: " + deviceId + " | Status: " + status);
    }
}

class Thermostat extends Device {
    // Thermostat-specific target temperature
    private final double temperatureSetting;

    // Chains to Device constructor and sets target temperature
    Thermostat(String deviceId, String status, double temperatureSetting) {
        super(deviceId, status);
        this.temperatureSetting = temperatureSetting;
    }

    // Overrides displayStatus() to include temperature setting
    @Override
    public void displayStatus() {
        System.out.println("Thermostat -> ID: " + deviceId + " | Status: " + status
                + " | Target Temp: " + temperatureSetting + " C");
    }
}

public class SmartHomeThermostat {
    public static void main(String[] args) {
        // Reference Thermostat via superclass type Device
        Device roomThermostat = new Thermostat("TH-01", "ONLINE", 22.5);

        // Confirm runtime type before calling overridden status display
        if (roomThermostat instanceof Thermostat) {
            roomThermostat.displayStatus();
        }
    }
}
