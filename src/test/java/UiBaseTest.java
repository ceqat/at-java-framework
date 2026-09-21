import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public abstract class UiBaseTest {
    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        Configuration.browserSize = "1920*1080";
        Configuration.timeout = 8000;
    }
}
