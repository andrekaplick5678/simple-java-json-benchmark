package de.andre.json;

import de.andre.json.frameworks.fastjson2.FastJson2Framework;
import de.andre.json.frameworks.jackson.JacksonFramework;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkApis {

  private JacksonFramework jacksonFramework;
  private FastJson2Framework fastJson2Framework;

  @Setup
  public void prepare() {
    jacksonFramework = new JacksonFramework();
    fastJson2Framework = new FastJson2Framework();
  }

  public JacksonFramework jacksonFramework() {
    return jacksonFramework;
  }

  public FastJson2Framework fastJson2Framework() {
    return fastJson2Framework;
  }
}
