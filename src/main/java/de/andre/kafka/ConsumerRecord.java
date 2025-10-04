package de.andre.kafka;

public record ConsumerRecord(
    String topic,
    int partition,
    Headers headers,
    byte[] payload
) {

}
