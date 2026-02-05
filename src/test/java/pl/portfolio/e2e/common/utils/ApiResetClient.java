package pl.portfolio.e2e.common.utils;

import java.net.HttpURLConnection;
import java.net.URL;

import static pl.portfolio.e2e.selenium.core.BaseTest.log;

public class ApiResetClient {

    public static void resetDatabase(String backendUrl) {
        try {
            log.info("Resetting database via API...");
            URL url = new URL(backendUrl + "/resetdb");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            int responseCode = conn.getResponseCode();
            if (responseCode != 200) {
                throw new IllegalStateException("DB reset failed, HTTP " + responseCode);
            }
            log.info("Database reset complete.");
        } catch (Exception e) {
            throw new IllegalStateException("Cannot reset database", e);
        }
    }
}
