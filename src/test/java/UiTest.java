import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UiTest {

    private WebDriver webDriver;
    private DzenPage dzenPage;

    @BeforeEach
    public void setUp() {
        webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();

        dzenPage = new DzenPage(webDriver);
    }

    @AfterEach
    public void tearDown() {
        if (webDriver != null) {
            webDriver.quit();
        }
    }

    @Test
    public void searchIntellijIdea() throws InterruptedException {
        dzenPage.open();
        dzenPage.closeFirstCross();
        dzenPage.closeSecondCross();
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
