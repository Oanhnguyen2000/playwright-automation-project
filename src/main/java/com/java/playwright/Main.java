package com.java.playwright;

import com.microsoft.playwright.*;

public class Main {

    public static void main(String[] args) {
        // Sử dụng cú pháp try-with-resources để tự động giải phóng Playwright khi kết thúc
        try (Playwright playwright = Playwright.create()) {

            // Khởi chạy trình duyệt Chromium ở chế độ có giao diện (Headless = false)
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );

            // Mở một trang (Tab) mới
            Page page = browser.newPage();

            // Điều hướng trình duyệt tới trang chủ của Playwright
            page.navigate("https://playwright.dev");

            // Lấy tiêu đề của trang và in ra màn hình Console
            System.out.println("Title: " + page.title());

            // Bắt trình duyệt dừng lại chờ 5 giây để con người kịp quan sát
            page.waitForTimeout(5000);

            // Đóng trình duyệt sạch sẽ
            browser.close();
        }
    }
}