package com.bookingcinema.api.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.dto.request.ReequestSeatLayoutBulkDto;
import com.bookingcinema.api.dto.request.RequestSeatLayoutDto;
import com.bookingcinema.api.dto.response.ResponseSeatLayoutDto;
import com.bookingcinema.api.entity.SeatLayoutEntity;
import com.bookingcinema.api.entity.StudioEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.SeatLayoutRepository;
import com.bookingcinema.api.repository.StudioRepository;

@Service
public class SeatLayoutService {
    private final StudioRepository studioRepository;
    private final SeatLayoutRepository seatLayoutRepository;

    public SeatLayoutService(StudioRepository studioRepository, SeatLayoutRepository seatLayoutRepository) {
        this.studioRepository = studioRepository;
        this.seatLayoutRepository = seatLayoutRepository;
    }

    public List<ResponseSeatLayoutDto> getSeatLayoutByStudio(String id) {
        StudioEntity studioData = studioRepository.findById(id).orElseThrow(ResourceNotFoundException::new);
        List<SeatLayoutEntity> seatLayoutData = seatLayoutRepository.findByStudio(studioData).orElseThrow(ResourceNotFoundException::new);

        return seatLayoutData.stream().map(seat -> ResponseSeatLayoutDto.builder()
                .id(seat.getId())
                .numberSeat(seat.getNumberSeat())
                .rowIndex(seat.getRowIndex())
                .display(seat.getDisplay())
                .build()).toList();
    }

    @Transactional
    public String createSeatLayout(ReequestSeatLayoutBulkDto request) {

        StudioEntity studioData = studioRepository.findById(request.getStudioId())
                .orElseThrow(ResourceNotFoundException::new);

        List<SeatLayoutEntity> seatLayoutEntityCreate = request.getSeats().stream().map(seat -> {

            SeatLayoutEntity seatLayoutEntity = new SeatLayoutEntity();

            seatLayoutEntity.setNumberSeat(seat.getNumberSeat());
            seatLayoutEntity.setRowIndex(seat.getRowIndex());
            seatLayoutEntity.setDisplay(seat.getDisplay());
            seatLayoutEntity.setStudio(studioData);

            return seatLayoutEntity;

        }).toList();

        seatLayoutRepository.saveAll(seatLayoutEntityCreate);

        return "Success";
    }

    @Transactional
    public String updateSeatLayout(String id, RequestSeatLayoutDto request) {
        SeatLayoutEntity seatLayoutEntity = seatLayoutRepository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);

        if (request.getNumberSeat() != null) {
            seatLayoutEntity.setNumberSeat(request.getNumberSeat());
        }

        if (request.getRowIndex() != null) {
            seatLayoutEntity.setRowIndex(request.getRowIndex());
        }

        if (request.getDisplay() != null) {
            seatLayoutEntity.setDisplay(request.getDisplay());
        }

        seatLayoutRepository.save(seatLayoutEntity);

        return "Success";
    }
}
