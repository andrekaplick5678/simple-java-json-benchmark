package de.andre.json.frameworks;

public record ByteArrayChunk(
    byte[] b,
    int offset
) {

  public static ByteArrayChunk ofFull(byte[] b) {
    return new ByteArrayChunk(b, 0);
  }

  public static ByteArrayChunk ofChunkWithOffset(byte[] b, int offset) {
    return new ByteArrayChunk(b, offset);
  }

  public int length() {
    return b.length - offset;
  }

  public byte[] ineffectiveBytes() {
    if (offset == 0) {
      return b;
    }
    byte[] result = new byte[length()];
    System.arraycopy(b, offset, result, 0, length());
    return result;
  }
}
