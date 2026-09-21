import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
import static org.openqa.selenium.Keys.ENTER;

public class DzenPage {

    private final SelenideElement firstCross = $x("//span[@aria-label='Закрыть']");
    private final SelenideElement header = $x("//*[@id=\"dzen-header\"]/div[1]/a");
    private final SelenideElement secondCross = $x("/html/body/div[12]/div[2]/div/button");
    private final SelenideElement searchIframe = $x("//iframe[@id='ya-search-iframe-283dku']");

    public void openPage() {
        open("https://dzen.ru/?yredirect=true");
    }

    public void closeFirstCross() {
        firstCross.shouldBe(clickable).click();
    }

    public void closeSecondCross() {
        header.shouldBe(clickable).click();
        secondCross.shouldBe(clickable).click();
    }

    public void search(String text) throws InterruptedException {
        searchIframe.shouldBe(clickable).click();
        searchIframe.sendKeys(text);
        searchIframe.sendKeys(ENTER);
        Thread.sleep(5000);
    }
}
