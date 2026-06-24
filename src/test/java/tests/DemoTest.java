// Định nghĩa gói (package) chứa file test, nằm trong thư mục src/test/java/tests
package tests;

// Nạp (import) lớp BaseTest từ package 'base' để sử dụng tính năng đóng/mở trình duyệt tự động
import base.BaseTest;
// Nạp nhãn @Test của thư viện JUnit 5 giúp máy tính hiểu đây là một kịch bản kiểm thử
import org.junit.jupiter.api.Test;

// Sử dụng từ khóa 'extends BaseTest' để kế thừa toàn bộ cấu hình.
// Nhờ vậy, class này nghiễm nhiên có sẵn biến 'page' mà không cần khai báo lại.
public class DemoTest extends BaseTest {

    // @Test: Đánh dấu hàm dưới đây là một bài test độc lập.
    // IntelliJ sẽ hiển thị nút Play (mũi tên xanh) ở lề trái để bạn bấm chạy.
    @Test
    public void testPlaywrightHomePage() {
        // 1. Ra lệnh cho tab trình duyệt (page) điều hướng tới địa chỉ trang chủ Playwright
        page.navigate("https://playwright.dev");

        // 2. page.title() lấy ra tiêu đề của trang web hiện tại (dạng chữ - String)
        // System.out.println(...) sẽ in dòng chữ tiêu đề đó xuống ô Console của IntelliJ để bạn xem
        System.out.println("Title: " + page.title());

        // 3. Ép trình duyệt đứng im trong 5000 mili-giây (tương đương 5 giây) để bạn kịp nhìn giao diện
        // Lưu ý: Hàm này chỉ dùng khi mới học để debug, khi viết code đi làm thực tế ta sẽ xóa đi.
        page.waitForTimeout(5000);

        // Kịch bản kết thúc tại đây.
        // Hệ thống sẽ tự động chạy tiếp hàm tearDown() ở file BaseTest để đóng trình duyệt, bạn không cần viết lệnh close ở đây.
    }
}




//package tests;
//
//import base.BaseTest;
//import org.junit.jupiter.api.Test;
//// Nạp bộ kiểm tra kết quả (Assertion) thông minh của Playwright
//import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
//
//public class DemoTest extends BaseTest {
//
//    @Test
//    public void testPlaywrightHomePageAndClick() {
//        // Bước 1: Vào trang chủ Playwright
//        page.navigate("https://playwright.dev");
//
//        // Bước 2: Tìm cái nút có chữ "Get started" trên màn hình và CLICK vào nó
//        // Playwright tự động đợi nút này xuất hiện rồi mới click (Auto-waiting)
//        page.getByRole(com.microsoft.playwright.options.AriaRole.LINK,
//                new com.microsoft.playwright.Page.GetByRoleOptions().setName("Get started")).click();
//
//        // Bước 3: Sau khi click, trang web sẽ chuyển hướng sang trang Tài liệu (Docs)
//        // Chúng ta dùng Assertion để kiểm tra xem URL mới có chứa chữ "/docs/intro" hay không
//        assertThat(page).hasURL("https://playwright.dev/docs/intro");
//
//        // Bước 4: Kiểm tra xem thanh menu bên trái có hiển thị chữ "Installation" hay không
//        assertThat(page.getByRole(com.microsoft.playwright.options.AriaRole.HEADING,
//                new com.microsoft.playwright.Page.GetByRoleOptions().setName("Installation"))).isVisible();
//    }
//}