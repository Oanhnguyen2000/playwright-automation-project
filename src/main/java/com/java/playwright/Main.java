package com.java.playwright;

import com.microsoft.playwright.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Main {

    public static void main(String[] args) {
        // Sử dụng cú pháp try-with-resources để tự động giải phóng Playwright khi kết
        // thúc
        try (Playwright playwright = Playwright.create()) {

            // Khởi chạy trình duyệt Chromium ở chế độ có giao diện (Headless = false)
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false));

            // Mở một trang (Tab) mới
            Page page = browser.newPage();

            // Điều hướng trình duyệt tới trang chủ của Playwright
            page.navigate("https://the-internet.herokuapp.com/login");

            // Lấy tiêu đề của trang và in ra màn hình Console
            System.out.println("Title: " + page.title());
            // Tìm ô username và điền dữ liệu
            page.locator("#username").fill("Oanhxinhdep");
            // Tìm ô password và điền
            page.locator("#password").fill("oanh123");
            // Tìm và click nút đăng nhập
            page.locator("button[type = submit]").click();

            // Check alert
            assertThat(page.locator("#flash")).containsText("You");

            // Bắt trình duyệt dừng lại chờ 5 giây để con người kịp quan sát
            page.waitForTimeout(5000);

            // Đóng trình duyệt sạch sẽ
            browser.close();
        }
    }
}