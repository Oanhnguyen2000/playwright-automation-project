# 📚 Bách Khoa Toàn Thư Playwright + Java
*(Được tổng hợp và biên dịch chi tiết từ Official Documentation: playwright.dev/java/docs/)*

Tài liệu này được thiết kế để bao quát toàn bộ các khía cạnh cốt lõi của Playwright, giúp quá trình chuyển đổi sang kiểm thử tự động (Automation Testing) diễn ra bài bản, đúng chuẩn quốc tế và dễ dàng tra cứu.

---

## 🎯 1. Playwright Test Generator (Codegen) - Công cụ đắc lực
Trước khi tự tay viết từng dòng code, Playwright cung cấp một công cụ "Record & Playback" cực kỳ mạnh mẽ để sinh code tự động. Tính năng này giúp người mới học cực nhanh bằng cách xem Playwright tự sinh code như thế nào khi ta thao tác trên trình duyệt.

**Cách chạy Codegen (Nếu dùng Maven):**
Mở Terminal (hoặc cửa sổ Terminal trong IntelliJ) và gõ lệnh:
```bash
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen demo.playwright.dev/todomvc"
```
*Kết quả:* Một trình duyệt và một cửa sổ Playwright Inspector sẽ hiện ra. Mọi thao tác click, gõ phím của bạn sẽ được tự động dịch thành code Java chuẩn xác (sử dụng đúng `getByRole`, `getByText`).

---

## 🔍 2. Phân loại Locators (Cơ chế tìm kiếm phần tử)

Theo tài liệu chính thức, Playwright phân chia Locators thành 2 nhóm. Bạn **bắt buộc ưu tiên Nhóm 1** để code bền vững (không bị gãy khi dev thay đổi cấu trúc HTML).

### Nhóm 1: Built-in Locators (Khuyên dùng tuyệt đối)
Phản ánh cách người dùng thực tế tương tác với trang web.

1.  **`page.getByRole(AriaRole, options)`**: Định vị bằng ý nghĩa ngữ nghĩa (HTML5).
    *   *Ví dụ:* `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in"))`
    *   *Các role phổ biến:* `BUTTON`, `LINK`, `CHECKBOX`, `HEADING`, `TEXTBOX`, `COMBOBOX`.
2.  **`page.getByText("Nội dung")`**: Tìm phần tử có chứa đoạn text hiển thị.
    *   *Ví dụ:* `page.getByText("Welcome, User", new Page.GetByTextOptions().setExact(true))` (Tìm chính xác tuyệt đối).
3.  **`page.getByLabel("Tên nhãn")`**: Định vị ô input thông qua text của thẻ `<label>` đi kèm. Rất tốt cho form.
    *   *Ví dụ:* `page.getByLabel("Password")`
4.  **`page.getByPlaceholder("Gợi ý")`**: Định vị qua thuộc tính `placeholder` của thẻ input.
5.  **`page.getByAltText("Mô tả ảnh")`**: Dành riêng cho thẻ `<img>`.
6.  **`page.getByTitle("Tiêu đề")`**: Định vị qua thuộc tính `title`.
7.  **`page.getByTestId("id")`**: Tìm theo thuộc tính tự định nghĩa (thường là `data-testid`). Đòi hỏi đội Dev phải hợp tác gắn ID vào code.

### Nhóm 2: Locators Truyền Thống (CSS / XPath)
Chỉ dùng khi Nhóm 1 không thể giải quyết được.
*   *CSS:* `page.locator("button.submit-btn:has-text('Log in')")`
*   *XPath:* `page.locator("//input[@id='username']")`

---

## 🖱️ 3. Actions (Thao Tác Tương Tác)

Tài liệu Playwright liệt kê các thao tác từ cơ bản đến nâng cao:

### Cơ bản
*   **Điền form (Fill):** `page.getByRole(AriaRole.TEXTBOX).fill("John Doe");`
*   **Click chuột:** `page.getByRole(AriaRole.BUTTON).click();`
*   **Double click:** `page.getByText("Item").dblclick();`
*   **Tick checkbox/radio:** `page.getByLabel("Subscribe").check();` (Bỏ tick dùng `.uncheck()`)
*   **Chọn Dropdown `<select>`:** `page.getByLabel("Country").selectOption("Vietnam");`

### Nâng cao
*   **Upload File (Bỏ qua hộp thoại hệ điều hành):**
    ```java
    page.getByLabel("Upload resume").setInputFiles(Paths.get("cv.pdf"));
    ```
*   **Hover chuột (Rất hữu ích cho menu thả xuống):**
    ```java
    page.getByText("Services").hover();
    ```
*   **Focus (Chỉ chỏ chuột vào, chưa click):**
    ```java
    page.getByLabel("Password").focus();
    ```
*   **Drag and Drop (Kéo thả):**
    ```java
    page.locator("#item-to-drag").dragTo(page.locator("#drop-zone"));
    ```
*   **Bấm phím tắt bàn phím (Keyboard Shortcuts):**
    ```java
    page.keyboard().press("Control+A");
    page.keyboard().press("Backspace");
    ```

---

## ✅ 4. Assertions (Kiểm thử tính đúng đắn)

Tài liệu nhấn mạnh việc dùng thư viện `PlaywrightAssertions` vì nó có tính năng **Auto-retrying** (Tự động thử lại nhiều lần cho đến khi đạt timeout, thay vì đánh Fail ngay lập tức).

