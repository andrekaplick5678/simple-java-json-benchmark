package de.andre.json;

import de.andre.kafka.ConsumerRecord;
import java.util.ArrayList;
import java.util.List;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkTestData {

  List<ConsumerRecord> data;
  int currentIndex = 0;

  @Setup
  public void prepare() {
    data = new ArrayList<>();
    for (int i = 0; i < 3_000; i++) {
      data.add(new KafkaTestDataCreator().consumerRecord());
    }
  }

  public ConsumerRecord nextCallValue() {
    if (currentIndex >= data.size()) {
      currentIndex = 0;
    }
    return data.get(currentIndex);
  }
}
