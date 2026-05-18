import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FirefoxTest {
    public static void main(String[] args) {
        
        // استخدام WebDriverManager لتحميل تعريف Firefox تلقائياً
        WebDriverManager.firefoxdriver().setup();
        
        // تشغيل متصفح Firefox
        WebDriver driver = new FirefoxDriver();
        
        try {
            // الخطوة المطلوب: فتح موقع Javatpoint
            driver.get("https://www.javatpoint.com");
            
            // تكبير نافذة المتصفح
            driver.manage().window().maximize();
            
            // طباعة العنوان في الـ Console للتأكد
            System.out.println("تم فتح الموقع بنجاح. العنوان هو: " + driver.getTitle());
            
            // انتظر 5 ثوانٍ لترى الموقع قبل الإغلاق
            Thread.sleep(5000);
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // الخطوة المطلوبة: إغلاق المتصفح
            driver.quit();
        }
    }
}