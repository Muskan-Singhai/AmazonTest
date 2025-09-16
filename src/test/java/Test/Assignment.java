package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assignment {
	WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void testAmazonFilters() throws InterruptedException {
        // Step 1: Open Amazon
        driver.get("https://www.amazon.in/");
        driver.findElement(By.xpath("//*[text()='Continue shopping']")).click();

        // Step 2: Search for Wrist Watches
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Wrist Watches");
        driver.findElement(By.id("nav-search-submit-button")).click();

        // Step 3: Apply Filters
        // Display: Analogue
        driver.findElement(By.xpath("//span[text()='Analogue']")).click();
        Thread.sleep(3000);

        // Band Material: Leather
        driver.findElement(By.xpath("//span[text()='Leather']")).click();
        Thread.sleep(3000);

        // Brand: Titan
        driver.findElement(By.xpath("//*[@id=\"p_123/230208\"]/span/a/span")).click();
        Thread.sleep(3000);

        // Discount: 25% Off or more
        driver.findElement(By.xpath("//*[@id=\"p_n_pct-off-with-tax/2665400031\"]/span/a/span")).click();
        Thread.sleep(3000);

        // Price Range: 3500 - 5500
        WebElement minSlider = driver.findElement(By.xpath("//*[@id=\"p_36/range-slider_slider-item_lower-bound-slider\"]"));
        WebElement maxSlider = driver.findElement(By.xpath("//*[@id=\"p_36/range-slider_slider-item_upper-bound-slider\"]"));

        Actions actions = new Actions(driver);

        // Move minimum slider to right (e.g., 3500 approx)
        actions.dragAndDropBy(minSlider, 50, 0).perform();

        // Move maximum slider to left (e.g., 5500 approx)
        actions.dragAndDropBy(maxSlider, -50, 0).perform();
        driver.findElement(By.xpath("//*[@id=\"p_36/range-slider\"]/form/div[2]/div[2]/span/span/input")).click();
        
        // Step 4: Get first search result
        WebElement firstWatch = driver.findElement(By.xpath("(//div[@data-component-type='s-search-result'])[1]"));

        String price = firstWatch.findElement(By.cssSelector("span.a-price-whole")).getText();
        String mrp = firstWatch.findElement(By.cssSelector("span.a-text-price")).getText();
      
        // Step 5: Print details
        System.out.println("Price: " + price);
        System.out.println("MRP: " + mrp);
     
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
