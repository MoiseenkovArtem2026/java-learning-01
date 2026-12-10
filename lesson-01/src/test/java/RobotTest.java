import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RobotTest {

    private Battery battery;
    private TemperatureSensor sensor;
    private Robot robot;

    @BeforeEach
    void setUp(){
        sensor = new TemperatureSensor(22.3);
        battery = new Battery("Li-Po",3.7,3000,sensor);
        robot = new Robot(battery);
    }

    @Test
    //Тест проверяет защиту от прямого изменения исходного экземпляра и независимость вложенного sensor
    void RobotMutabilityTest (){
        battery.setModel("Li-ion");
        battery.setVoltage(36.0);
        battery.setCapacity(10000);
        sensor.setSensor(44.3);
        battery.setSensor(sensor);

        assertEquals("Li-Po",robot.getBattery().getModel());
        assertEquals(3.7,robot.getBattery().getVoltage());
        assertEquals(3000,robot.getBattery().getCapacity());
        assertEquals(22.3,robot.getBattery().getSensor().getSensor());
    }

    @Test
    //Тест проверяет что изменение копии не затрагивает оригинал
    void GetterTest(){
        Battery leaked = robot.getBattery();
        leaked.setCapacity(2000);
        leaked.getSensor().setSensor(66.6);

        assertEquals(3000,robot.getBattery().getCapacity());
        assertEquals(22.3,robot.getBattery().getSensor().getSensor());
    }

    @Test
    //Тест проверяет что два вызова getter вернут разные объекты
    void NotSameGetter(){
        assertNotSame(robot.getBattery(),robot.getBattery());
        assertNotSame(robot.getBattery().getSensor(),robot.getBattery().getSensor());
    }

    @Test
    //Тест проверяет что батарея защищена то изменнений сенсора
    void SetterTest(){
        TemperatureSensor newSensor = new TemperatureSensor(66.6);
        battery.setSensor(newSensor);
        newSensor.setSensor(99.9);

        assertEquals(66.6, battery.getSensor().getSensor());
    }
}
