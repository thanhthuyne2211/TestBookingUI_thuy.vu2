package hooks;

import api.TestData;
import com.thoughtworks.gauge.AfterScenario;
import com.thoughtworks.gauge.BeforeScenario;
import driver.Browser;

/** Chạy trước và sau mỗi scenario, để các scenario không ảnh hưởng nhau. */
public class ScenarioHooks {

    @BeforeScenario
    public void setUp() {
        Browser.open();
        TestData.start();
    }

    @AfterScenario
    public void tearDown() {
        Browser.close();
    }
}
