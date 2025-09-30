package com.poly.controller;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.awt.*;
import java.net.URI;

@Component
public class StartupRunner implements ApplicationRunner {

    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("Ứng dụng đã khởi động. Đang mở trình duyệt...");

        try {
            String url = "http://localhost:8080/";

            if (Desktop.isDesktopSupported()) {
                Desktop desktop = Desktop.getDesktop();
                if (desktop.isSupported(Desktop.Action.BROWSE)) {
                    desktop.browse(new URI(url));
                } else {
                    // Nếu Desktop.BROWSE không được hỗ trợ, thử cách khác
                    openBrowserFallback(url);
                }
            } else {
                // Nếu Desktop không được hỗ trợ, thử cách khác
                openBrowserFallback(url);
            }
        } catch (Exception e) {
            System.err.println("Không thể mở trình duyệt tự động: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void openBrowserFallback(String url) {
        try {
            String os = System.getProperty("os.name").toLowerCase();

            if (os.contains("win")) {
                Runtime.getRuntime().exec("cmd /c start microsoft-edge:" + url);
            } else if (os.contains("mac")) {
                Runtime.getRuntime().exec("open " + url);
            } else if (os.contains("nix") || os.contains("nux")) {
                Runtime.getRuntime().exec("xdg-open " + url);
            }
        } catch (Exception e) {
            System.err.println("Cũng không thể mở trình duyệt." + e.getMessage());
        }
    }
}
