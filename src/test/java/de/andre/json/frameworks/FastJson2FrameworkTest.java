package de.andre.json.frameworks;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class FastJson2FrameworkTest {
  private static final byte[] JSON = """
      {
        "id": "aa",
        "partnerVariationId": "12232-2322",
        "sku": "34324rt-43423",
        "nullVal": null,
        "boolVal": true,
        "longVal": 43678563486538345,
        "intArr": [1, 2, 3],
        "subObj": {
          "foo": "bar"
        }
      }
      """.getBytes(StandardCharsets.UTF_8);

  @Test
  void shouldExtractKeys() {
    FastJson2Framework sut = new FastJson2Framework();
    var result = sut.extractKeysFromJson(JSON);
    assertThat(result).containsExactlyInAnyOrder("12232-2322");
  }
}