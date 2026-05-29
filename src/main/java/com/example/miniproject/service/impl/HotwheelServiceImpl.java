package com.example.miniproject.service.impl;

import com.example.miniproject.entity.Hotwheel;
import com.example.miniproject.exception.HotwheelNotFoundException;
import com.example.miniproject.repository.HotwheelRepository;
import com.example.miniproject.service.HotwheelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotwheelServiceImpl implements HotwheelService {

    private final HotwheelRepository hotwheelRepository;

    @Override
    public List<Hotwheel> getAllHotwheels() {

        log.debug("Getting all hotwheels");

        List<Hotwheel> hotwheels = hotwheelRepository.findAll();

        log.info("Get all hotwheels success");

        return hotwheels;
    }

    @Override
    public Hotwheel getHotwheelById(Long id) {

        log.debug("Get hotwheel by id: {}", id);

        return hotwheelRepository.findById(id)
                .orElseThrow(() ->
                        new HotwheelNotFoundException("Hotwheel not found with id: " + id));
    }

    @Override
    public Hotwheel createHotwheel(Hotwheel hotwheel) {

        log.debug("Create hotwheel: {}", hotwheel);

        Hotwheel savedHotwheel = hotwheelRepository.save(hotwheel);

        log.info("Create hotwheel success");

        return savedHotwheel;
    }

    @Override
    public Hotwheel updateHotwheel(Long id, Hotwheel hotwheel) {

        Hotwheel existingHotwheel = getHotwheelById(id);

        existingHotwheel.setModel(hotwheel.getModel());
        existingHotwheel.setCollection(hotwheel.getCollection());
        existingHotwheel.setYear(hotwheel.getYear());
        existingHotwheel.setCondition(hotwheel.getCondition());
        existingHotwheel.setIsDeleted(hotwheel.getIsDeleted());

        return hotwheelRepository.save(existingHotwheel);
    }

    @Override
    public Hotwheel patchHotwheel(Long id, Map<String, Object> updates) {

        Hotwheel existingHotwheel = getHotwheelById(id);

        if (updates.containsKey("model")) {
            existingHotwheel.setModel((String) updates.get("model"));
        }

        if (updates.containsKey("collection")) {
            existingHotwheel.setCollection((String) updates.get("collection"));
        }

        if (updates.containsKey("year")) {
            existingHotwheel.setYear((Integer) updates.get("year"));
        }

        if (updates.containsKey("condition")) {
            existingHotwheel.setCondition(com.example.miniproject.entity.Condition.valueOf((String) updates.get("condition")));
        }

        if (updates.containsKey("isDeleted")) {
            existingHotwheel.setIsDeleted((Boolean) updates.get("isDeleted"));
        }

        return hotwheelRepository.save(existingHotwheel);
    }

    @Override
    public void deleteHotwheel(Long id) {

        Hotwheel existingHotwheel = getHotwheelById(id);

        hotwheelRepository.delete(existingHotwheel);

        log.info("Delete success");
    }
}

