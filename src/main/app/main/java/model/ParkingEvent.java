package main.app.java.crud.model;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ParkingEvent {
    private int eventID;
    private String licensePlate;
    private int lotID;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
}