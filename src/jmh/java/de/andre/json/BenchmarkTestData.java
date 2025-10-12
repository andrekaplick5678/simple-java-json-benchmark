package de.andre.json;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkTestData {

  List<byte[]> jsonAsBytes;
  List<String> jsonAsString;
  int currentIndex = 0;

  @Setup
  public void prepare() {
    jsonAsBytes = new ArrayList<>();
    jsonAsString = new ArrayList<>();
    for (int i = 0; i < 1_000; i++) {
      String jsonAsText = new JsonTestDataCreator().jsonText();
      jsonAsString.add(jsonAsText);
      jsonAsBytes.add(jsonAsText.getBytes(StandardCharsets.UTF_8));
    }
  }

  public String nextJsonText() {
    if (currentIndex >= jsonAsString.size()) {
      currentIndex = 0;
    }
    return jsonAsString.get(currentIndex);
  }

  public byte[] nextJsonByteArray() {
    if (currentIndex >= jsonAsBytes.size()) {
      currentIndex = 0;
    }
    return jsonAsBytes.get(currentIndex);
  }
}
