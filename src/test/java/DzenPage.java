import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.openqa.selenium.Keys.ENTER;

public class DzenPage {
    private final WebDriver driver;

    private final By firstCross = By.xpath("//span[@aria-label='Закрыть']");
    private final By header = By.xpath("//*[@id=\"dzen-header\"]/div[1]/a");
    private final By secondCross = By.xpath("/html/body/div[12]/div[2]/div/button");
    private final By searchIframe = By.xpath("//iframe[@id='ya-search-iframe-283dku']");

    public DzenPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://dzen.ru/?yredirect=true");
    }

    public void closeFirstCross() throws InterruptedException {
        Thread.sleep(10000);
        driver.findElement(firstCross).click();
    }

    public void closeSecondCross() throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(header).click();
        Thread.sleep(5000);
        driver.findElement(secondCross).click();
    }

    public void search(String text) throws InterruptedException {
        Thread.sleep(5000);
        WebElement search = driver.findElement(searchIframe);
        search.click();
        search.sendKeys(text);
        search.sendKeys(ENTER);
        Thread.sleep(5000);
    }
}
