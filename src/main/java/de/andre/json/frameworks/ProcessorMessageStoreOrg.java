package de.andre.json.frameworks;

import static de.andre.json.frameworks.CommonEventSearchKeysExtractor.CLOUD_EVENT_HEADER_PREFIX;
import static de.andre.json.frameworks.CommonEventSearchKeysExtractor.HEADER_KEY_SPLUNK_RELEVANT;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import de.andre.kafka.ConsumerRecord;
import de.andre.kafka.Headers.Header;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class ProcessorMessageStoreOrg implements SingleMessageProcessor {

  private static final JacksonStringFramework JACKSON_STRING_FRAMEWORK = new JacksonStringFramework();
  private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

  public CompiledMessage preProcessMessage(ConsumerRecord record) {
    try {
      String event = new String(record.payload(), StandardCharsets.UTF_8);
      String s3Payload = mapToMessagePayload(event, record);
      Set<String> keys = JACKSON_STRING_FRAMEWORK.extractKeysFromJson(event);

      ByteArrayChunk s3Chunk = ByteArrayChunk.ofFull(s3Payload.getBytes(StandardCharsets.UTF_8));
      return new CompiledMessage(ByteArrayChunks.of(s3Chunk), keys);
    } catch (Exception ex) {
      throw new IllegalArgumentException(ex);
    }
  }

  static String mapToMessagePayload(
      String event,
      ConsumerRecord record
  ) throws JsonProcessingException {
    Map<String, String> allHeaders = allRelevantHeaders(record);
    String header = OBJECT_MAPPER.writeValueAsString(allHeaders);

    if (event == null || event.isBlank()) {
      return "{\"header\":" + header + "}";
    }

    int idx = event.indexOf('{');
    if (idx >= 0) {
      return "{\"header\":" + header + ",\n" + event.substring(idx + 1);
    }

    return event;
  }

  private static Map<String, String> allRelevantHeaders(ConsumerRecord record) {
    Map<String, String> relevantHeaders = new TreeMap<>();
    for (Header header : record.headers()) {
      if (header.key().startsWith(CLOUD_EVENT_HEADER_PREFIX)
          || header.key().equals(HEADER_KEY_SPLUNK_RELEVANT)) {
        try {
          relevantHeaders.put(header.key(), new String(header.value(), StandardCharsets.UTF_8));
        } catch (Exception ex) {
          throw new IllegalArgumentException(ex);
        }
      }
    }
    return relevantHeaders;
  }
}
