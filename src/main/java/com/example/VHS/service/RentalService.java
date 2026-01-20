package com.example.VHS.service;

import com.example.VHS.model.Rental;
import com.example.VHS.model.User;
import com.example.VHS.model.VHS;
import com.example.VHS.repository.RentalRepository;
import com.example.VHS.repository.UserRepository;
import com.example.VHS.repository.VhsRepository;
import org.springframework.stereotype.Service;
import com.example.VHS.exception.BadRequestException;
import com.example.VHS.exception.ResourceNotFoundException;

import java.time.LocalDate;
import java.util.List;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final UserRepository userRepository;
    private final VhsRepository vhsRepository;

    public RentalService(RentalRepository rentalRepository,
                         UserRepository userRepository,
                         VhsRepository vhsRepository) {
        this.rentalRepository = rentalRepository;
        this.userRepository = userRepository;
        this.vhsRepository = vhsRepository;
    }

    /**
     * Rentaj VHS korisniku
     */
    public Rental rentVhs(Long userId, Long vhsId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        VHS vhs = vhsRepository.findById(vhsId)
                .orElseThrow(() -> new BadRequestException("VHS not found"));

        // VHS se ne moze rentat ako je vec rentan
        if (rentalRepository.existsByVhsAndReturnDateIsNull(vhs)) {
    throw new BadRequestException("VHS is already rented");
}

        LocalDate rentalDate = LocalDate.now();
        LocalDate dueDate = rentalDate.plusDays(7); // 7-day rental

        Rental rental = new Rental(user, vhs, rentalDate, dueDate);

        return rentalRepository.save(rental);
    }

    /**
     * Return za VHS
     */
    public Rental returnVhs(Long rentalId) {

        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException("Rental not found"));

        if (rental.getReturnDate() != null) {
    throw new BadRequestException("VHS already returned");
}

        rental.setReturnDate(LocalDate.now());

        return rentalRepository.save(rental);
    }

    /**
     * List rentanih
     */
    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }
}
