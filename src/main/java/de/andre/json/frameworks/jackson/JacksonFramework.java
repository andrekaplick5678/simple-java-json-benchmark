package de.andre.json.frameworks.jackson;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;

public class JacksonFramework {

  private final ObjectMapper objectMapper = new ObjectMapper();

  public MolaProductDataDto parseDto(byte[] event) {
    try {
      return objectMapper.readValue(event, MolaProductDataDto.class);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  public MolaProductDataDto parseDtoFromString(String event) {
    try {
      return objectMapper.readValue(event, MolaProductDataDto.class);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
