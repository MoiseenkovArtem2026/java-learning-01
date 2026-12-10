public class TemperatureSensor {

    private double sensor;

    public TemperatureSensor(double sensor){
        this.sensor = sensor;
    }

    public TemperatureSensor(TemperatureSensor other){
        this.sensor = other.sensor;
    }

    public double getSensor() {
        return sensor;
    }

    public void setSensor(double sensor) {
        this.sensor = sensor;
    }
}
