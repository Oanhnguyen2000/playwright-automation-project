# 🚀 Hướng Dẫn Tự Học Playwright + Java (Cho Người Mới Bắt Đầu)

Chào mừng bạn đến với thế giới của Playwright và Java! Tài liệu này được biên soạn đặc biệt dành cho người mới, giúp bạn nắm rõ từng ngóc ngách của dự án từ cấu trúc thư mục, các file cấu hình cho đến những dòng code đầu tiên.

---

## 📂 1. Cấu Trúc Thư Mục Dự Án

Một dự án Maven chuẩn sẽ có cấu trúc như sau. Hãy tập trung vào thư mục `src/test/java` vì đây là "sân chơi chính" của bạn hiện tại.

```text
PlayWrightProjectDemo/
├── pom.xml                 # Trái tim của dự án, quản lý thư viện và phiên bản.
└── src/
    ├── main/java/          # (Hiện tại bỏ qua) Sau này dùng để chứa Page Object Model.
    └── test/java/          # 🌟 Nơi chứa toàn bộ code test của bạn
        ├── base/           # Gói (package) chứa các file cấu hình chung.
        │   └── BaseTest.java 
        └── tests/          # Gói chứa các kịch bản test cụ thể.
            └── DemoTest.java
```

*   **`src/test/java`**: Nơi chứa mã nguồn dùng cho việc kiểm thử. IntelliJ và Maven sẽ tự động nhận diện các file trong này là test script.
*   **`base/BaseTest.java`**: Nơi bạn thiết lập những công việc "lặp đi lặp lại" (Mở trình duyệt, tắt trình duyệt).
*   **`tests/`**: Nơi bạn tạo các file bài học (ví dụ: `ClickTest.java`, `FormTest.java`). Mỗi bài học sẽ kế thừa (`extends`) từ `BaseTest`.

---

## 📦 2. Giải Mã File `pom.xml`

File `pom.xml` giúp tải các thư viện từ trên mạng về máy tính của bạn một cách tự động.

### Các Thư Viện (Dependencies) Chính:
1.  **Playwright (v1.60.0)**
    *   *Code:* `<groupId>com.microsoft.playwright</groupId>`
    *   *Ý nghĩa:* Đây là thư viện cốt lõi của Microsoft cung cấp các hàm để điều khiển trình duyệt (Chrome, Firefox, Safari). Bạn đang dùng bản `1.60.0` là một trong những bản rất mới.
2.  **JUnit 5 (Jupiter) (v5.13.4)**
    *   *Code:* `<groupId>org.junit.jupiter</groupId>`
    *   *Ý nghĩa:* Thư viện hỗ trợ quản lý vòng đời của test (chạy hàm nào trước, hàm nào sau, báo cáo kết quả đúng sai).

### Các Plugins Chính:
1.  **Maven Compiler Plugin**
    *   *Ý nghĩa:* Báo cho Maven biết bạn đang dùng **Java 17** để biên dịch code.
2.  **Maven Surefire Plugin**
    *   *Ý nghĩa:* Plugin này chuyên đi tìm và chạy các file có gắn tag `@Test` của JUnit 5.

---

## 💻 3. Mã Nguồn Mẫu (Code Snippets)

### A. Cấu hình dùng chung: `BaseTest.java`

File này giúp bạn không phải viết lại code mở/đóng trình duyệt.

```java
package base;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeEach
    public void setUp() {
        playwright = Playwright.create();
        // Mở trình duyệt Chromium. setHeadless(false) để nhìn thấy trình duyệt chạy.
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();
    }

    @AfterEach
    public void tearDown() {
        // Đóng trình duyệt sau khi test xong để giải phóng RAM
        page.close();
        context.close();
        browser.close();
        playwright.close();
    }
}
```

### B. Bài test đầu tiên: `DemoTest.java`

```java
package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;

public class DemoTest extends BaseTest { // Kế thừa để dùng chung 'page'

    @Test
    public void testPlaywrightHomePage() {
        // 1. Đi tới trang web
        page.navigate("https://playwright.dev");
        
        // 2. In tiêu đề trang ra màn hình console
        System.out.println("Title: " + page.title());
        
        // 3. Đợi 5 giây để quan sát (Chỉ dùng khi mới học, đi làm ít dùng)
        page.waitForTimeout(5000); 
    }
}
```

---

## 🏷️ 4. Ý Nghĩa Các Annotations (Của JUnit 5)

Annotations là các "nhãn" bắt đầu bằng dấu `@` để ra lệnh cho máy tính biết phải làm gì với cái hàm ở ngay dưới nó.

*   `@BeforeEach`: Hàm nằm dưới nhãn này sẽ **LUÔN LUÔN được chạy TRƯỚC** mỗi khi một bài test bắt đầu. Ở đây ta dùng để bật trình duyệt lên.
*   `@AfterEach`: Hàm nằm dưới nhãn này sẽ **LUÔN LUÔN được chạy SAU** mỗi khi một bài test kết thúc (cho dù test đó thành công hay bị lỗi). Ở đây ta dùng để dọn dẹp, đóng trình duyệt lại.
*   `@Test`: Đánh dấu hàm bên dưới là một "Kịch bản kiểm thử". IntelliJ sẽ hiển thị nút "Run" màu xanh bên cạnh các hàm có nhãn này.

*Ví dụ quy trình chạy: `@BeforeEach` (Mở Chrome) -> `@Test` (Vào web, click, gõ) -> `@AfterEach` (Đóng Chrome).*

---

## 🛠️ 5. Các Lệnh Playwright Cơ Bản Cần Nắm

Dưới đây là "vũ khí" để bạn tương tác với các thành phần trên trang web:

1.  **Điều hướng trang:**
    ```java
    page.navigate("https://google.com");
    ```
2.  **Lấy tiêu đề trang (Title):**
    ```java
    String title = page.title();
    ```
3.  **Xác định phần tử (Locators):** Playwright có cách tìm phần tử cực thông minh:
    *   Tìm theo chữ hiển thị: `page.getByText("Đăng nhập")`
    *   Tìm theo vai trò (nút bấm, ô nhập): `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit"))`
    *   Tìm theo Placeholder: `page.getByPlaceholder("Nhập email của bạn...")`
    *   Tìm theo CSS/XPath truyền thống: `page.locator(".btn-primary")`
4.  **Click chuột:**
    ```java
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
    ```
5.  **Gõ chữ vào ô nhập liệu:**
    ```java
    page.getByPlaceholder("Username").fill("admin_user");
    ```
6.  **Nhấn phím (ví dụ phím Enter):**
    ```java
    page.keyboard().press("Enter");
    ```
