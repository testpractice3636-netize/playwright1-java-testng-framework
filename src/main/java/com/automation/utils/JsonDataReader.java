package com.automation.utils;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonDataReader {

    public static Object[][] getJsonDataAsDataProvider(String resourcePath) {
        try (InputStream is = JsonDataReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new RuntimeException("Test data file not found in classpath: " + resourcePath);
            }
            ObjectMapper mapper = new ObjectMapper();
            List<HashMap<String, String>> dataList = mapper.readValue(
                    is, new TypeReference<List<HashMap<String, String>>>() {});

            Object[][] data = new Object[dataList.size()][1];
            for (int i = 0; i < dataList.size(); i++) {
                data[i][0] = dataList.get(i);
            }
            return data;
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse JSON test data: " + resourcePath, e);
        }
    }
}
