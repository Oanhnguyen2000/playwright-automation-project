package tests;

// Gọi file BaseTest từ thư mục base qua để sử dụng
import base.BaseTest;
// Nạp tag @Test của JUnit 5 để IntelliJ hiện nút Run màu xanh
import com.microsoft.playwright.*;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
// Nạp bộ kiểm tra kết quả thông minh của Playwright
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import java.nio.file.Paths;

// Sử dụng từ khóa 'extends BaseTest' để kế thừa toàn bộ việc đóng/mở trình duyệt tự động
public class LoginTest {

    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;
    LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(0));

        // tạo không gian làm việc mới
        context = browser.newContext();

        //bật camera chụp ảnh, quay dom, lưu network
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true)
        );
        page =context.newPage();


//        page = browser.newPage();
        // Bước 1: Điều hướng đến trang đăng nhập (Biến 'page' được lấy từ BaseTest)
        page.navigate("https://the-internet.herokuapp.com/login");
        loginPage = new LoginPage(page);
    }
    // Khai báo cho bài test biết sẽ lấy dữ liệu từ băng chuyền
        @Test(dataProvider = "loginData")
        //Cung cấp 2 biến (Username, Password) để hứng dữ liệu từ băng chuyền data
        public void TestLoginSuccessful(String username, String password) {
        // Truyền 2 biến vào hàm login thay vì truyền tay

            loginPage.login(username, password);

//            // Tìm ô username và điền dữ liệu
//            page.locator("#username").fill("Oanhxinhdep");
//            // Tìm ô password và điền
//            page.locator("#password").fill("oanh123");
//            // Tìm và click nút đăng nhập
//            page.locator("button[type = submit]").click();
// ✨ Toàn bộ 3 thao tác cũ giờ được thu gọn lại thành đúng 1 dòng khi có danh bạ locators:
         //   loginPage.login("Oanh", "Oanh1234");
            // Check alert
           // assertThat(page.locator("#flash")).containsText("You");
            //Check alert thông qua danh bạ
           assertThat(page.locator(loginPage.getFlashMessageLocator())).containsText("You logged into a secure area");
//            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("anh_dang_nhap.png")));
        }
@AfterMethod
        public void teardown(ITestResult result){
        if (result.getStatus() == ITestResult.FAILURE){
            String fileName = "screenshot_" + result.getName() + ".png";
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(fileName)));

        }
        //Tắt camera sau khi ghi xong
    context.tracing().stop(new Tracing.StopOptions()
            .setPath(Paths.get("Trace.zip"))
    );

        browser.close();
        playwright.close(); //Đóng luôn cả playwright để giải phóng bộ nhớ
    }

    //Tạo băng chuyền data
    @org.testng.annotations.DataProvider(name = "loginData")
    public Object[][] getData(){
        return new Object[][]{
                {"tosmith","SuperSecretPassword"},
                {"Oanh","Dep"},
                {"Hong", "Hao"}
        };
    }

}
