import com.codeborne.selenide.Configuration;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.BeforeEach;

public abstract class UiBaseTest {
    protected static final ProjectConfig CFG = ConfigFactory.create(ProjectConfig.class);

    @BeforeEach
    public void setUp() {
        Configuration.browserSize = "1920*1080";
        int x = 1;
        Configuration.timeout = CFG.timeout();
    }
}
