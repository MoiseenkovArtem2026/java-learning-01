public class Robot {

    private final Battery battery;

    public Robot(Battery battery) {
        this.battery = new Battery(battery);
    }

    public Robot(String model, double voltage, int capacity, TemperatureSensor sensor){
        this.battery = new Battery(model, voltage, capacity, sensor);
    }

    public Battery getBattery() {
        return new Battery(battery);
    }
}