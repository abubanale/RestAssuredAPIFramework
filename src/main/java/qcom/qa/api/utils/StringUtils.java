package qcom.qa.api.utils;

public class StringUtils {

    public static String getRandomEmailId() {
        return "abc" + System.currentTimeMillis() + "@app.com";
    }
}
