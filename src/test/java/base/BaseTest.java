// Định nghĩa package (thư mục) chứa file này trong dự án của bạn
package base;

// Nạp tất cả các lớp cốt lõi của Playwright để điều khiển trình duyệt
import com.microsoft.playwright.*;
// Nạp Annotation để ra lệnh chạy hàm dọn dẹp SAU mỗi bài test của JUnit 5
import org.junit.jupiter.api.AfterEach;
// Nạp Annotation để ra lệnh chạy hàm khởi tạo TRƯỚC mỗi bài test của JUnit 5
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {
    // Khai báo các biến toàn cục (Dùng từ khóa 'protected' để các class test kế
    // thừa có thể dùng lại được)
    protected Playwright playwright; // Biến quản lý tiến trình ngầm của Playwright
    protected Browser browser; // Biến đại diện cho trình duyệt (Chrome/Chromium)
    protected BrowserContext context; // Biến đại diện cho một phiên ẩn danh (Session cách ly)
    protected Page page; // Biến đại diện cho một Tab trình duyệt để tương tác

    // @BeforeEach: Quy định hàm setUp() này luôn luôn tự động chạy TRƯỚC khi mỗi
    // hàm @Test bắt đầu
    @BeforeEach
    public void setUp() {
        // 1. Khởi tạo và kích hoạt công cụ Playwright ngầm
        playwright = Playwright.create();

        // 2. Mở trình duyệt Chromium lên, cấu hình setHeadless(false) để cửa sổ trình
        // duyệt bật ra màn hình
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

        // 3. Tạo một môi trường ẩn danh hoàn toàn mới (Giúp xóa sạch cookie/cache giữa
        // các bài test)
        context = browser.newContext();

        // 4. Mở một Tab (Trang) mới tinh bên trong môi trường ẩn danh đó để chuẩn bị
        // lướt web
        page = context.newPage();
    }

    // @AfterEach: Quy định hàm tearDown() này luôn luôn tự động chạy SAU khi mỗi
    // hàm @Test kết thúc
    @AfterEach
    public void tearDown() {
        // Đóng lần lượt theo thứ tự ngược lại để giải phóng RAM cho máy tính sạch sẽ
        // hoàn toàn
        page.close(); // 1. Đóng Tab trình duyệt hiện tại
        context.close(); // 2. Đóng phiên ẩn danh tương ứng
        browser.close(); // 3. Tắt hẳn cửa sổ trình duyệt
        playwright.close(); // 4. Tắt tiến trình Playwright chạy ngầm
    }
}