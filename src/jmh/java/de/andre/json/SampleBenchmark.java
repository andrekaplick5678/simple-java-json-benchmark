package de.andre.json;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;

@State(Scope.Benchmark)
public class SampleBenchmark {

  @Benchmark
  public void jackson(Blackhole bh, BenchmarkApis apis, BenchmarkTestData testData) {
    bh.consume(apis.jacksonFramework().extractRelevantKeys(testData.nextCallValue()));
  }
}