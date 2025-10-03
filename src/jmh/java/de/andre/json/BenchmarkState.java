package de.andre.json;

import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkState {

  int[] callFibValues;
  int currentIndex = 0;

  @Setup
  public void prepare() {
    callFibValues = new int[10];
    for (int i = 0; i < 10; i++) {
      callFibValues[i] = i + 5;
    }
  }

  public int nextCallValue() {
    if (currentIndex >= callFibValues.length) {
      currentIndex = 0;
    }
    return callFibValues[currentIndex];
  }
}
