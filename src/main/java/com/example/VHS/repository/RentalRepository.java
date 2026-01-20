package com.example.VHS.repository;

import com.example.VHS.model.Rental;
import com.example.VHS.model.VHS;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    Optional<Rental> findByVhsAndReturnDateIsNull(VHS vhs);

    boolean existsByVhsAndReturnDateIsNull(VHS vhs);
}

