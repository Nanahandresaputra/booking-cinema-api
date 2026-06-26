package com.bookingcinema.api.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.dto.request.RequestStudioDto;
import com.bookingcinema.api.entity.CinemasEntity;
import com.bookingcinema.api.entity.StudioEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.CinemaRepository;
import com.bookingcinema.api.repository.StudioRepository;

@Service
public class StudioService {

    private final StudioRepository studioRepository;

    private final CinemaRepository cinemaRepository;

    public StudioService(StudioRepository studioRepository, CinemaRepository cinemaRepository) {
        this.studioRepository = studioRepository;
        this.cinemaRepository = cinemaRepository;
    }

    @Transactional
    public String createStudio(RequestStudioDto request) {

        CinemasEntity cinemaData = cinemaRepository.findById(request.getCinemaId())
                .orElseThrow(() -> new ResourceNotFoundException());

        StudioEntity studio = new StudioEntity();

        studio.setType(request.getType());
        studio.setCinema(cinemaData);

        studioRepository.save(studio);

        return "Success";
    }

    @Transactional
    public String updateStudio(String id, RequestStudioDto request) {

        StudioEntity studio = studioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException());

        if (request.getType() != null) {
            studio.setType(request.getType());
        }

        if (studio.getCinema() != null) {
            studio.setCinema(studio.getCinema());
        }

        studioRepository.save(studio);

        return "Success";

    }

}
