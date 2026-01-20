package com.example.VHS.controller;

import com.example.VHS.model.VHS;
import com.example.VHS.repository.VhsRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vhs")
public class VhsController {

    private final VhsRepository vhsRepository;

    public VhsController(VhsRepository vhsRepository) {
        this.vhsRepository = vhsRepository;
    }

    @GetMapping
    public List<VHS> getAllVhs() {
        return vhsRepository.findAll();
    }
}
