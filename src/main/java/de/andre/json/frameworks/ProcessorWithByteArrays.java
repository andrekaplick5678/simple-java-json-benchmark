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

public class ProcessorWithByteArrays implements SingleMessageProcessor {

  private static final JacksonByteArrayFramework JACKSON_FRAMEWORK = new JacksonByteArrayFramework();
  private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
  public static final byte JSON_START_BYTE = "{".getBytes(StandardCharsets.UTF_8)[0];

  public CompiledMessage preProcessMessage(ConsumerRecord record) {
    try {
      byte[] s3Payload = mapToMessagePayload(record.payload(), record);
      Set<String> keys = JACKSON_FRAMEWORK.extractKeysFromJson(record.payload());

      return new CompiledMessage(s3Payload, keys);
    } catch (Exception ex) {
      throw new IllegalArgumentException(ex);
    }
  }

  private static final byte[] PREFIX = "{\"header\":".getBytes(StandardCharsets.UTF_8);
  private static final byte[] MIDDLE = ",\n".getBytes(StandardCharsets.UTF_8);
  private static final byte[] SUFFIX = "}".getBytes(StandardCharsets.UTF_8);

  static byte[] mapToMessagePayload(
      byte[] event,
      ConsumerRecord record
  ) throws JsonProcessingException {
    Map<String, String> allHeaders = allRelevantHeaders(record);
    String header = OBJECT_MAPPER.writeValueAsString(allHeaders);

    if (event == null || event.length == 0) {
      return concatByteArrays(PREFIX, header.getBytes(StandardCharsets.UTF_8), SUFFIX);
    }

    int idx = indexOf(event, JSON_START_BYTE);
    if (idx >= 0) {
      return concatByteArraysCutBytesOfLastElement(PREFIX, header.getBytes(StandardCharsets.UTF_8),
          MIDDLE, event, idx + 1);
    }

    // event is not a valid JSON, do not add headers
    return event;
  }

  private static byte[] concatByteArraysCutBytesOfLastElement(byte[] a, byte[] b,
      byte[] c, byte[] last, int index) {
    int lenLast = last.length - index;
    int sumLen = a.length + b.length + c.length + lenLast;
    byte[] bytes = new byte[sumLen];
    System.arraycopy(a, 0, bytes, 0, a.length);
    System.arraycopy(b, 0, bytes, a.length, b.length);
    System.arraycopy(c, 0, bytes, a.length + b.length, c.length);
    System.arraycopy(last, index, bytes, a.length + b.length + c.length, lenLast);
    return bytes;
  }

  private static byte[] concatByteArrays(byte[] a, byte[] b, byte[] c) {
    int sumLen = a.length + b.length + c.length;
    byte[] bytes = new byte[sumLen];
    System.arraycopy(a, 0, bytes, 0, a.length);
    System.arraycopy(b, 0, bytes, a.length, b.length);
    System.arraycopy(c, 0, bytes, a.length + b.length, c.length);
    return bytes;
  }

  private static int indexOf(byte[] event, byte ch) {
    for (int idx = 0; idx < event.length; idx++) {
      if (event[idx] == ch) {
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
