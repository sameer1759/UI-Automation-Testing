package pages;

import org.testng.annotations.DataProvider;

public class DataProviderTestDemo {

    @DataProvider(name= "basicData") // Multidimensional Array of objects
    public Object[][] basicData()
    {
    `   return new Object[][]{ {},{},{} };
    }
}
