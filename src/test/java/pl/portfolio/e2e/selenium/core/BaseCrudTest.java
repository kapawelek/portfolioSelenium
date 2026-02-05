package pl.portfolio.e2e.selenium.core;

import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import pl.portfolio.e2e.common.config.TestConfig;
import pl.portfolio.e2e.common.utils.ApiResetClient;

@Tag("crud")
@Execution(ExecutionMode.SAME_THREAD)
public abstract class BaseCrudTest extends BaseTest {

    @BeforeEach
    void resetDatabaseBeforeTest() {
        resetDb();
        driver.get(baseUrl);
    }

    @Step("Reset database via backend API")
    protected void resetDb() {
        ApiResetClient.resetDatabase(TestConfig.backendBaseUrl());
    }
}