```java
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

// 1. Kiểm tra trạng thái
assertThat(page.getByRole(AriaRole.BUTTON)).isEnabled();
assertThat(page.getByLabel("Subscribe")).isChecked();
assertThat(page.getByText("Error")).isHidden();

// 2. Kiểm tra văn bản (Text)
assertThat(page.locator(".toast-message")).hasText("Cập nhật thành công");
assertThat(page.locator(".toast-message")).containsText("thành công");

// 3. Kiểm tra thuộc tính / Giá trị
assertThat(page.getByLabel("Username")).hasValue("admin");
assertThat(page.locator("img.logo")).hasAttribute("alt", "Company Logo");

// 4. Kiểm tra URL / Title trang
assertThat(page).hasURL("https://example.com/dashboard");
assertThat(page).hasTitle("Dashboard - Admin");
```

---

## 🚦 5. Xử Lý Chờ Đợi (Navigations & Waits)

**Nguyên tắc vàng của Playwright:** KHÔNG BAO GIỜ DÙNG `Thread.sleep()`.

Playwright tự động chờ các phần tử hiển thị trước khi thao tác (Auto-waiting). Tuy nhiên, có những trường hợp bạn cần chủ động chờ các sự kiện ngầm:

1.  **Chờ một Element xuất hiện (Không thao tác, chỉ chờ nó hiện ra):**
    ```java
    page.getByText("Loading complete").waitFor();
    ```
2.  **Chờ Load trang xong:** (Thường Playwright tự làm việc này khi gọi `page.navigate()`, nhưng đôi khi click một nút làm đổi trang, ta cần đảm bảo trang mới tải xong):
    ```java
    page.waitForLoadState(LoadState.NETWORKIDLE); // Chờ đến khi không còn request mạng nào chạy
    ```
3.  **Chờ một API response (Dùng cho Single Page Application - SPA):**
    ```java
    // Click nút lưu, chờ API /api/users/save trả về kết quả
    page.waitForResponse("**/api/users/save", () -> {
        page.getByText("Lưu cấu hình").click();
    });
    ```

---

## 📸 6. Báo cáo, Ảnh chụp và Video (Debugging)

Khi test chạy thất bại, việc có bằng chứng (evidence) là vô cùng quan trọng. Playwright hỗ trợ "tận răng" vấn đề này:

### Chụp ảnh màn hình (Screenshot)
```java
// Chụp toàn bộ trang đang hiển thị
page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("screenshot.png")));

// Chụp TẤT CẢ trang (từ trên xuống dưới, cuộn tự động)
page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("fullpage.png")).setFullPage(true));

// Chụp RIÊNG một phần tử
page.locator(".header").screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("header.png")));
```

### Quay Video quá trình test
Bạn phải thiết lập điều này khi khởi tạo `BrowserContext` trong file `BaseTest.java`:
```java
context = browser.newContext(new Browser.NewContextOptions()
    .setRecordVideoDir(Paths.get("videos/")) // Nơi lưu video
    .setRecordVideoSize(1280, 720));         // Độ phân giải
```

---

## 🕵️‍♂️ 7. Trace Viewer - Vũ khí tối thượng của Playwright

Đây là tính năng độc quyền và mạnh mẽ nhất. Trace Viewer ghi lại TẤT CẢ: DOM snapshot trước/sau mỗi lần click, console logs, network requests (API), và source code tại dòng bị lỗi.

**Cách bật Trace (viết trong `BaseTest.java`):**
```java
// Bật trace trước khi test bắt đầu (Trong hàm @BeforeEach)
context.tracing().start(new Tracing.StartOptions()
  .setScreenshots(true)
  .setSnapshots(true)
  .setSources(true));

// Lưu trace sau khi test kết thúc (Trong hàm @AfterEach)
context.tracing().stop(new Tracing.StopOptions()
  .setPath(Paths.get("trace.zip")));
```

**Cách xem Trace:**
Sau khi có file `trace.zip`, gõ lệnh vào Terminal:
```bash
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="show-trace trace.zip"
```

---

## 🏗️ 8. Page Object Model (POM) cơ bản

Theo docs, Playwright cực kỳ khuyến khích sử dụng POM để giảm thiểu lặp code và dễ bảo trì khi dự án lớn lên.

**Bước 1: Tạo class đại diện cho Trang (Ví dụ `LoginPage.java`)**
```java
package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {
    private final Page page;
    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginButton;

    // Constructor: Khởi tạo các Locator ngay khi gọi class
    public LoginPage(Page page) {
        this.page = page;
        this.usernameInput = page.getByLabel("Username");
        this.passwordInput = page.getByLabel("Password");
        this.loginButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
    }

    // Hàm thực hiện hành động nghiệp vụ
    public void navigate() {
        page.navigate("https://example.com/login");
    }

    public void login(String user, String pass) {
        usernameInput.fill(user);
        passwordInput.fill(pass);
        loginButton.click();
    }
}
```

**Bước 2: Sử dụng POM trong bài test (`LoginTest.java`)**
```java
package tests;

import base.BaseTest;
import pages.LoginPage;
import org.junit.jupiter.api.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

    @Test
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(page);
        
        loginPage.navigate();
        loginPage.login("admin", "password123");
        
        // Assert tại class test, KHÔNG assert bên trong Page class
        assertThat(page.getByText("Welcome, Admin")).isVisible();
    }
}
```
