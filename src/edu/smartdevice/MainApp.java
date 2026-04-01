package edu.smartdevice;

public class MainApp {
    public static void main(String[] args) {
        SmartWatch watch = new SmartWatch(50);
        watch.chargeBattery(30);
        watch.connectWifi("CampusNet");

        System.out.println("SmartWatch status:");
        System.out.println("Battery : " + watch.getBatteryLevel() + "%");
        System.out.println("SSID    : " + watch.getSsid());
        System.out.println("Connected: " + watch.isConnected());
    }
}
