package tests;

import dataProviders.LoginDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginDataProviderTest {

    @Test
    public void loadsRowsFromLoginDataWorkbook() throws Exception {
        Object[][] data = new LoginDataProvider().getLoginData();

        Assert.assertTrue(data.length > 0, "The login workbook should contain test data");
        for (Object[] row : data) {
            Assert.assertEquals(row.length, 9, "Each workbook row should match LoginTest parameters");
        }
        Assert.assertEquals(data[0][0], "TC001", "The first row should be Excel data, not the header");
    }
}
