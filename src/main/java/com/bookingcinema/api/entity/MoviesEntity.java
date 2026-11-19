package com.bookingcinema.api.entity;

import java.time.OffsetDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "movies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MoviesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(length = 50, unique = true, nullable = false)
    private String name;

    private String synopsis;

    @ManyToOne
    @JoinColumn(name = "age_ratings_id")
    private AgeRatingsEntity ageRating;

    @Column(name = "movie_rating", columnDefinition = "DOUBLE PRECISION DEFAULT 0")
    private Double movieRating;

    @Column(name = "poster_img", length = 500)
    private String posterImg;

    @Column(name = "banner_img", length = 500)
    private String bannerImg;

    @Column(name = "trailer_url", length = 500)
    private String trailerUrl;

    @Column(columnDefinition = "INTEGER DEFAULT 0")
    private Integer duration;

    @Column(length = 500)
    private String producer;

    @Column(name = "cast_member", length = 500)
    private String castMember;

    @Column(length = 500)
    private String writer;

    @OneToMany(mappedBy = "movie")
    private List<MovieCategoryPivotEntity> categories;

    @Column(name = "is_active", nullable = false, columnDefinition = "boolean default true")
    private Boolean isActive;

    @Column(name = "created_at", updatable = false)
    @CreationTimestamp
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private OffsetDateTime updatedAt;

}
