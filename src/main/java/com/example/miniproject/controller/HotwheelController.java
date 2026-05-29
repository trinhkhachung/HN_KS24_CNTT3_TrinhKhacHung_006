package com.example.miniproject.controller;

import com.example.miniproject.entity.Hotwheel;
import com.example.miniproject.service.HotwheelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/hotwheels")
@RequiredArgsConstructor
public class HotwheelController {

    private final HotwheelService hotwheelService;

    @GetMapping
    public ResponseEntity<List<Hotwheel>> getAllHotwheels() {

        return ResponseEntity.ok(hotwheelService.getAllHotwheels());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hotwheel> getHotwheelById(@PathVariable Long id) {

        return ResponseEntity.ok(hotwheelService.getHotwheelById(id));
    }

    @PostMapping
    public ResponseEntity<Hotwheel> createHotwheel(@RequestBody Hotwheel hotwheel) {

        return new ResponseEntity<>(
                hotwheelService.createHotwheel(hotwheel),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Hotwheel> updateHotwheel(
            @PathVariable Long id,
            @RequestBody Hotwheel hotwheel
    ) {

        return ResponseEntity.ok(hotwheelService.updateHotwheel(id, hotwheel));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Hotwheel> patchHotwheel(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {

        return ResponseEntity.ok(hotwheelService.patchHotwheel(id, updates));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotwheel(@PathVariable Long id) {

        hotwheelService.deleteHotwheel(id);

        return ResponseEntity.noContent().build();
    }
}

