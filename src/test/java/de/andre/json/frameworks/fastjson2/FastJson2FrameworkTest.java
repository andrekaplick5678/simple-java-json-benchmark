package de.andre.json.frameworks.fastjson2;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class FastJson2FrameworkTest {

  private static final byte[] JSON = """
      {
        "id": "aa",
        "partnerVariationId": "12232-2322",
        "sku": "34324rt-43423",
        "whProductType": 33
      }
      """.getBytes(StandardCharsets.UTF_8);

  @Test
  void shouldExtractKeys() {
    FastJson2Framework sut = new FastJson2Framework();
    var result = sut.parseDto(JSON);
    assertThat(result).isNotNull();
    assertThat(result).extracting("whProductType").isEqualTo(33);
    assertThat(result).extracting("stockInventoryType").isNull();
  }
}