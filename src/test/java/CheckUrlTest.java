

import org.junit.Test;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.IOException;

import static org.junit.Assert.assertTrue;

public class CheckUrlTest {

    private static final String TARGET_URL = "https://example.com";

    @Test
    public void testURLAccessibility() throws IOException {
        System.out.println("Testing URL accessibility for: " + TARGET_URL);

        URL url = new URL(TARGET_URL);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);

        int responseCode = connection.getResponseCode();
        System.out.println("Response Code: " + responseCode);

        // 200-399 arasındaki HTTP kodları başarılı kabul edilir
        assertTrue("URL is not accessible. Response code: " + responseCode,
                responseCode >= 200 && responseCode < 400);
    }
}

