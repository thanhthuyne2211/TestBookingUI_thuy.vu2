package config;

/** Đọc cấu hình trong thư mục env/default. Gauge nạp các file .properties thành biến môi trường. */
public final class Config {

    private Config() {
    }

    public static String baseUrl() {
        return get("base_url").replaceAll("/+$", "");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static int timeoutSeconds() {
        return Integer.parseInt(get("timeout_seconds"));
    }

    public static String adminUsername() {
        return get("admin_username");
    }

    public static String adminPassword() {
        return get("admin_password");
    }

    private static String get(String key) {
        String value = System.getenv(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Thiếu cấu hình '" + key
                    + "'. Kiểm tra các file .properties trong thư mục env/default.");
        }
        return value.trim();
    }
}
