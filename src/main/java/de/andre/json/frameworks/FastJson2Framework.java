package de.andre.json.frameworks;

import static de.andre.json.frameworks.CommonEventSearchKeysExtractor.INDEXED_FIELD_NAMES;
import static de.andre.json.frameworks.CommonEventSearchKeysExtractor.INDEXED_PATHS;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import java.io.IOException;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Set;

public class FastJson2Framework {

  public Set<String> extractKeysFromJson(byte[] json) {
    Set<String> searchValues = new HashSet<>();
    try {
      JSONObject root = JSON.parseObject(json);
      addSearchKeysGeneric(searchValues, null, root);
    } catch (IOException e) {
      throw new IllegalArgumentException(e);
    }
    return searchValues;
  }

  public Set<String> extractKeysFromJson(String json) {
    Set<String> searchValues = new HashSet<>();
    try {
      JSONObject root = JSON.parseObject(json);
      addSearchKeysGeneric(searchValues, null, root);
    } catch (IOException e) {
      throw new IllegalArgumentException(e);
    }
    return searchValues;
  }

  private void addSearchKeysGeneric(Set<String> searchValues, String currentPath, JSONObject root)
      throws IOException {

    for (Entry<String, Object> entry : root.entrySet()) {
      String currentFieldName = entry.getKey();
      Object fieldValue = entry.getValue();
      if (fieldValue instanceof JSONObject subObject) {
        String newCurrentPath = createNewPath(currentPath, currentFieldName);
        addSearchKeysGeneric(searchValues, newCurrentPath, subObject);
      } else if (fieldValue instanceof JSONArray subArray) {
        String newCurrentPath = createNewPath(currentPath, currentFieldName);
        for (Object arrayElement : subArray) {
          if (arrayElement instanceof JSONObject subObject) {
            addSearchKeysGeneric(searchValues, newCurrentPath, subObject);
          }
        }
      } else if (fieldValue instanceof String fieldTextValue) {
        // extract fields of interest e.g. partnerVariationId
        if (INDEXED_FIELD_NAMES.contains(currentFieldName)) {
          searchValues.add(fieldTextValue);
        } else {
          String indexPath = createNewPath(currentPath, currentFieldName);
          if (INDEXED_PATHS.contains(indexPath)) {
            searchValues.add(fieldTextValue);
          }
        }
      }
    }
  }

  private static String createNewPath(String currentPath, String currentFieldName) {
    if (currentPath == null) {
      return currentFieldName;
    }
    return currentPath + "." + currentFieldName;
  }
}
