package edu.smartdevice;

public class SmartWatch implements Rechargeable, Connectable {
    private int batteryLevel;
    private boolean connected;
    private String ssid;

    public SmartWatch() {
        // default constructor
    }

    public SmartWatch(int batteryLevel) {
        this.batteryLevel = Math.max(0, Math.min(100, batteryLevel));
    }

    @Override
    public void chargeBattery(int menit) {
        if (menit <= 0) {
            return;
        }
        batteryLevel = Math.min(100, batteryLevel + menit);
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void connectWifi(String ssid) {
        this.ssid = ssid;
        if (ssid != null && !ssid.trim().isEmpty()) {
            connected = true;
        } else {
            connected = false;
        }
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    public String getSsid() {
        return ssid;
    }
}
