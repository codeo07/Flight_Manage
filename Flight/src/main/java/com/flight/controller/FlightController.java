package com.flight.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.flight.dto.FlightDTO;
import com.flight.model.Flight;
import com.flight.service.FlightService;

import java.sql.SQLException;
import java.util.List;
 
@Controller
public class FlightController {
 
    private final FlightService service;
 
    public FlightController(FlightService service) {
        this.service = service;
    }
 
    // --- UI Pages ---
 
    // /addFlight: show the "Add Flight" form
    @GetMapping("/addFlight")
    public String addFlightForm(Model model) {
        model.addAttribute("flight", new FlightDTO());
        return "addFlight";
    }
 
    // /saveFlight: handle form submission to create a flight
//    @PostMapping("/saveFlight")
//    public String saveFlight(@Validated @ModelAttribute("flight") FlightDTO flightDTO,
//                             BindingResult bindingResult,
//                             Model model) {
//        if (bindingResult.hasErrors()) {
//            return "addFlight";
//        }
//        service.addFlight(flightDTO);
//        return "redirect:/viewFlights";
//    }
// 
    // /viewFlights: show all flights
    @GetMapping("/viewFlights")
    public String viewFlights(Model model) {
        List<Flight> flights = service.viewFlights();
        model.addAttribute("flights", flights);
        return "viewFlights";
    }
 
    // Show update form for a specific flight
//    @GetMapping("/updateFlight/{id}")
//    public String updateFlightForm(@PathVariable Long id, Model model) {
//        Flight f = service.getById(id);
//        FlightDTO dto = new FlightDTO();
//        dto.setFlightId(f.getFlightId());
//        dto.setFlightNumber(f.getFlightNumber());
//        dto.setAirlineName(f.getAirlineName());
//        dto.setSource(f.getSource());
//        dto.setDestination(f.getDestination());
//        dto.setPrice(f.getPrice());
// 
//        model.addAttribute("flight", dto);
//        return "updateFlight";
//    }
// 
//    // Handle update submission
//    @PostMapping("/updateFlight")
//    public String updateFlight(@Validated @ModelAttribute("flight") FlightDTO flightDTO,
//                               BindingResult bindingResult) {
//        if (bindingResult.hasErrors()) {
//            return "updateFlight";
//        }
//        if (flightDTO.getFlightId() == null) {
//            throw new IllegalArgumentException("Flight ID is required for update");
//        }
//        service.updateFlight(flightDTO.getFlightId(), flightDTO);
//        return "redirect:/viewFlights";
//    }
// 
//    // /deleteFlight/{id}: delete and redirect back to list
//    @GetMapping("/deleteFlight/{id}")
//    public String deleteFlight(@PathVariable Long id) {
//        service.deleteFlight(id);
//        return "redirect:/viewFlights";
//    }
// 
//    // --- Optional: simple REST endpoints (JSON) ---
// 
    @PostMapping("/api/addFlight")
    public void apiAddFlight(Flight flight) {
         try {
			service.addFlight(flight);
		} catch (SQLException e) {
			e.printStackTrace();
		}
   }
 
    @ResponseBody
    @GetMapping("/api/viewFlights")
    public List<Flight> apiViewFlights() {
        return service.viewFlights();
    }
 
//    @ResponseBody
//    @PutMapping("/api/updateFlight/{id}")
//    public Flight apiUpdateFlight(@PathVariable Long id, @RequestBody @Validated FlightDTO flightDTO) {
//        return service.updateFlight(id, flightDTO);
//    }
// 
//    @ResponseBody
//    @DeleteMapping("/api/deleteFlight/{id}")
//    public void apiDeleteFlight(@PathVariable Long id) {
//        service.deleteFlight(id);
//    }
}
 
