import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class App {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://tinchi.qnu.edu.vn/Login");

            driver.manage().window().maximize(); // Maximize the browser window
            Thread.sleep(3000);

            WebElement usernameField = driver.findElement(By.id("username"));
            usernameField.sendKeys("username");
            Thread.sleep(3000);
            
            WebElement passwordField = driver.findElement(By.id("password"));
            passwordField.sendKeys("password");
            Thread.sleep(3000);

            WebElement loginButton = driver.findElement(By.xpath("//input[@value='Đăng nhập']"));
            loginButton.click();
            Thread.sleep(3000);

            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.equals("https://tinchi.qnu.edu.vn/DangKyHocPhan")) {
                System.out.println("Login successful!");
            } else {
                System.out.println("Login failed!");
            }

            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }

        finally {
            driver.quit();
        }
    }
}
