package pages;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

public class dataProviderTestDemo {

    @DataProvider(name= "basicData") // Multidimensional Array of objects
    public Object[][] basicData()
    {
       return new Object[][]{ {"sam1@gmail.com","sam@1"},{"sam2@gmail.com","sam@2"} };
    }
    
    @Test(dataProvider = "basicData")
    public void fillform(String email, String pass)
    {
        System.out.println(email);
        System.out.println(pass);

    }
    @DataProvider(name = "hashMapData")
    public Object[][] hasMapData()
    {
        HashMap<String, String> user1 = new HashMap<>();
        user1.put("email","sam1@gmail.com");
        user1.put("pass","sam@1");

        HashMap<String, String> user2 = new HashMap<>();
        user2.put("email","sam2@gmail.com");
        user2.put("pass","sam@2");


        return new Object[][]{ {user1},{user2} };
    }

    @DataProvider(name = "jsonData")
    public Object[][] jsonData() throws IOException {
        String jsonContent = new String(Files.readAllBytes(
                Paths.get(System.getProperty("user.dir") + "/src/test/resources/testdata_TC1.json")));

        Type type = new TypeToken<List<HashMap<String, String>>>() {}.getType();
        List<HashMap<String, String>> list = new Gson().fromJson(jsonContent, type);

        Object[][] table = new Object[list.size()][1];
        for (int i = 0; i < list.size(); i++) {
            table[i][0] = list.get(i);
        }
        return table;
    }
    @Test(dataProvider = "jsonData")
    public void testWithJson(HashMap<String, String> input) {
        String email = input.get("email");
        String password = input.get("password");
    }
}
