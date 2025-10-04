package de.andre.json.frameworks;

import de.andre.kafka.ConsumerRecord;
import java.util.Set;

public interface SingleMessageProcessor {

  CompiledMessage preProcessMessage(ConsumerRecord record);

  record CompiledMessage(
      ByteArrayChunks s3PlainPayloadChunkProviders,
      Set<String> keys
  ) {

    public byte[] s3PlainPayloadBytes() {
      return s3PlainPayloadChunkProviders.allBytesIneffective();
    }
  }
}
