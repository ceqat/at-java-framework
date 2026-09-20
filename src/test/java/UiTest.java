import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class UiTest extends UiBaseTest{

    private DzenPage dzenPage;

    @BeforeEach
    @Override
    public void setUp(){
        super.setUp();
        dzenPage = new DzenPage(driver);
    }

    @Test
    public void searchIntellijIdea() throws InterruptedException {
        dzenPage.open();
        dzenPage.closeFirstCross();
        //dzenPage.closeSecondCross();
        dzenPage.search("Intellij Idea");
    }

    @Disabled
    @Test
    public void searchJava() throws InterruptedException {
        dzenPage.open();
        dzenPage.closeFirstCross();
        dzenPage.closeSecondCross();
        dzenPage.search("Java");
    }

    @Disabled
    @Test
    public void searchAI() throws InterruptedException {
        dzenPage.open();
        dzenPage.closeFirstCross();
        dzenPage.closeSecondCross();
        dzenPage.search("AI");
    }

    @Disabled
    @Test
    public void searchCars() throws InterruptedException {
        dzenPage.open();
        dzenPage.closeFirstCross();
        dzenPage.closeSecondCross();
        dzenPage.search("Cars");
    }
}
