package dataProviders;

import org.testng.annotations.DataProvider;
import utils.ConfigReader;
import utils.ExcelUtils;
import utils.TestDataResolver;

import java.io.IOException;

public class LoginDataProvider {
    private static final String TEST_DATA_FILE =
            "src/test/resources/testdata/LoginTestData.xlsx";
    private static final String SHEET_NAME = "LoginData";

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() throws IOException {
        ConfigReader.loadProperties();
        Object[][] data = ExcelUtils.readExcelData(TEST_DATA_FILE, SHEET_NAME);

        for (Object[] row : data) {
            row[3] = TestDataResolver.resolve((String) row[3]);
            row[4] = TestDataResolver.resolve((String) row[4]);
        }
        return data;
    }
}
