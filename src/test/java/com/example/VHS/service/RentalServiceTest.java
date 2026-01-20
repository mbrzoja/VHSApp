package com.example.VHS.service;

import com.example.VHS.exception.BadRequestException;
import com.example.VHS.exception.ResourceNotFoundException;
import com.example.VHS.model.Rental;
import com.example.VHS.model.User;
import com.example.VHS.model.VHS;
import com.example.VHS.repository.UserRepository;
import com.example.VHS.repository.VhsRepository;
import com.example.VHS.repository.RentalRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class RentalServiceTest {

    @Autowired
    private RentalService rentalService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VhsRepository vhsRepository;

    @Autowired
    private RentalRepository rentalRepository;

    @Test
    void canRentVhsSuccessfully() {
        // Arrange
        User user = userRepository.save(new User("Test User", "test@test.com"));
        VHS vhs = vhsRepository.save(new VHS("Test VHS", "Drama", 2000));

        // Act
        Rental rental = rentalService.rentVhs(user.getId(), vhs.getId());

        // Assert
        assertNotNull(rental);
        assertNotNull(rental.getId());
        assertEquals(user.getId(), rental.getUser().getId());
        assertEquals(vhs.getId(), rental.getVhs().getId());
        assertNotNull(rental.getRentalDate());
        assertNotNull(rental.getDueDate());
        assertNull(rental.getReturnDate());
    }

    @Test
    void cannotRentSameVhsTwice() {

        // Arrange
        User user1 = userRepository.save(new User("Test User 1", "u1@test.com"));
        User user2 = userRepository.save(new User("Test User 2", "u2@test.com"));
        VHS vhs = vhsRepository.save(new VHS("Test VHS", "Drama", 2000));

        // Act
        rentalService.rentVhs(user1.getId(), vhs.getId());

        // Assert
        BadRequestException exception = assertThrows(
                BadRequestException.class,
                () -> rentalService.rentVhs(user2.getId(), vhs.getId())
        );

        assertEquals("VHS is already rented", exception.getMessage());
    }

    @Test
    void cannotRentNonExistentVhs() {
        // Arrange
        User user = userRepository.save(new User("Test User", "test@test.com"));

        // Act & Assert
        BadRequestException exception = assertThrows(
                BadRequestException.class,
                () -> rentalService.rentVhs(user.getId(), 999L)
        );

        assertEquals("VHS not found", exception.getMessage());
    }

    @Test
    void cannotRentForNonExistentUser() {
        // Arrange
        VHS vhs = vhsRepository.save(new VHS("Test VHS", "Drama", 2000));

        // Act & Assert
        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> rentalService.rentVhs(999L, vhs.getId())
        );

        assertEquals("User not found", exception.getMessage());
    }

    @Test
    void canReturnVhsSuccessfully() {
        // Arrange
        User user = userRepository.save(new User("Test User", "test@test.com"));
        VHS vhs = vhsRepository.save(new VHS("Test VHS", "Drama", 2000));
        Rental rental = rentalService.rentVhs(user.getId(), vhs.getId());

        // Act
        Rental returnedRental = rentalService.returnVhs(rental.getId());

        // Assert
        assertNotNull(returnedRental.getReturnDate());
        assertEquals(rental.getId(), returnedRental.getId());
    }

    @Test
    void cannotReturnAlreadyReturnedVhs() {
        // Arrange
        User user = userRepository.save(new User("Test User", "test@test.com"));
        VHS vhs = vhsRepository.save(new VHS("Test VHS", "Drama", 2000));
        Rental rental = rentalService.rentVhs(user.getId(), vhs.getId());
        rentalService.returnVhs(rental.getId());

        // Act & Assert
        BadRequestException exception = assertThrows(
                BadRequestException.class,
                () -> rentalService.returnVhs(rental.getId())
        );

        assertEquals("VHS already returned", exception.getMessage());
    }

    @Test
    void canReRentVhsAfterReturn() {
        // Arrange
        User user1 = userRepository.save(new User("Test User 1", "u1@test.com"));
        User user2 = userRepository.save(new User("Test User 2", "u2@test.com"));
        VHS vhs = vhsRepository.save(new VHS("Test VHS", "Drama", 2000));

        // Act
        Rental rental1 = rentalService.rentVhs(user1.getId(), vhs.getId());
        rentalService.returnVhs(rental1.getId());
        Rental rental2 = rentalService.rentVhs(user2.getId(), vhs.getId());

        // Assert
        assertNotNull(rental2);
        assertEquals(user2.getId(), rental2.getUser().getId());
        assertNotNull(rental2.getRentalDate());
    }
}
