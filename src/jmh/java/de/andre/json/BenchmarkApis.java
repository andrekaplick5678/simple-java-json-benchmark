package de.andre.json;

import de.andre.json.frameworks.ProcessorMessageStoreOrg;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkApis {

  private ProcessorMessageStoreOrg processorMessageStoreOrg;

  @Setup
  public void prepare() {
    processorMessageStoreOrg = new ProcessorMessageStoreOrg();
  }

  public ProcessorMessageStoreOrg processorMessageStoreOrg() {
    return processorMessageStoreOrg;
  }
}
