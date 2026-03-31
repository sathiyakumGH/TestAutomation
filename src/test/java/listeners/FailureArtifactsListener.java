package listeners;

import org.openqa.selenium.*;
import org.testng.*;

import java.nio.file.*;

public class FailureArtifactsListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            Object obj = result.getInstance();
            var field = obj.getClass().getDeclaredField("driver");
            field.setAccessible(true);
            WebDriver driver = (WebDriver) field.get(obj);

            Files.createDirectories(Paths.get("target/artifacts"));

            Files.write(Paths.get("target/artifacts/failure.png"),
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));

            Files.writeString(Paths.get("target/artifacts/source.html"),
                    driver.getPageSource());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
