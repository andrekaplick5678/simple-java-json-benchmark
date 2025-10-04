package de.andre.json;

import de.andre.json.frameworks.ProcessorMessageStoreOrg;
import de.andre.json.frameworks.ProcessorWithByteArrays;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkApis {

  private ProcessorMessageStoreOrg processorMessageStoreOrg;
  private ProcessorWithByteArrays processorWithByteArrays;

  @Setup
  public void prepare() {
    processorMessageStoreOrg = new ProcessorMessageStoreOrg();
    processorWithByteArrays = new ProcessorWithByteArrays();
  }

  public ProcessorMessageStoreOrg processorMessageStoreOrg() {
    return processorMessageStoreOrg;
  }

  public ProcessorWithByteArrays processorWithByteArrays() {
    return processorWithByteArrays;
  }
}
