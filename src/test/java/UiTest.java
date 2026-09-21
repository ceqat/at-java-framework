import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class UiTest extends UiBaseTest {

    private DzenPage dzenPage = new DzenPage();

    @Test
    public void searchIntellijIdea() throws InterruptedException {
        dzenPage.openPage();
        dzenPage.closeFirstCross();
        //dzenPage.closeSecondCross();
        dzenPage.search("Intellij Idea");
    }

    @Disabled
    @Test
    public void searchJava() throws InterruptedException {
        dzenPage.openPage();
        dzenPage.closeFirstCross();
        dzenPage.closeSecondCross();
        dzenPage.search("Java");
    }

    @Disabled
    @Test
    public void searchAI() throws InterruptedException {
        dzenPage.openPage();
        dzenPage.closeFirstCross();
        dzenPage.closeSecondCross();
        dzenPage.search("AI");
    }

    @Disabled
    @Test
    public void searchCars() throws InterruptedException {
        dzenPage.openPage();
        dzenPage.closeFirstCross();
        dzenPage.closeSecondCross();
        dzenPage.search("Cars");
    }
}
