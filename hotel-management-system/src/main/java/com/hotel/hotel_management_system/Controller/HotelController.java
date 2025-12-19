package com.hotel.hotel_management_system.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hotel.hotel_management_system.model.Booking;
import com.hotel.hotel_management_system.model.Room;
import com.hotel.hotel_management_system.repository.BookingRepository;
import com.hotel.hotel_management_system.repository.RoomRepository;

@Controller
public class HotelController {

    @Autowired
    private RoomRepository roomRepo;

    @Autowired
    private BookingRepository bookingRepo;

    // Root
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    // Login
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Rooms
    @GetMapping("/rooms")
    public String rooms(Model model) {
        model.addAttribute("rooms", roomRepo.findAll());
        return "rooms";
    }

    // Add Room Page
    @GetMapping("/addRoom")
    public String addRoom(Model model) {
        model.addAttribute("room", new Room());
        return "addRoom";
    }

    // Save Room (ADD + UPDATE)
    @PostMapping("/saveRoom")
    public String saveRoom(@ModelAttribute("room") Room room) {
        // always set available true when adding a new room
        room.setAvailable(true);
        roomRepo.save(room);
        return "redirect:/rooms";
    }


    // Edit Room
    @GetMapping("/editRoom/{id}")
    public String editRoom(@PathVariable int id, Model model) {
        model.addAttribute("room", roomRepo.findById(id).orElse(new Room()));
        return "editRoom";
    }

    // Delete Room
    @GetMapping("/deleteRoom/{id}")
    public String deleteRoom(@PathVariable int id) {
        roomRepo.deleteById(id);
        return "redirect:/rooms";
    }

    // Book Room Page
    @GetMapping("/bookRoom/{id}")
    public String bookRoom(@PathVariable int id, Model model) {
        Booking booking = new Booking();
        booking.setRoom(roomRepo.findById(id).orElse(null));
        model.addAttribute("booking", booking);
        return "bookRoom";
    }

    // Save Booking
    @PostMapping("/saveBooking")
    public String saveBooking(@ModelAttribute Booking booking) {
        bookingRepo.save(booking);
        return "redirect:/bookingHistory";
    }

    // Booking History
    @GetMapping("/bookingHistory")
    public String bookingHistory(Model model) {
        model.addAttribute("bookings", bookingRepo.findAll());
        return "bookingHistory";
    }
}
