package org.example.patterns.builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BuilderTest {
    @Test
    void buildsComputerWithProvidedValues() {
        Computer computer = new Computer.Builder()
                .processor("Apple M-series")
                .ramGb(16)
                .storageGb(512)
                .wifi(true)
                .build();

        assertEquals("Apple M-series", computer.getProcessor());
        assertEquals(16, computer.getRamGb());
        assertEquals(512, computer.getStorageGb());
        assertTrue(computer.hasWifi());
    }

    @Test
    void refusesToBuildWithoutRequiredFields() {
        assertThrows(IllegalStateException.class,
                () -> new Computer.Builder().build());
    }

    @Test
    void rejectsInvalidRam() {
        assertThrows(IllegalArgumentException.class,
                () -> new Computer.Builder().ramGb(0));
    }
}
