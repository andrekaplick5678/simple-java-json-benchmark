package de.andre.json;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;

@State(Scope.Benchmark)
public class SampleBenchmark {

  @Benchmark
  public void jacksonString(Blackhole bh, BenchmarkApis apis, BenchmarkTestData testData) {
    bh.consume(apis.jacksonFramework().parseDtoFromString(testData.nextJsonText()));
  }

  @Benchmark
  public void jacksonByteArray(Blackhole bh, BenchmarkApis apis, BenchmarkTestData testData) {
    bh.consume(apis.jacksonFramework().parseDto(testData.nextJsonByteArray()));
  }

  @Benchmark
  public void fastJson2String(Blackhole bh, BenchmarkApis apis, BenchmarkTestData testData) {
    bh.consume(apis.fastJson2Framework().parseDtoFromString(testData.nextJsonText()));
  }

  @Benchmark
  public void fastJson2ByteArray(Blackhole bh, BenchmarkApis apis, BenchmarkTestData testData) {
    bh.consume(apis.fastJson2Framework().parseDto(testData.nextJsonByteArray()));
  }
}