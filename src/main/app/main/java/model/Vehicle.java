package main.app.java.crud.model;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Vehicle {
    private String licensePlate;
    private String make;
    private String model;
    private int year;
    private String color;
    private int studentId;
    private int employeeID;
    private String vpID;

}