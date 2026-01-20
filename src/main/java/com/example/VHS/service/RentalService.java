package com.example.VHS.service;

import com.example.VHS.model.Rental;
import com.example.VHS.model.User;
import com.example.VHS.model.VHS;
import com.example.VHS.repository.RentalRepository;
import com.example.VHS.repository.UserRepository;
import com.example.VHS.repository.VhsRepository;
import org.springframework.stereotype.Service;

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
     * Rent a VHS to a user
     */
    public Rental rentVhs(Long userId, Long vhsId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        VHS vhs = vhsRepository.findById(vhsId)
                .orElseThrow(() -> new IllegalArgumentException("VHS not found"));

        // Rule: VHS cannot be rented if it's already rented
        if (rentalRepository.existsByVhsAndReturnDateIsNull(vhs)) {
            throw new IllegalStateException("VHS is already rented");
        }

        LocalDate rentalDate = LocalDate.now();
        LocalDate dueDate = rentalDate.plusDays(7); // 7-day rental

        Rental rental = new Rental(user, vhs, rentalDate, dueDate);

        return rentalRepository.save(rental);
    }

    /**
     * Return a VHS
     */
    public Rental returnVhs(Long rentalId) {

        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException("Rental not found"));

        if (rental.getReturnDate() != null) {
            throw new IllegalStateException("VHS already returned");
        }

        rental.setReturnDate(LocalDate.now());

        return rentalRepository.save(rental);
    }

    /**
     * List all rentals
     */
    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }
}
