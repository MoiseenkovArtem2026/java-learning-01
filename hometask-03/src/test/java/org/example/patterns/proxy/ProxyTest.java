package org.example.patterns.proxy;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class ProxyTest {
    @Test
    void loadsRealImageOnlyWhenDisplayIsCalled() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try {
            System.setOut(new PrintStream(output));
            Image image = new ImageProxy("photo.png");

            assertEquals("", output.toString());
            image.display();

            assertTrue(output.toString().contains("Loading photo.png"));
            assertTrue(output.toString().contains("Displaying photo.png"));
        } finally {
            System.setOut(original);
        }
    }

    @Test
    void reusesLoadedImage() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try {
            System.setOut(new PrintStream(output));
            Image image = new ImageProxy("photo.png");
            image.display();
            image.display();

            String result = output.toString();
            assertEquals(1, result.split("Loading photo.png", -1).length - 1);
            assertEquals(2, result.split("Displaying photo.png", -1).length - 1);
        } finally {
            System.setOut(original);
        }
    }
}
