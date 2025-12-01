package rksp.task8.rooms_service.messaging;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BookingCreatedListener {
    @KafkaListener(topics = "booking.created", groupId = "rooms-group")
    public void onBookingCreated(String bookingId) {
        System.out.println(
                "Received BookingCreatedEvent: bookingId=" + bookingId
        );
    }
}
