package de.andre.kafka;

public record TopicPartition(
    String topic,
    int partition
) {

}
