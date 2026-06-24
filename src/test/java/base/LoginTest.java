package tests;

// Gọi file BaseTest từ thư mục base qua để sử dụng
import base.BaseTest;
// Nạp tag @Test của JUnit 5 để IntelliJ hiện nút Run màu xanh
import org.junit.jupiter.api.Test;
// Nạp bộ kiểm tra kết quả thông minh của Playwright
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

// Sử dụng từ khóa 'extends BaseTest' để kế thừa toàn bộ việc đóng/mở trình duyệt tự động
public class LoginTest extends BaseTest {

    @Test
    public void testLoginFormDisplay() {
        // Bước 1: Điều hướng đến trang đăng nhập (Biến 'page' được lấy từ BaseTest)
        page.navigate("https://demo.playwright.dev/todomvc");

        // Bước 2: Điền một công việc cần làm vào ô nhập liệu
        page.getByPlaceholder("What needs to be done?").fill("Học Java cùng Playwright");

        // Bước 3: Ấn Enter để thêm công việc
        page.keyboard().press("Enter");

        // Bước 4: Kiểm tra xem công việc đó đã hiển thị trên màn hình chưa
        assertThat(page.getByTestId("todo-title")).hasText("Học Java cùng Playwright");

        // Bạn không cần viết lệnh browser.close() ở đây, JUnit 5 sẽ tự gọi hàm tearDown() ở BaseTest để tắt trình duyệt!
    }
}