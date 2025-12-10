import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class base {
    public static void main(String[]args)
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/register?returnUrl=%2Fcart");
        driver.getTitle();
        driver.getCurrentUrl();


    }
}
