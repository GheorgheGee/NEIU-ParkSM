package main.app.java.crud.model;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class VehiclePermit{
    private int vpID;
    private int permitID;
    private String licensePlate;
}