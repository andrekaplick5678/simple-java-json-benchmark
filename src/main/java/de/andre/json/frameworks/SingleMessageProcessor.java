package de.andre.json.frameworks;

import de.andre.kafka.ConsumerRecord;
import java.util.Set;

public interface SingleMessageProcessor {

  CompiledMessage preProcessMessage(ConsumerRecord record);

  record CompiledMessage(
      byte[] s3PlainPayload,
      Set<String> keys
  ) {

  }
}
