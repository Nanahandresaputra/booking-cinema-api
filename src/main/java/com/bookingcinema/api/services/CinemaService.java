package com.bookingcinema.api.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.dto.request.RequestCinemaDto;
import com.bookingcinema.api.dto.response.ResponseCinemaDto;
import com.bookingcinema.api.dto.response.ResponseStudioDto;
import com.bookingcinema.api.entity.CinemasEntity;
import com.bookingcinema.api.repository.CinemaRepository;

@Service
public class CinemaService {

    private final CinemaRepository cinemaRepository;

    public CinemaService(CinemaRepository cinemaRepository) {
        this.cinemaRepository = cinemaRepository;
    }

    public List<ResponseCinemaDto> getCinemas(Pageable pageable) {
        Page<CinemasEntity> cinemasData = cinemaRepository.findAll(pageable);

        return cinemasData.stream().map((cinema) -> ResponseCinemaDto.builder()
                .id(cinema.getId())
                .name(cinema.getName())
                .address(cinema.getAddress())
                .studios(cinema.getStudios().stream().map((studio) -> ResponseStudioDto.builder()
                        .id(studio.getId())
                        .type(studio.getType())
                        .build()).collect(Collectors.toList()))
                .latitude(cinema.getLatitude())
                .longitude(cinema.getLongitude())
                .build()).collect(Collectors.toList());
    }

    @Transactional
    public String createCinema(RequestCinemaDto request) {

        CinemasEntity cinema = new CinemasEntity();

        cinema.setName(request.getName());
        cinema.setAddress(request.getAddress());
        cinema.setLatitude(request.getLatitude());
        cinema.setLongitude(request.getLongitude());

        cinemaRepository.save(cinema);

        return "Success";
    }

}
