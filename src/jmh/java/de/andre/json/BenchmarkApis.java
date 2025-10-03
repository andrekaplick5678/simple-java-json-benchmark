package de.andre.json;

import de.andre.json.frameworks.JacksonFramework;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkApis {

  private JacksonFramework jacksonFramework;

  @Setup
  public void prepare() {
    jacksonFramework = new JacksonFramework();
  }

  public JacksonFramework jacksonFramework() {
    return jacksonFramework;
  }
}
