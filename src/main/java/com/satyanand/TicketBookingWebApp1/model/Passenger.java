package com.satyanand.TicketBookingWebApp1.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Passenger {

    private int pid;

    private String name;

    private String departure;

    private String arrival;

    private String dateOfJourney;
}
