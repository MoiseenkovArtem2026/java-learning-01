package org.example.patterns.adapter;

import java.util.Objects;

public class FahrenheitSensorAdapter implements TemperatureReader {
    private final LegacyFahrenheitSensor sensor;

    public FahrenheitSensorAdapter(LegacyFahrenheitSensor sensor) {
        this.sensor = Objects.requireNonNull(sensor);
    }

    @Override
    public double readCelsius() {
        return (sensor.getTemperatureFahrenheit() - 32) * 5.0 / 9.0;
    }
}
