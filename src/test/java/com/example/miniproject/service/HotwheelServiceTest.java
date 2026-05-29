package com.example.miniproject.service;

import com.example.miniproject.entity.Condition;
import com.example.miniproject.entity.Hotwheel;
import com.example.miniproject.exception.HotwheelNotFoundException;
import com.example.miniproject.repository.HotwheelRepository;
import com.example.miniproject.service.impl.HotwheelServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class HotwheelServiceTest {

    @Mock
    private HotwheelRepository hotwheelRepository;

    @InjectMocks
    private HotwheelServiceImpl hotwheelService;

    private Hotwheel hotwheel;

    @BeforeEach
    void setUp() {

        MockitoAnnotations.openMocks(this);

        hotwheel = new Hotwheel(
                1L,
                "Ferrari F40",
                "Collectors Edition",
                1987,
                Condition.CARDED_MINT,
                false
        );
    }

    @Test
    void getAllHotwheels_returnList() {

        when(hotwheelRepository.findAll())
                .thenReturn(List.of(hotwheel, hotwheel));

        List<Hotwheel> hotwheels = hotwheelService.getAllHotwheels();

        assertEquals(2, hotwheels.size());
    }

    @Test
    void getHotwheelById_found() {

        when(hotwheelRepository.findById(1L))
                .thenReturn(Optional.of(hotwheel));

        Hotwheel result = hotwheelService.getHotwheelById(1L);

        assertEquals(hotwheel, result);
    }

    @Test
    void getHotwheelById_notFound() {

        when(hotwheelRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                HotwheelNotFoundException.class,
                () -> hotwheelService.getHotwheelById(1L)
        );
    }

    @Test
    void createHotwheel_success() {

        when(hotwheelRepository.save(hotwheel))
                .thenReturn(hotwheel);

        Hotwheel result = hotwheelService.createHotwheel(hotwheel);

        assertEquals(hotwheel, result);

        verify(hotwheelRepository, times(1)).save(hotwheel);
    }

    @Test
    void deleteHotwheel_notFound() {

        when(hotwheelRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                HotwheelNotFoundException.class,
                () -> hotwheelService.deleteHotwheel(1L)
        );

        verify(hotwheelRepository, never()).delete(any());
    }
}

