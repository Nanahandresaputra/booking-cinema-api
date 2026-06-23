package com.bookingcinema.api.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.request.RequestAgeRatingDto;
import com.bookingcinema.api.dto.response.ResponseAgeRatingDto;
import com.bookingcinema.api.entity.AgeRatingsEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.AgeRatingRepository;
import com.bookingcinema.api.utils.UtilityTools;

@Service
public class AgeRatingService {

    private final AgeRatingRepository ageRatingRepository;
    private final UtilityTools utilityTools;

    public AgeRatingService(AgeRatingRepository ageRatingRepository, UtilityTools utilityTools) {
        this.ageRatingRepository = ageRatingRepository;
        this.utilityTools = utilityTools;
    }

    public List<ResponseAgeRatingDto> getAgeRatings(Pageable pageable) {
        Page<AgeRatingsEntity> ageRatingsData = ageRatingRepository.findAll(pageable);

        return ageRatingsData.stream().map((ageRating) -> ResponseAgeRatingDto.builder()
                .id(ageRating.getId())
                .name(ageRating.getName())
                .code(ageRating.getCode())
                .logoImg(ageRating.getLogoImg())
                .build())
        .collect(Collectors.<ResponseAgeRatingDto>toList());
    }

    @Transactional
    public String createAgeRating(RequestAgeRatingDto request) {

        String uploadedImg = utilityTools.uploadImageToR2(request.getLogo(), "age_ratings", request.getName(),
                ConstantValue.ALLOWED_TYPES_IMAGE);

        AgeRatingsEntity ageRating = new AgeRatingsEntity();

        ageRating.setName(request.getName());
        ageRating.setCode(request.getCode());
        ageRating.setLogoImg(uploadedImg);

        ageRatingRepository.save(ageRating);

        return "Success";
    }

    @Transactional
    public String updateAgeRating(String id, RequestAgeRatingDto request) {

        AgeRatingsEntity exitingAgeRating = ageRatingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException());

        if (request.getName() != null) {
            exitingAgeRating.setName(request.getName());
        }

        if (request.getCode() != null) {
            exitingAgeRating.setCode(request.getCode());
        }

        if (request.getLogo() != null) {

            String uploadedImg = utilityTools.uploadImageToR2(request.getLogo(), "movie", request.getName(),
                    ConstantValue.ALLOWED_TYPES_IMAGE);

            utilityTools.deleteImageFromR2(exitingAgeRating.getLogoImg());

            exitingAgeRating.setLogoImg(uploadedImg);
        }

        ageRatingRepository.save(exitingAgeRating);

        return "Success";
    }

}
