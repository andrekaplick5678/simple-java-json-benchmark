package de.andre.json.frameworks;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

public class JacksonStringFramework implements CommonEventSearchKeysExtractor {

  private final ObjectMapper objectMapper = new ObjectMapper();

  @Override
  public Set<String> extractKeysFromJson(byte[] json) {
    return extractKeysFromJson(new String(json, StandardCharsets.UTF_8));
  }

  private Set<String> extractKeysFromJson(String json) {
    Set<String> searchValues = new HashSet<>();
    try {
      JsonParser jsonParser = objectMapper.createParser(json);
      addSearchKeysGeneric(searchValues, jsonParser);
    } catch (IOException e) {
      throw new IllegalArgumentException(e);
    }
    return searchValues;
  }

  private void addSearchKeysGeneric(Set<String> searchValues, JsonParser jsonParser)
      throws IOException {
    JsonToken currentToken = jsonParser.nextToken();
    Deque<String> pathStack = new LinkedList<>();
    Deque<String> arrayFieldNameStack = new LinkedList<>();
    String currentPath = "";
    String currentFieldName = null;
    while (currentToken != null) {
      if (currentToken == JsonToken.FIELD_NAME) {
        currentFieldName = jsonParser.currentName();
      } else if (currentToken == JsonToken.START_OBJECT) {
        if (currentFieldName == null) {
          // root element
          pathStack.push(currentPath);
        } else {
          currentPath += "." + currentFieldName;
          pathStack.push(currentPath);
        }
      } else if (currentToken == JsonToken.END_OBJECT) {
        pathStack.pop();
        currentPath = pathStack.peek();
        if (arrayFieldNameStack.isEmpty()) {
          currentFieldName = null;
        } else {
          currentFieldName = arrayFieldNameStack.peek();
        }
      } else if (currentToken == JsonToken.START_ARRAY) {
        arrayFieldNameStack.push(currentFieldName);
      } else if (currentToken == JsonToken.END_ARRAY) {
        arrayFieldNameStack.pop();
      } else if (currentToken == JsonToken.VALUE_STRING) {
        // extract fields of interest e.g. partnerVariationId
        if (INDEXED_FIELD_NAMES.contains(currentFieldName)) {
          searchValues.add(jsonParser.getText());
        } else {
          String indexPath = currentPath + "." + currentFieldName;
          if (INDEXED_PATHS.contains(indexPath)) {
            searchValues.add(jsonParser.getText());
          }
        }
      }

      currentToken = jsonParser.nextToken();
    }
  }
}
