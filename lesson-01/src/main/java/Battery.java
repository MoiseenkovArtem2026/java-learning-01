public class Battery {

    private String model;
    private double voltage;
    private int capacity;
    private TemperatureSensor sensor;

    public Battery (String model, double voltage, int capacity, TemperatureSensor sensor){
        this.model = model;
        this.voltage = voltage;
        this.capacity = capacity;
        this.sensor = new TemperatureSensor(sensor);
    }

    public Battery (Battery other){
        this.model = other.model;
        this.voltage = other.voltage;
        this.capacity = other.capacity;
        this.sensor = new TemperatureSensor(other.sensor);
    }

    public String getModel() {
        return model;
    }

    public double getVoltage() {
        return voltage;
    }

    public int getCapacity() {
        return capacity;
    }

    public TemperatureSensor getSensor() {
        return new TemperatureSensor(sensor);
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setVoltage(double voltage) {
        this.voltage = voltage;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setSensor(TemperatureSensor sensor) {
        this.sensor = new TemperatureSensor(sensor);
    }
}
