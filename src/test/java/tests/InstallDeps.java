import com.microsoft.playwright.CLI;

public class InstallDeps {
    public static void main(String[] args) throws Exception {
        System.out.println("Đang kiểm tra và cài đặt thư viện hệ thống Windows cho Playwright...");

        // Lệnh này có tác dụng giống hệt như gõ trên Terminal
        CLI.main(new String[]{"install-deps"});

        System.out.println("Cài đặt hoàn tất! Bạn có thể quay lại chạy file FirstScript.");
    }
}