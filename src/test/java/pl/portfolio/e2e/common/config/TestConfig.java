package pl.portfolio.e2e.common.config;

public final class TestConfig {

    private static final String DEFAULT_BASE_URL = "https://kpaportfolio.netlify.app";
    private static final String DEFAULT_BACKEND_URL = "https://portfoliobackend-a0n7.onrender.com/petclinic/api";

    private TestConfig() {
    }

    public static String baseUrl() {
        String fromProp = System.getProperty("BASE_URL");
        if (fromProp != null && !fromProp.isBlank()) {
            return fromProp;
        }

        String fromEnv = System.getenv("FRONT_URL");
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv;
        }

        return DEFAULT_BASE_URL;
    }

    public static String backendBaseUrl() {
        String fromProp = System.getProperty("BACKEND_URL");
        if (fromProp != null && !fromProp.isBlank()) {
            return fromProp;
        }

        String fromEnv = System.getenv("BACKEND_URL");
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv;
        }

        return DEFAULT_BACKEND_URL;
    }

    public static boolean headless() {
        String value = System.getProperty("HEADLESS", "false");
        return Boolean.parseBoolean(value);
    }
}
