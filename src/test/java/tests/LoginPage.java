package tests;

import com.microsoft.playwright.Page;

public class LoginPage {
    // 1. Biến môi trường
    private Page page;

    // 2. KHU VỰC LƯU "ĐỊA CHỈ" (Locators)
    private   String usernameInput = "#username";
    private String passwordInput = "#password";
    private String loginButton = "button[type='submit']";
    private String flashMessage = "#flash";

    // 3. Hàm khởi tạo (Constructor) - Giúp kết nối trang web hiện tại vào danh bạ
    public  LoginPage(Page page){
        this.page = page;
    }
    // 4. KHU VỰC HÀNH ĐỘNG (Actions)
    // Hàm này bao gộp toàn bộ các thao tác để đăng nhập
    public void login(String username, String password) {
        page.locator(usernameInput).fill(username);
        page.locator(passwordInput).fill(password);
        page.locator(loginButton).click();
    }

    // Hàm lấy "địa chỉ" của thông báo để bên ngoài có thể kiểm tra
    public String getFlashMessageLocator() {
        return flashMessage;
    }



}
