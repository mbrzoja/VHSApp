package com.example.VHS.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "app_rental")
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "vhs_id")
    private VHS vhs;

    public Rental() {
    }

    public Rental(User user, VHS vhs, LocalDate rentalDate, LocalDate dueDate) {
        this.user = user;
        this.vhs = vhs;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public User getUser() {
        return user;
    }

    public VHS getVhs() {
        return vhs;
    }
}
