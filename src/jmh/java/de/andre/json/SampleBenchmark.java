package de.andre.json;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;

@State(Scope.Benchmark)
public class SampleBenchmark {

  @Benchmark
  public void processorMessageStoreOrg(Blackhole bh, BenchmarkApis apis,
      BenchmarkTestData testData) {
    var obj = apis.processorMessageStoreOrg()
        .preProcessMessage(testData.nextCallValue());
    bh.consume(obj.s3PlainPayloadChunkProviders());
    bh.consume(obj.keys());
  }

  @Benchmark
  public void processorWithJacksonByteArrays(Blackhole bh, BenchmarkApis apis,
      BenchmarkTestData testData) {
    var obj = apis.processorWithJacksonByteArrays()
        .preProcessMessage(testData.nextCallValue());
    bh.consume(obj.s3PlainPayloadChunkProviders());
    bh.consume(obj.keys());
  }

  @Benchmark
  public void processorWithFastJson2ByteArrays(Blackhole bh, BenchmarkApis apis,
      BenchmarkTestData testData) {
    var obj = apis.processorWithFastJson2ByteArrays()
        .preProcessMessage(testData.nextCallValue());
    bh.consume(obj.s3PlainPayloadChunkProviders());
    bh.consume(obj.keys());
  }
}