# ☕ Cẩm Nang Java Thực Chiến Cho Playwright (Dành Cho Kỹ Sư QC)

Khi mới chuyển sang làm Automation, bạn không cần phải học toàn bộ ngôn ngữ Java khổng lồ như một Lập trình viên Backend. Bạn chỉ cần nắm vững một "tập con" (subset) của Java đủ để thao tác với Playwright và xây dựng framework.

Tài liệu này tổng hợp chính xác những kiến thức Java cốt lõi nhất mà bạn sẽ dùng hàng ngày khi viết test script.

---

## 🧱 1. Biến và Kiểu Dữ Liệu (Lưu trữ Test Data)

Trong Playwright, bạn sẽ liên tục phải lưu trữ URL, tài khoản, mật khẩu, hoặc nội dung text lấy từ trang web.

* **`String` (Chuỗi văn bản):** Dùng nhiều nhất! Dùng để lưu text, locator, URL.
    ```java
    String url = "https://playwright.dev";
    String expectedTitle = "Dashboard";
    ```
* **`int` (Số nguyên):** Dùng để đếm số lượng phần tử, lưu thời gian timeout.
    ```java
    int timeout = 5000;
    int itemCount = page.getByRole(AriaRole.LISTITEM).count();
    ```
* **`boolean` (Đúng / Sai):** Dùng để lưu trạng thái của phần tử.
    ```java
    boolean isVisible = page.getByText("Thành công").isVisible();
    ```

---

## 🏗️ 2. Lớp và Đối Tượng (Classes & Objects)

Đây là nền tảng để bạn xây dựng **Page Object Model (POM)**. 

* **Class (Lớp):** Là bản vẽ thiết kế. Ví dụ, bản vẽ của trang Đăng nhập (`LoginPage`).
* **Object (Đối tượng):** Là thực thể tạo ra từ bản vẽ đó.
* **Từ khóa `new`:** Dùng để tạo ra đối tượng mới.

```java
// 1. Bên trong file LoginPage.java (Khai báo Class)
public class LoginPage {
    // Thuộc tính (Variables)
    Page page;

    // Hàm khởi tạo (Constructor) - Chạy đầu tiên khi gọi chữ 'new'
    public LoginPage(Page page) {
        this.page = page;
    }
}

// 2. Bên trong file Test của bạn (Tạo Object)
LoginPage loginPage = new LoginPage(page); // Gọi hàm khởi tạo
```

---

## ⚙️ 3. Phương Thức (Methods / Hàm)

Phương thức đại diện cho các hành động (Actions). Trong Playwright, bạn sẽ gom các thao tác click, điền form thành các phương thức.

* **Cấu trúc:** `[Phạm vi truy cập] [Kiểu trả về] [Tên hàm]([Tham số])`
* **`void`:** Nghĩa là hàm này chỉ thực hiện hành động (click, type), không trả về dữ liệu gì.

```java
// Hàm không có tham số
public void clickSubmit() {
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
}

// Hàm có tham số truyền vào (Rất hữu ích để tái sử dụng)
public void login(String username, String password) {
    page.getByLabel("Username").fill(username);
    page.getByLabel("Password").fill(password);
    clickSubmit();
}
```

---

## 🗂️ 4. Danh Sách (List) & Vòng Lặp (Loops)

Thường dùng khi bạn cần lấy ra một danh sách sản phẩm, bảng (table), hoặc dropdown và duyệt qua từng cái một.

* **`List<Locator>`**: Lưu một danh sách các phần tử.
* **Vòng lặp `for`**: Duyệt qua danh sách đó.

```java
import java.util.List;

// Lấy tất cả các thẻ <li> trên trang
List<Locator> items = page.getByRole(AriaRole.LISTITEM).all();

// In ra số lượng phần tử
System.out.println("Tổng số item: " + items.size());

// Duyệt qua từng phần tử và in ra text của nó
for (int i = 0; i < items.size(); i++) {
    String text = items.get(i).textContent();
    System.out.println("Item " + i + ": " + text);
}

// Cú pháp viết ngắn gọn hơn (For-each)
for (Locator item : items) {
    System.out.println(item.textContent());
}
```

---

## 🔀 5. Cấu Trúc Rẽ Nhánh (If / Else)

Trong Automation Test, chúng ta **hạn chế dùng if/else để kiểm tra đúng sai** (việc đó để `assertThat` lo). Nhưng `if/else` vẫn hữu ích khi xử lý logic linh hoạt (ví dụ: nếu có popup quảng cáo thì tắt đi, không có thì bỏ qua).

```java
Locator adBanner = page.locator("#promo-banner");

// Nếu banner quảng cáo hiển thị trên màn hình
if (adBanner.isVisible()) {
    page.getByLabel("Close banner").click(); // Tắt nó đi
} else {
    System.out.println("Không có quảng cáo, tiếp tục test.");
}
```

---

## 📂 6. Xử Lý Đường Dẫn File (Paths)

Playwright sử dụng thư viện `java.nio.file.Paths` rất nhiều cho việc upload file, lưu ảnh chụp màn hình, lưu video.

```java
import java.nio.file.Paths;

// Tạo đường dẫn tới file cần upload
page.getByLabel("Upload CV").setInputFiles(Paths.get("src/test/resources/my_cv.pdf"));

// Tạo đường dẫn để lưu ảnh chụp màn hình
page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("bug_screenshot.png")));
```

---

## 🔑 7. Các Từ Khóa Bổ Trợ Thường Gặp

Khi đọc code hoặc viết POM, bạn sẽ hay gặp các từ khóa này:

1.  **`public` / `private` / `protected` (Phạm vi truy cập):**
    * `public`: Ai cũng gọi được (thường dùng cho hàm `@Test` và các hàm action trong POM).
    * `private`: Chỉ nội bộ file đó dùng được (thường dùng để giấu các biến Locator trong POM, không cho class khác tự ý sửa).
    * `protected`: Các class kế thừa dùng được (Như biến `page` trong `BaseTest`).
2.  **`final`:** Đánh dấu một biến là Hằng Số (Không thể bị gán lại giá trị khác). Rất hay dùng trong POM.
    ```java
    // Tránh việc vô tình gán lại biến page thành null
    private final Page page; 
    ```
3.  **`static`:** Biến/Hàm thuộc về Class, không cần dùng từ khóa `new` vẫn gọi được. 
    * Ví dụ bạn hay gọi `Playwright.create()`, hàm `create()` chính là hàm `static`.

---
## 💡 Lời Khuyên Thực Chiến

1. **Đừng cố học thuộc lòng Java:** Hãy học thông qua việc viết test script Playwright. Khi gặp một yêu cầu (ví dụ: "Làm sao tách chuỗi 'Giá: 50.000đ' để lấy mỗi số 50000?"), lúc đó bạn hãy search Google: *Java string split* hoặc *Java regex*.
2. **Tuân thủ quy tắc đặt tên (Naming Convention):**
   * Tên class viết hoa chữ cái đầu: `LoginPage`, `CheckoutTest`.
   * Tên biến và hàm viết thường chữ cái đầu (camelCase): `loginButton`, `clickSubmit()`.
