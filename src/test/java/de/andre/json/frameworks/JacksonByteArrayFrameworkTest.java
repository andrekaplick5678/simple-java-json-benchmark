package de.andre.json.frameworks;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class JacksonByteArrayFrameworkTest {

  private static final byte[] JSON = """
      {
        "id": "aa",
        "partnerVariationId": "12232-2322",
        "sku": "34324rt-43423"
      }
      """.getBytes(StandardCharsets.UTF_8);

  @Test
  void shouldExtractKeys() {
    JacksonByteArrayFramework sut = new JacksonByteArrayFramework();
    var result = sut.extractKeysFromJson(JSON);
    assertThat(result).containsExactlyInAnyOrder("12232-2322");
  }
}