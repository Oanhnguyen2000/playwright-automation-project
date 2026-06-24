# 🚀 Cẩm Nang Nâng Cấp Framework: Từ Newbie Đến Pro
*(Tích hợp hướng dẫn thao tác trực tiếp trên IntelliJ IDEA)*

Tài liệu này bao gồm 3 cấu phần quan trọng nhất giúp bạn nâng cấp tư duy viết code test tự động, đi kèm các mẹo sử dụng công cụ IntelliJ IDEA để tối ưu hóa thời gian làm việc.

---

## 🛠️ CẤU PHẦN 1: NHẬT KÝ SỬ DỤNG INTELIJ ĐỂ DEBUG & SỬA BUG

Khi làm Automation, việc code bị chạy lỗi (Fail) là chuyện xảy ra hàng ngày. Thay vì ngồi đoán mò, bạn hãy sử dụng tính năng **Debug** của IntelliJ.

### 1. Hai lỗi kinh điển của người mới học
* **`TimeoutError` (Quá thời gian chờ):** Playwright tìm một nút bấm hoặc ô nhập liệu quá 30 giây mà không thấy.
    * *Nguyên nhân:* Do trang web tải quá chậm, hoặc do bạn viết sai Locator (sai ID, sai Class, sai chữ).
* **`Element is not visible / not interactable`:** Phần tử có tồn tại trong code HTML của trang web, nhưng nó đang bị ẩn hoặc bị một Popup/Banner quảng cáo khác che khuất, khiến Playwright không click vào được.

### 2. Tuyệt chiêu Debug bằng "Dấu chấm đỏ" (Breakpoint) trên IntelliJ
Thay vì bấm nút Run (mũi tên xanh) cho code chạy vèo một cái rồi lỗi, bạn hãy bắt code **chạy chậm lại từng dòng** để soi lỗi:

* **Bước 1 (Đặt Breakpoint):** Mở file `DemoTest.java`, rê chuột vào khoảng trống giữa số dòng code và lề trái (cạnh dòng code bạn nghi ngờ bị lỗi). Click chuột trái vào đó, một **chấm tròn màu đỏ** sẽ xuất hiện.
* **Bước 2 (Chạy Debug):** Thay vì chọn Run, bạn click chuột phải vào hàm test và chọn 🐛 **Debug 'tên_hàm_test'** (hoặc tổ hợp phím **Shift + F9**).
* **Bước 3 (Soi lỗi):** Trình duyệt sẽ bật lên và dừng lại ngay tại dòng có dấu chấm đỏ. Lúc này, bạn có thể mở tab trình duyệt lên để xem trạng thái thực tế của web.
* **Bước 4 (Chạy tiếp từng dòng):** Trên IntelliJ sẽ hiện ra thanh công cụ Debug. Bấm phím **F8 (Step Over)** để ra lệnh cho Playwright chạy tiếp đúng 1 dòng code tiếp theo.

---

## 📊 CẤU PHẦN 2: QUẢN LÝ TEST DATA ĐỘC LẬP (DATA-DRIVEN)

**Quy tắc vàng:** Không bao giờ được viết chết (hardcode) những thông tin như tài khoản, mật khẩu, link web vào file Test. Nếu ngày mai sếp bảo đổi sang test trên trang web khác, bạn sẽ phải đi sửa từng file một rất vất vả.

### 1. Thao tác trên IntelliJ để tạo thư mục Resources
1.  Chuột phải vào thư mục `src/test/` ➡️ Chọn **New** ➡️ **Directory**.
2.  IntelliJ sẽ gợi ý chữ `resources`, hãy bấm chọn nó. Thư mục này sẽ tự động có biểu tượng hình 4 chiếc sọc nhỏ (thư mục tài nguyên).
3.  Chuột phải vào thư mục `resources` vừa tạo ➡️ Chọn **New** ➡️ **File** ➡️ Đặt tên là `config.properties`.
4.  Dán nội dung này vào file `config.properties`:

```properties
url=https://playwright.dev
username=admin_tester
password=password123
```

### 2. Code mẫu nâng cấp file BaseTest.java để tự động đọc file cấu hình
Hãy cập nhật file `BaseTest.java` của bạn để nó tự động đọc dữ liệu từ file cấu hình trên:

```java
package base;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    protected Properties properties; // Biến dùng để lưu trữ các cấu hình đọc được

    @BeforeEach
    public void setUp() {
        // Đoạn code Java dùng để đọc file config.properties
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            System.out.println("Không tìm thấy file cấu hình config.properties!");
        }

        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();
    }

    @AfterEach
    public void tearDown() {
        page.close();
        context.close();
        browser.close();
        playwright.close();
    }
}
```

Bây giờ, trong file `DemoTest.java`, thay vì gõ cứng link, bạn chỉ cần viết:

```java
page.navigate(properties.getProperty("url")); // Sẽ tự động lấy ra link https://playwright.dev
```

---

## 🏗️ CẤU PHẦN 3: BẢN THIẾT KẾ MÔ HÌNH PAGE OBJECT MODEL (POM)

Khi dự án lớn lên, chúng ta áp dụng mô hình POM để tách biệt hoàn toàn giữa **Nơi quản lý giao diện** và **Nơi viết kịch bản test**.

### 1. Tầng Page (Nằm trong `src/main/java/pages/`)
Tạo file `LoginPage.java`. File này chỉ chứa việc tìm phần tử (Locator) và các hành động thô, **tuyệt đối không chứa lệnh Assert kiểm tra đúng sai**.

```java
package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {
    private final Page page;
    private final Locator usernameField;
    private final Locator passwordField;
    private final Locator loginBtn;

    // Hàm khởi tạo (Constructor) để nạp page từ bên ngoài vào
    public LoginPage(Page page) {
        this.page = page;
        // Định nghĩa các phần tử bằng Built-in Locator thông minh
        this.usernameField = page.getByPlaceholder("Nhập tài khoản");
        this.passwordField = page.getByPlaceholder("Nhập mật khẩu");
        this.loginBtn = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Đăng nhập"));
    }

    // Các hàm hành động (Actions) công việc
    public void submitLoginForm(String user, String pass) {
        usernameField.fill(user);
        passwordField.fill(pass);
        loginBtn.click();
    }
}
```

### 2. Tầng Test (Nằm trong `src/test/java/tests/`)
Tạo file `LoginTest.java`. File này gọi các hành động từ tầng Page ra để chạy kịch bản và **thực hiện lệnh Assert để kết luận bài test**.

```java
package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import pages.LoginPage; // Nạp class LoginPage từ tầng main sang tầng test
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginSuccessfully() {
        // Khởi tạo đối tượng LoginPage và truyền biến 'page' đã được bật từ BaseTest qua
        LoginPage loginPage = new LoginPage(page);
        
        // Điều hướng tới trang cần test thông qua file cấu hình
        page.navigate("https://website-cua-ban.com/login");
        
        // Gọi hàm đăng nhập, truyền dữ liệu từ file config.properties vào
        loginPage.submitLoginForm(properties.getProperty("username"), properties.getProperty("password"));
        
        // Thực hiện Assert kiểm tra kết quả cuối cùng ở tầng test
        assertThat(page.getByText("Chào mừng bạn đã đăng nhập thành công!")).isVisible();
    }
}
```
