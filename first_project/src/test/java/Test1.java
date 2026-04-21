import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // 1. Open home page
        driver.get("http://127.0.0.1:5500/mkce/MASTER/Selenium/Task/src/main/resources/index.html");
        driver.manage().window().maximize();

        Thread.sleep(2000);

        // 2. Click Shop Now
        driver.findElement(By.linkText("Shop Now")).click();

        Thread.sleep(2000);

        // 3. Add product to cart
        driver.findElement(By.xpath("//h3[text()='Lumina Echo Buds']/following::button[1]")).click();

        Thread.sleep(2000);

        // 4. Go to Cart
        driver.findElement(By.linkText("Cart")).click();

        Thread.sleep(2000);

        // 5. Proceed to Checkout
        driver.findElement(By.xpath("//button[text()='Proceed to Checkout']")).click();

        Thread.sleep(2000);

        // 6. Enter Email
        driver.findElement(By.id("email")).sendKeys("vishal22.06.2005@gmail.com");

        Thread.sleep(3000);

        // 7. Switch to iframe (IMPORTANT)
        driver.switchTo().frame(0);

        // 8. Enter Card Details
        driver.findElement(By.xpath("//input[@placeholder='Card Number']")).sendKeys("2345678990");
        driver.findElement(By.xpath("//input[@placeholder='MM/YY']")).sendKeys("04/2026");
        driver.findElement(By.xpath("//input[@placeholder='CVC']")).sendKeys("waterbottle");

        // 9. Switch back to main page
        driver.switchTo().defaultContent();

        Thread.sleep(2000);

        // 10. Place Order
        driver.findElement(By.xpath("//button[text()='Place Order']")).click();

        Thread.sleep(3000);

        driver.quit();
    }
}