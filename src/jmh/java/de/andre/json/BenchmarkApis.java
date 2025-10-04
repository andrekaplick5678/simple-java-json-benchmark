package de.andre.json;

import de.andre.json.frameworks.JacksonByteArrayFramework;
import de.andre.json.frameworks.JacksonStringFramework;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkApis {

  private JacksonStringFramework jacksonStringFramework;
  private JacksonByteArrayFramework jacksonByteArrayFramework;

  @Setup
  public void prepare() {
    jacksonStringFramework = new JacksonStringFramework();
    jacksonByteArrayFramework = new JacksonByteArrayFramework();
  }

  public JacksonStringFramework jacksonStringFramework() {
    return jacksonStringFramework;
  }

  public JacksonByteArrayFramework jacksonByteArrayFramework() {
    return jacksonByteArrayFramework;
  }
}
