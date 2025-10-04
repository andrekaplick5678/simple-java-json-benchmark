package de.andre.json.frameworks;

import java.util.List;

public record ByteArrayChunks(
    List<ByteArrayChunk> chunks
) {

  public static ByteArrayChunks of(ByteArrayChunk a) {
    return new ByteArrayChunks(List.of(a));
  }

  public static ByteArrayChunks of(ByteArrayChunk a, ByteArrayChunk b, ByteArrayChunk c) {
    return new ByteArrayChunks(List.of(a, b, c));
  }

  public static ByteArrayChunks of(ByteArrayChunk a, ByteArrayChunk b, ByteArrayChunk c,
      ByteArrayChunk d) {
    return new ByteArrayChunks(List.of(a, b, c, d));
  }

  public int length() {
    int sum = 0;
    for (ByteArrayChunk chunk : chunks) {
      sum += chunk.length();
    }
    return sum;
  }

  public byte[] allBytesIneffective() {
    byte[] allBytes = new byte[length()];
    int destIndex = 0;
    for (ByteArrayChunk chunk : chunks) {
      byte[] data = chunk.ineffectiveBytes();
      System.arraycopy(data, 0, allBytes, destIndex, data.length);
      destIndex += data.length;
    }
    return allBytes;
  }
}
