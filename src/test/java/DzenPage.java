import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.Keys.ENTER;
import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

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

    public void closeFirstCross() {
        // Explicit wait
        WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        webDriverWait.until(elementToBeClickable(firstCross));
        driver.findElement(firstCross).click();
    }

    public void closeSecondCross() {
        driver.findElement(header).click();
        driver.findElement(secondCross).click();
    }

    public void search(String text) throws InterruptedException {
        WebElement search = driver.findElement(searchIframe);
        search.click();
        search.sendKeys(text);
        search.sendKeys(ENTER);
        Thread.sleep(5000);
    }
}
