package com.satyanand.TicketBookingWebApp1.service;

import com.satyanand.TicketBookingWebApp1.model.Passenger;
import com.satyanand.TicketBookingWebApp1.model.Ticket;

public interface ITicketService {

    int registerPassenger(Passenger passenger);
    Ticket generateTicket(int ticketNumber);
}
