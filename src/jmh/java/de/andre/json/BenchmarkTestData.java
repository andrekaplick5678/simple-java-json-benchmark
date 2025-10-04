package de.andre.json;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkTestData {

  List<byte[]> jsonTexts;
  int currentIndex = 0;

  @Setup
  public void prepare() {
    jsonTexts = new ArrayList<>();
    for (int i = 0; i < 1_000; i++) {
      jsonTexts.add(new JsonTestDataCreator().jsonText().getBytes(StandardCharsets.UTF_8));
    }
  }

  public byte[] nextCallValue() {
    if (currentIndex >= jsonTexts.size()) {
      currentIndex = 0;
    }
    return jsonTexts.get(currentIndex);
  }
}
