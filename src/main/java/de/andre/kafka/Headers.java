package de.andre.kafka;

import de.andre.kafka.Headers.Header;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;

public record Headers(
    List<Header> headers
) implements Iterable<Header> {

  @Override
  public Iterator<Header> iterator() {
    return headers.iterator();
  }

  public record Header(
      String key,
      byte[] value
  ) {

    public static Header of(String key, byte[] value) {
      return new Header(key, value);
    }

    public static Header of(String key, String value) {
      return new Header(key, value.getBytes(StandardCharsets.UTF_8));
    }
  }
}
