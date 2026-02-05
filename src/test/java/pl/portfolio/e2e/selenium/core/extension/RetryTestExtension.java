package pl.portfolio.e2e.selenium.core.extension;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.opentest4j.TestAbortedException;

import java.util.logging.Logger;

public class RetryTestExtension implements TestExecutionExceptionHandler {

    private static final Logger LOG = Logger.getLogger(RetryTestExtension.class.getName());

    @Override
    public void handleTestExecutionException(ExtensionContext context, Throwable throwable) throws Throwable {
        if (throwable instanceof TestAbortedException) {
            throw throwable;
        }

        Retry retryAnnotation = context.getTestMethod()
                .flatMap(m -> java.util.Optional.ofNullable(m.getAnnotation(Retry.class)))
                .orElse(context.getRequiredTestClass().getAnnotation(Retry.class));

        if (retryAnnotation == null) {
            throw throwable;
        }

        int maxRetries = retryAnnotation.value();
        String key = context.getRequiredTestMethod().getName() + "_retry_count";
        ExtensionContext.Store store = context.getStore(ExtensionContext.Namespace.create(getClass(), context.getRequiredTestClass()));

        int currentRetry = store.getOrDefault(key, int.class, 0);

        if (currentRetry < maxRetries) {
            store.put(key, currentRetry + 1);
            LOG.warning(() -> String.format("Test %s failed. Retrying... (%d/%d). Reason: %s",
                    context.getDisplayName(), currentRetry + 1, maxRetries, throwable.getMessage()));

        }
        throw throwable;
    }
}