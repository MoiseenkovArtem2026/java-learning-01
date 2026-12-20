import java.util.Objects;

public class Battery {

    private String model;
    private double voltage;
    private int capacity;
    private TemperatureSensor temperature;

    public Battery(String model, double voltage, int capacity, TemperatureSensor temperature) {
        this.model = Objects.requireNonNull(model, "Название модели не задано");
        this.voltage = Objects.requireNonNull(voltage, "Вольтаж не указан");
        this.capacity = Objects.requireNonNull(capacity, "Вместительность не указана");
        this.temperature = Objects.requireNonNull(new TemperatureSensor(temperature), "Температура сенсора не указана");
    }

    public Battery(Battery other) {
        this.model = Objects.requireNonNull(other.model, "Название модели не задано");
        this.voltage = Objects.requireNonNull(other.voltage, "Вольтаж не указан");
        this.capacity = Objects.requireNonNull(other.capacity, "Вместительность не указана");
        this.temperature = Objects.requireNonNull(new TemperatureSensor(other.temperature), "Температура сенсора не указана");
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

    public TemperatureSensor getTemperature() {
        return new TemperatureSensor(temperature);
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

    public void setTemperature(TemperatureSensor temperature) {
        this.temperature = new TemperatureSensor(this.temperature);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Battery)) return false;
        Battery battery = (Battery) o;

        return Objects.equals(model, battery.model) && voltage == battery.voltage && capacity == battery.capacity && temperature == battery.temperature;
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, voltage, capacity, temperature);
    }

    @Override
    public String toString() {
        return "модель: " + model + "вольтаж: " + voltage + "вместимость: " + capacity + "температура: " + this.temperature;
    }
}
