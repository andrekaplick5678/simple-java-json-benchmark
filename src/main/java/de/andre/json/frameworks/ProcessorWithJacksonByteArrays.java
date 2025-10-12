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

public class ProcessorWithJacksonByteArrays implements SingleMessageProcessor {

  private static final JacksonByteArrayFramework JACKSON_FRAMEWORK = new JacksonByteArrayFramework();
  private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
  public static final byte JSON_START_BYTE = "{".getBytes(StandardCharsets.UTF_8)[0];

  public CompiledMessage preProcessMessage(ConsumerRecord record) {
    try {
      ByteArrayChunks s3Payload = mapToMessagePayload(record.payload(), record);
      Set<String> keys = JACKSON_FRAMEWORK.extractKeysFromJson(record.payload());

      return new CompiledMessage(s3Payload, keys);
    } catch (Exception ex) {
      throw new IllegalArgumentException(ex);
    }
  }

  private static final byte[] PREFIX = "{\"header\":".getBytes(StandardCharsets.UTF_8);
  private static final byte[] MIDDLE = ",\n".getBytes(StandardCharsets.UTF_8);
  private static final byte[] SUFFIX = "}".getBytes(StandardCharsets.UTF_8);

  static ByteArrayChunks mapToMessagePayload(
      byte[] event,
      ConsumerRecord record
  ) throws JsonProcessingException {
    Map<String, String> allHeaders = allRelevantHeaders(record);
    String header = OBJECT_MAPPER.writeValueAsString(allHeaders);

    if (event == null || event.length == 0) {
      return ByteArrayChunks.of(
          ByteArrayChunk.ofFull(PREFIX),
          ByteArrayChunk.ofFull(header.getBytes(StandardCharsets.UTF_8)),
          ByteArrayChunk.ofFull(SUFFIX)
      );
    }

    int idx = indexOfJsonStart(event);
    if (idx >= 0) {
      return ByteArrayChunks.of(
          ByteArrayChunk.ofFull(PREFIX),
          ByteArrayChunk.ofFull(header.getBytes(StandardCharsets.UTF_8)),
          ByteArrayChunk.ofFull(MIDDLE),
          ByteArrayChunk.ofChunkWithOffset(event, idx + 1)
      );
    }

    // event is not a valid JSON, do not add headers
    return ByteArrayChunks.of(ByteArrayChunk.ofFull(event));
  }

  private static int indexOfJsonStart(byte[] event) {
    for (int idx = 0; idx < event.length; idx++) {
      if (event[idx] == JSON_START_BYTE) {
        return idx;
      }
    }
    return -1;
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
