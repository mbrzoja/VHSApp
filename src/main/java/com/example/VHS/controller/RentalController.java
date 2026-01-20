package com.example.VHS.controller;

import com.example.VHS.model.Rental;
import com.example.VHS.service.RentalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @GetMapping
    public List<Rental> getAllRentals() {
        return rentalService.getAllRentals();
    }

    @PostMapping("/rent")
    public Rental rentVhs(@RequestParam Long userId,
                          @RequestParam Long vhsId) {
        return rentalService.rentVhs(userId, vhsId);
    }

    @PostMapping("/{rentalId}/return")
    public Rental returnVhs(@PathVariable Long rentalId) {
        return rentalService.returnVhs(rentalId);
    }
}
