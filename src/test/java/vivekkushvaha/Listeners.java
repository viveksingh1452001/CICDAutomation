package vivekkushvaha;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import vivekkushvaha.tests.TestComponents.BaseTest;
import vivekkushvaha.tests.TestComponents.Extent;

import java.io.IOException;

public class Listeners extends BaseTest implements ITestListener{
    ExtentTest test;
    ExtentReports extent = Extent.getReportObject();
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.log(Status.PASS,"Test passed");

    }

    @Override
    public void onTestFailure(ITestResult result) {
        extentTest.get().fail(result.getThrowable());

        try {
            driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
        }
        catch (Exception e){
            e.printStackTrace();
        }
        String filePath = null;
        try {
            filePath= getScreenshot(result.getMethod().getMethodName(),driver);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        extentTest.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
    }

    public void onTestSkipped(ITestResult result) {
    }

    public void onFinish(ITestContext result){
        extent.flush();
    }
}
