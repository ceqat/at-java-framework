import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.openqa.selenium.Keys.ENTER;

public class UiTest {

    @Test
    public void searchIntellijIdea() throws InterruptedException {
        WebDriver webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();
        webDriver.get("https://dzen.ru/?yredirect=true");

        Thread.sleep(10000);
        By cross = By.xpath("//span[@aria-label='Закрыть']");
        webDriver.findElement(cross).click();
        Thread.sleep(1000);
        webDriver.findElement(By.xpath("//*[@id=\"dzen-header\"]/div[1]/a")).click();
        Thread.sleep(5000);
        webDriver.findElement(By.xpath("/html/body/div[12]/div[2]/div/button")).click();
        Thread.sleep(5000);
        By searchBar = By.xpath("//iframe[@id='ya-search-iframe-283dku']");
        WebElement search = webDriver.findElement(searchBar);
        search.click();
        search.sendKeys("Intellij Idea");
        search.sendKeys(ENTER);
        Thread.sleep(3000);
        webDriver.quit();
    }

    @Test
    public void searchJava() throws InterruptedException {
        WebDriver webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();
        webDriver.get("https://dzen.ru/?yredirect=true");

        Thread.sleep(10000);
        By cross = By.xpath("//span[@aria-label='Закрыть']");
        webDriver.findElement(cross).click();
        Thread.sleep(1000);
        webDriver.findElement(By.xpath("//*[@id=\"dzen-header\"]/div[1]/a")).click();
        Thread.sleep(5000);
        webDriver.findElement(By.xpath("/html/body/div[12]/div[2]/div/button")).click();
        Thread.sleep(5000);
        By searchBar = By.xpath("//iframe[@id='ya-search-iframe-283dku']");
        WebElement search = webDriver.findElement(searchBar);
        search.click();
        search.sendKeys("Java");
        search.sendKeys(ENTER);
        Thread.sleep(3000);
        webDriver.quit();
    }

    @Test
    public void searchAI() throws InterruptedException {
        WebDriver webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();
        webDriver.get("https://dzen.ru/?yredirect=true");

        Thread.sleep(10000);
        By cross = By.xpath("//span[@aria-label='Закрыть']");
        webDriver.findElement(cross).click();
        Thread.sleep(1000);
        webDriver.findElement(By.xpath("//*[@id=\"dzen-header\"]/div[1]/a")).click();
        Thread.sleep(5000);
        webDriver.findElement(By.xpath("/html/body/div[12]/div[2]/div/button")).click();
        Thread.sleep(5000);
        By searchBar = By.xpath("//iframe[@id='ya-search-iframe-283dku']");
        WebElement search = webDriver.findElement(searchBar);
        search.click();
        search.sendKeys("AI");
        search.sendKeys(ENTER);
        Thread.sleep(3000);
        webDriver.quit();
    }

    @Test
    public void searchCars() throws InterruptedException {
        WebDriver webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();
        webDriver.get("https://dzen.ru/?yredirect=true");

        Thread.sleep(10000);
        By cross = By.xpath("//span[@aria-label='Закрыть']");
        webDriver.findElement(cross).click();
        Thread.sleep(1000);
        webDriver.findElement(By.xpath("//*[@id=\"dzen-header\"]/div[1]/a")).click();
        Thread.sleep(5000);
        webDriver.findElement(By.xpath("/html/body/div[12]/div[2]/div/button")).click();
        Thread.sleep(5000);
        By searchBar = By.xpath("//iframe[@id='ya-search-iframe-283dku']");
        WebElement search = webDriver.findElement(searchBar);
        search.click();
        search.sendKeys("Cars");
        search.sendKeys(ENTER);
        Thread.sleep(3000);
        webDriver.quit();
    }
}
