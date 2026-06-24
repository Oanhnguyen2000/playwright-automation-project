# 🚀 Hướng Dẫn Toàn Tập Playwright + Java (Bản Mở Rộng Chuyên Sâu)

Tài liệu này được biên soạn dựa trên tài liệu chính thức của Playwright (https://playwright.dev/java/docs/), chắt lọc những khái niệm quan trọng nhất mà một kỹ sư QC/Tester cần nắm vững khi mới bắt đầu.

---

## 🏗️ 1. Kiến Trúc 3 Tầng Của Playwright

Khác với cơ chế `WebDriver` truyền thống nguyên khối, Playwright phân chia trình duyệt thành 3 tầng rõ rệt. Điều này giúp test chạy cực nhanh và có thể giả lập nhiều user cùng lúc dễ dàng.

1.  **`Browser`**: Đại diện cho một tiến trình trình duyệt (Chromium, Firefox, WebKit). Việc bật Browser tốn khá nhiều tài nguyên, nên ta chỉ khởi tạo 1 lần cho mỗi lượt chạy.
2.  **`BrowserContext`**: Là một "phiên ẩn danh" (Incognito session) hoàn toàn độc lập bên trong Browser. Các Context không chia sẻ cookie hay bộ nhớ đệm với nhau. Bạn có thể mở 2 Context để test chức năng Chat giữa User A và User B trên cùng 1 trình duyệt!
3.  **`Page`**: Là một Tab hoặc một Cửa sổ bật lên bên trong `BrowserContext`. Đây là đối tượng bạn sẽ thao tác nhiều nhất (click, gõ chữ...).

---

## 🔍 2. Locators (Định Vị Phần Tử) - Trái Tim Của Playwright

Playwright cung cấp một bộ Locator thông minh, tự động chờ (auto-waiting). Playwright khuyến khích tìm phần tử dựa trên **những gì người dùng thực sự nhìn thấy**, thay vì phụ thuộc vào cấu trúc code HTML (như XPath phức tạp).

**Các hàm Locator khuyên dùng (getBy...):**
* `page.getByRole()`: Tìm theo vai trò (Nút bấm, Liên kết, Checkbox...). Rất mạnh mẽ.
    * *VD:* `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Đăng nhập"))`
* `page.getByText()`: Tìm theo dòng chữ hiển thị trên màn hình.
    * *VD:* `page.getByText("Chào mừng trở lại")`
* `page.getByLabel()`: Tìm ô nhập liệu thông qua cái Nhãn (Label) gắn với nó.
    * *VD:* `page.getByLabel("Mật khẩu")`
* `page.getByPlaceholder()`: Tìm qua dòng chữ mờ nhạt gợi ý bên trong ô input.
* `page.getByTestId()`: Tìm theo thuộc tính `data-testid` (rất hữu ích nếu dự án của bạn có quy chuẩn thêm id cho test).

**Cách cũ (CSS & XPath) - Dùng khi không thể dùng các cách trên:**
* `page.locator("#username")` (CSS)
* `page.locator("//input[@name='login']")` (XPath)

---

## 🖱️ 3. Actions (Tương Tác Với Phần Tử)

Thay vì phải tự viết các vòng lặp chờ phần tử xuất hiện, Playwright tự động làm điều đó trước khi thực hiện hành động.

1.  **Click chuột:**
    ```java
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
    // Click đúp
    page.getByText("Item").dblclick();
    // Click chuột phải
    page.getByText("Item").click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
    ```

2.  **Gõ văn bản (Fill & PressSequentially):**
    ```java
    // .fill() tự động XÓA sạch văn bản cũ trước khi gõ chữ mới. Rất an toàn!
    page.getByLabel("Email").fill("test@example.com");

    // .pressSequentially() mô phỏng việc con người gõ từng phím một (hữu ích cho các ô tìm kiếm gợi ý tự động).
    page.getByLabel("Search").pressSequentially("Playwright", new Locator.PressSequentiallyOptions().setDelay(100)); // Gõ mỗi chữ cách nhau 100ms
    ```

3.  **Checkbox và Radio Button:**
    ```java
    // Playwright sẽ kiểm tra xem nó đã được tick chưa, nếu chưa mới tick.
    page.getByLabel("Tôi đồng ý với điều khoản").check();
    // Bỏ tick
    page.getByLabel("Đăng ký nhận email").uncheck();
    ```

4.  **Dropdown (Thẻ `<select>`):**
    ```java
    // Chọn theo giá trị (value) hoặc chữ hiển thị (label)
    page.getByLabel("Chọn quốc gia").selectOption("Vietnam");
    ```

5.  **Hover (Rê chuột):**
    ```java
    page.getByText("Menu Danh Mục").hover();
    ```

---

## ⏱️ 4. Auto-waiting (Chờ Thông Minh)

Điểm "ăn tiền" nhất của Playwright. Bạn gần như không bao giờ cần phải dùng đến những lệnh như `Thread.sleep(5000)` hay thiết lập các `Explicit Wait` dài dòng.

Trước khi Playwright thực hiện lệnh `.click()`, nó sẽ tự động kiểm tra đủ các điều kiện sau:
1.  Phần tử đã có mặt trong DOM (Attached).
2.  Phần tử đã hiển thị trên màn hình (Visible).
3.  Phần tử không bị rung lắc, di chuyển do animation (Stable).
4.  Phần tử có thể nhận sự kiện click (Receives Events - không bị một popup nào khác che khuất).
5.  Phần tử không bị vô hiệu hóa (Enabled).

Nếu 1 trong các điều kiện chưa thỏa mãn, Playwright sẽ kiên nhẫn đợi (mặc định tối đa 30 giây) rồi mới báo lỗi `TimeoutError`.

---

## ✅ 5. Assertions (Kiểm Tra Đúng/Sai)

Playwright cung cấp bộ `PlaywrightAssertions` có khả năng **Auto-retrying** (Tự động thử lại). Nghĩa là nếu bạn kiểm tra một dòng chữ chưa xuất hiện, nó sẽ không đánh fail ngay mà sẽ chờ và thử lại liên tục cho đến khi hết giờ.

```java
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

// Kiểm tra trang web có tiêu đề chính xác
assertThat(page).hasTitle("Dashboard");

// Kiểm tra một phần tử đang hiển thị trên màn hình
assertThat(page.getByText("Đăng nhập thành công")).isVisible();

// Kiểm tra một ô input chứa đúng giá trị
assertThat(page.getByLocator("#username")).hasValue("admin");

// Kiểm tra một phần tử có chứa một đoạn text cụ thể
assertThat(page.locator(".error-message")).containsText("Sai mật khẩu");
```

---

## ⚠️ 6. Xử Lý Các Tình Huống Nâng Cao (Alerts, Upload File)

### A. Xử lý Popup hệ thống (Alert, Confirm, Prompt)
Theo mặc định, Playwright sẽ **tự động tắt (Dismiss)** mọi popup Alert sinh ra từ trình duyệt để tránh làm treo tiến trình test. Nếu bạn muốn xác nhận (Accept) nó, bạn phải cài đặt "người lắng nghe" (Listener) trước khi hành động gây ra popup xảy ra.

```java
// Lắng nghe sự kiện xuất hiện Dialog và nhấn OK (Accept)
page.onDialog(dialog -> {
    System.out.println("Nội dung popup: " + dialog.message());
    dialog.accept(); 
});
// Hành động click này sinh ra popup
page.getByText("Xóa dữ liệu").click(); 
```

### B. Upload File
Thay vì phải giả lập thao tác mở cửa sổ Windows để chọn file rất vất vả, Playwright can thiệp thẳng vào thẻ `<input type="file">`.

```java
import java.nio.file.Paths;

// Chỉ định đường dẫn tới file cần tải lên
page.getByLabel("Tải ảnh đại diện").setInputFiles(Paths.get("src/test/resources/avatar.png"));

// Nếu muốn xóa file đã chọn
page.getByLabel("Tải ảnh đại diện").setInputFiles(new Path[0]);
```
