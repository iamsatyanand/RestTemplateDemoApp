package com.satyanand.TicketBookingWebApp1.controller;

import com.satyanand.TicketBookingWebApp1.model.Passenger;
import com.satyanand.TicketBookingWebApp1.service.ITicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TicketController {

    @Autowired
    private ITicketService service;

    @PostMapping("/book-ticket")
    public String bookTicket(Passenger passenger, Model model){

        int ticketNumber = service.registerPassenger(passenger);
        model.addAttribute("ticketNumber", ticketNumber);
        return "index";
    }
}
