package de.andre.json;

import de.andre.json.frameworks.ProcessorMessageStoreOrg;
import de.andre.json.frameworks.ProcessorWithFastJson2ByteArrays;
import de.andre.json.frameworks.ProcessorWithJacksonByteArrays;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkApis {

  private ProcessorMessageStoreOrg processorMessageStoreOrg;
  private ProcessorWithJacksonByteArrays processorWithJacksonByteArrays;
  private ProcessorWithFastJson2ByteArrays processorWithFastJson2ByteArrays;

  @Setup
  public void prepare() {
    processorMessageStoreOrg = new ProcessorMessageStoreOrg();
    processorWithJacksonByteArrays = new ProcessorWithJacksonByteArrays();
    processorWithFastJson2ByteArrays = new ProcessorWithFastJson2ByteArrays();
  }

  public ProcessorMessageStoreOrg processorMessageStoreOrg() {
    return processorMessageStoreOrg;
  }

  public ProcessorWithJacksonByteArrays processorWithJacksonByteArrays() {
    return processorWithJacksonByteArrays;
  }

  public ProcessorWithFastJson2ByteArrays processorWithFastJson2ByteArrays() {
    return processorWithFastJson2ByteArrays;
  }
}
