package de.andre.json;

import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkTestData {

  String[] jsonTexts;
  int currentIndex = 0;

  @Setup
  public void prepare() {
    jsonTexts = new String[1000];
    for (int i = 0; i < jsonTexts.length; i++) {
      jsonTexts[i] = new JsonTestDataCreator().jsonText();
    }
  }

  public String nextCallValue() {
    if (currentIndex >= jsonTexts.length) {
      currentIndex = 0;
    }
    return jsonTexts[currentIndex];
  }
}
