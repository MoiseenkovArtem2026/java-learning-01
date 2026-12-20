import java.util.Objects;

public class TemperatureSensor {

    private double temperature;

    public TemperatureSensor(double temperature) {
        this.temperature = Objects.requireNonNull(temperature, "Температура сенсора не задана");
    }

    public TemperatureSensor(TemperatureSensor other) {
        this.temperature = Objects.requireNonNull(other.temperature, "Температур асенсора не задана");
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double sensor) {
        this.temperature = sensor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TemperatureSensor)) return false;
        TemperatureSensor sensor = (TemperatureSensor) o;

        return temperature == sensor.temperature;
    }

    @Override
    public int hashCode() {
        return Objects.hash(temperature);
    }

    @Override
    public String toString() {
        return "температура: " + temperature;
    }
}

