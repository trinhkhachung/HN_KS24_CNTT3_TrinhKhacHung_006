package com.example.miniproject.service;

import com.example.miniproject.entity.Hotwheel;

import java.util.List;
import java.util.Map;

public interface HotwheelService {

    List<Hotwheel> getAllHotwheels();

    Hotwheel getHotwheelById(Long id);

    Hotwheel createHotwheel(Hotwheel hotwheel);

    Hotwheel updateHotwheel(Long id, Hotwheel hotwheel);

    Hotwheel patchHotwheel(Long id, Map<String, Object> updates);

    void deleteHotwheel(Long id);
}

