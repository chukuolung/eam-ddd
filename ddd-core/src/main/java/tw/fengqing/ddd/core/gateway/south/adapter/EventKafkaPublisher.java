package tw.fengqing.ddd.core.gateway.south.adapter;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import tw.fengqing.ddd.core.gateway.south.port.Destination;
import tw.fengqing.ddd.core.gateway.south.port.EventPublisher;
import tw.fengqing.ddd.core.event.Event;

import java.util.Properties;

public class EventKafkaPublisher<T> implements EventPublisher {
    private Destination destination;
    private Producer<String, String> producer;
    private ObjectMapper objectMapper = new ObjectMapper();

    public EventKafkaPublisher(Destination destination) {
        this.destination = destination;
    }

    @Override
    public void publish(Event event) {
        try {
            producer = createProducer();
            String jsonString = objectMapper.writeValueAsString(event);
            ProducerRecord<String, String> producerRecord = new ProducerRecord<>(destination.topic(), jsonString);
            producer.send(producerRecord);
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize event to JSON", e);
        }
    }

    protected Producer<String, String> createProducer() {
        Properties props = buildProperties(destination);
        return new KafkaProducer<>(props);
    }

    private Properties buildProperties(Destination destination) {
        Properties props = new Properties();
        props.put("bootstrap.servers", destination.server());
        props.put("acks", "all");
        props.put("retries", 0);
        props.put("batch.size", 16384);
        props.put("linger.ms", 1);
        props.put("buffer.memory", 33554432);
        return props;
    }
}