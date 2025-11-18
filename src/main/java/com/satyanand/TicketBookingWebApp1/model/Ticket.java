package com.satyanand.TicketBookingWebApp1.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Ticket {

    private int ticketNumber;

    private String status;

    private Double ticketPrice;

    private String name;

    private String departure;

    private String arrival;

    private String dateOfJourney;
}
