package com.bookingcinema.api.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "movie_schedules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieSchedulesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "time_schedule", nullable = false)
    private LocalTime timeSchedule;

    @Column(name = "date_schedule", nullable = false)
    private LocalDate dateSchedule;

    @ManyToOne
    @JoinColumn(name = "movies_id", nullable = false)
    private MoviesEntity movie;

    @ManyToOne
    @JoinColumn(name = "studio_id")
    private StudioEntity studio;

    @Column(nullable = false)
    @ColumnDefault("0")
    private Integer price;

    @Column(nullable = false)
    @ColumnDefault("draft")
    private String status;

    @Column(name = "created_at", updatable = false)
    @CreationTimestamp
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private OffsetDateTime updatedAt;
}
