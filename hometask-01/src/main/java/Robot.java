import java.util.Objects;

public final class Robot {

    private final Battery battery;

    public Robot(Battery battery) {
        this.battery = Objects.requireNonNull(new Battery(battery), "Параметры батареи не должны быть пустыми");
    }

    public Robot(String model, double voltage, int capacity, TemperatureSensor sensor) {
        this.battery = Objects.requireNonNull(new Battery(model, voltage, capacity, sensor), "Параметры батареи не должны быть пустыми");
    }

    public Battery getBattery() {
        return new Battery(battery);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Robot)) return false;
        Robot robot = (Robot) o;

        return battery == robot.battery;
    }

    @Override
    public int hashCode() {
        return Objects.hash(battery);
    }

    @Override
    public String toString() {
        return " модель: " + battery.getModel() + " вольтаж: " + battery.getVoltage() + " вместительность: " + battery.getCapacity() + " температура: " + battery.getTemperature();
    }
}