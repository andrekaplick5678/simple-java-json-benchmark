package de.andre.json;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;

@State(Scope.Benchmark)
public class SampleBenchmark {

  @Benchmark
  public void fibClassic(Blackhole bh, BenchmarkState state) {
    bh.consume(Fib.fibClassic(state.nextCallValue()));
  }

  @Benchmark
  public void fibTailRec(Blackhole bh, BenchmarkState state) {
    bh.consume(Fib.tailRecFib(state.nextCallValue()));
  }
}