package de.andre.json;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;

@State(Scope.Benchmark)
public class SampleBenchmark {

  @Benchmark
  public void jacksonString(Blackhole bh, BenchmarkApis apis, BenchmarkTestData testData) {
    bh.consume(apis.jacksonStringFramework().extractKeysFromJson(testData.nextCallValue()));
  }

  @Benchmark
  public void jacksonByteArray(Blackhole bh, BenchmarkApis apis, BenchmarkTestData testData) {
    bh.consume(apis.jacksonByteArrayFramework().extractKeysFromJson(testData.nextCallValue()));
  }
}