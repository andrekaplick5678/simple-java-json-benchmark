package de.andre.kafka;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

public record ConsumerRecords(
    Map<TopicPartition, List<ConsumerRecord>> records
) {

  public List<ConsumerRecord> records(TopicPartition partition) {
    List<ConsumerRecord> recs = this.records.get(partition);
    if (recs == null)
      return Collections.emptyList();
    else
      return Collections.unmodifiableList(recs);
  }

  public Set<TopicPartition> partitions() {
    return Collections.unmodifiableSet(records.keySet());
  }
}
