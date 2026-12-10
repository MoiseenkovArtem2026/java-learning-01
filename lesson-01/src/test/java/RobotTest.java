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
    //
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
    //
    void DeepCopyTest (){
        sensor.setSensor(44.2);

        assertEquals(22.3,robot.getBattery().getSensor().getSensor());
    }

    @Test
    //
    void GetterTest(){
        Battery leaked = robot.getBattery();
        leaked.setCapacity(2000);
        leaked.getSensor().setSensor(66.6);

        assertEquals(3000,robot.getBattery().getCapacity());
        assertEquals(22.3,robot.getBattery().getSensor().getSensor());
    }

    @Test
    //
    void NotSameGetter(){
        assertNotSame(robot.getBattery(),robot.getBattery());
        assertNotSame(robot.getBattery().getSensor(),robot.getBattery().getSensor());
    }

    @Test
    //
    void Mutability_InSetSensor(){
        TemperatureSensor secondSensor = new TemperatureSensor(12.3);
        Battery secondBattery = new Battery("li-ion",6.7,67000,secondSensor);
        secondBattery.getSensor().setSensor(34.5);

        assertEquals(12.3, secondBattery.getSensor().getSensor());
    }
}
