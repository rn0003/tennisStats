package org.example.tennisstats.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.tennisstats.model.Point;
import org.example.tennisstats.repository.PointRepository;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/point")
public class PointController {

    private final PointRepository pointRepository;
    public PointController(PointRepository pointRepository) {
        this.pointRepository = pointRepository;
    }

    @GetMapping("/{id}")
    public Point findById(@PathVariable String id) {
        return pointRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Point save(@RequestBody Point point) {
        log.info("Saving point {}", point);
        return pointRepository.save(point);
    }
}
