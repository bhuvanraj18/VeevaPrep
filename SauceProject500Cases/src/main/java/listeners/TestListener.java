package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;

public class TestListener implements ITestListener {

    private final ExtentReports extent = ExtentManager.getReport();
    private final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        getTest(result);
    }

    private ExtentTest getTest(ITestResult result) {
        ExtentTest currentTest = test.get();
        if (currentTest != null) {
            return currentTest;
        }

        Object[] data = result.getParameters();
        String testName = result.getMethod().getMethodName();
        if (data.length > 1) {
            testName = data[0] + " - " + data[1];
        }

        currentTest = extent.createTest(testName);
        test.set(currentTest);

        if (data.length > 2) {
            currentTest.info("Description: " + data[2]);
        }
        if (data.length > 5) {
            currentTest.info("Expected Result: " + data[5]);
        }
        if (data.length > 6) {
            currentTest.info("Expected Message: " + data[6]);
        }
        if (data.length > 7) {
            currentTest.assignCategory(data[7].toString());
        }
        if (data.length > 8) {
            currentTest.info("Priority: " + data[8]);
        }
        return currentTest;
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        getTest(result).pass("Test Passed");
        test.remove();
        extent.flush();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        getTest(result).fail(result.getThrowable());
        test.remove();
        extent.flush();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        getTest(result).skip(result.getThrowable());
        test.remove();
        extent.flush();
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}