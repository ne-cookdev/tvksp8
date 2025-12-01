package rksp.task8.bookings_service.messaging;


import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class BookingEventProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topic = "booking.created";

    public BookingEventProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishBookingCreated(String bookingId) {
        kafkaTemplate.send(topic, bookingId);
    }
}
