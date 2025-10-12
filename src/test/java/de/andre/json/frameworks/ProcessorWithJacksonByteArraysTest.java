package de.andre.json.frameworks;

import static org.assertj.core.api.Assertions.assertThat;

import de.andre.kafka.ConsumerRecord;
import de.andre.kafka.Headers;
import de.andre.kafka.Headers.Header;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.junit.jupiter.api.Test;

class ProcessorWithJacksonByteArraysTest {

  private static final byte[] JSON = """
      {"id": "aa","partnerVariationId": "12232-2322","sku": "34324rt-43423"}
      """.getBytes(StandardCharsets.UTF_8);

  private static final Headers HEADERS = new Headers(
      List.of(
          Header.of("ce_type", "item.create"),
          Header.of("ce_time", OffsetDateTime.parse("2025-09-23T14:00Z")
              .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)),
          Header.of("foo", new byte[]{34, 45, 45, 65, 43})
      )
  );

  private static final String EXPECTED_JSON = """
      {"header":{"ce_time":"2025-09-23T14:00:00Z","ce_type":"item.create"},
      "id": "aa","partnerVariationId": "12232-2322","sku": "34324rt-43423"}
      """;

  @Test
  void shouldPreProcessEvent() {
    ProcessorWithJacksonByteArrays sut = new ProcessorWithJacksonByteArrays();
    ConsumerRecord consumerRecord = new ConsumerRecord("item-data", 1, HEADERS, JSON);

    var result = sut.preProcessMessage(consumerRecord);

    assertThat(result.s3PlainPayloadBytes())
        .asString(StandardCharsets.UTF_8)
        .isEqualTo(EXPECTED_JSON);
    assertThat(result.keys())
        .containsExactlyInAnyOrder("12232-2322");
  }
}