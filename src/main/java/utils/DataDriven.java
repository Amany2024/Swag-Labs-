package utils;

import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;

public class DataDriven {

    public static JSONObject jsonReader() {
        try {
            String content = new String(Files.readAllBytes(Paths.get("src/test/resources/testData.json")));
            return new JSONObject(content);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
