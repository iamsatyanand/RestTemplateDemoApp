package com.satyanand.TicketBookingWebApp1.service;

import com.satyanand.TicketBookingWebApp1.model.Passenger;
import com.satyanand.TicketBookingWebApp1.model.Ticket;
import org.springframework.stereotype.Service;

@Service
public class TicketService implements ITicketService{
    @Override
    public int registerPassenger(Passenger passenger) {
        // RestTemplate
        return 0;
    }

    @Override
    public Ticket generateTicket(int ticketNumber) {
        return null;
    }
}
