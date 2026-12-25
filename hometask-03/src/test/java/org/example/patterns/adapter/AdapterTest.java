package org.example.patterns.adapter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AdapterTest {
    @Test
    void convertsFahrenheitToCelsius() {
        TemperatureReader reader =
                new FahrenheitSensorAdapter(new LegacyFahrenheitSensor());

        assertEquals(20.0, reader.readCelsius(), 0.0001);
    }
}
