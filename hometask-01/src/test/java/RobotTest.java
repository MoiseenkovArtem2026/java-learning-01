import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RobotTest {

    private Battery battery;
    private TemperatureSensor sensor;
    private Robot robot, original_robot;

    @BeforeEach
    void setUp() {
        sensor = new TemperatureSensor(22.3);
        battery = new Battery("Li-Po", 3.7, 3000, sensor);
        robot = new Robot(battery);
        original_robot = new Robot(battery);
    }

    @Test
        //Тест проверяет защиту от прямого изменения исходного экземпляра и независимость вложенного sensor
    void cannotMutateOriginalOrNestedSensor() {
        battery.setModel("Li-ion");
        battery.setVoltage(36.0);
        battery.setCapacity(10000);
        sensor.setTemperature(44.3);
        battery.setTemperature(sensor);

        assertEquals(robot, original_robot);
    }

    @Test
        //Тест проверяет что изменение копии не затрагивает оригинал
    void copyMutationDoesNotAffectOriginal() {
        Battery leaked = robot.getBattery();
        leaked.setCapacity(2000);
        leaked.getTemperature().setTemperature(66.6);

        assertEquals(3000, robot.getBattery().getCapacity());
        assertEquals(22.3, robot.getBattery().getTemperature().getTemperature());
    }

    @Test
        //Тест проверяет что два вызова getter вернут разные объекты
    void getterReturnsNewInstanceOnEachCall() {
        assertNotSame(robot.getBattery(), robot.getBattery());
        assertNotSame(robot.getBattery().getTemperature(), robot.getBattery().getTemperature());
    }

    @Test
        //Тест проверяет что батарея защищена то изменнений сенсора
    void batteryNotAffectedBySensorChanges() {
        TemperatureSensor newSensor = new TemperatureSensor(66.6);
        battery.setTemperature(newSensor);
        newSensor.setTemperature(99.9);

        assertEquals(66.6, battery.getTemperature().getTemperature());
    }
}
