package com.bookingcinema.api.repository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bookingcinema.api.entity.BookedSeatEntity;
import com.bookingcinema.api.entity.MovieSchedulesEntity;

import jakarta.persistence.LockModeType;

public interface BookedSeatRepository extends JpaRepository<BookedSeatEntity, String> {
        List<BookedSeatEntity> findAllByMovieSchedule(MovieSchedulesEntity movieSchedulesEntity);

        @Lock(LockModeType.PESSIMISTIC_WRITE)
        @Query("SELECT bs from BookedSeatEntity bs WHERE bs.id = :id ORDER BY bs.id")
        Optional<BookedSeatEntity> findByIdForUpdate(@Param("id") String id);

        @Lock(LockModeType.PESSIMISTIC_WRITE)
        @Query("""
                        SELECT bs
                        FROM BookedSeatEntity bs
                        WHERE bs.movieSchedule.id = :movieScheduleId
                          AND bs.id IN :ids ORDER BY bs.id
                        """)
        List<BookedSeatEntity> findSelectedSeatForBulkUpdate(
                        @Param("movieScheduleId") String movieScheduleId,
                        @Param("ids") List<String> ids);

        @Lock(LockModeType.PESSIMISTIC_WRITE)
        @Query("""
                        SELECT bs FROM BookedSeatEntity bs
                        WHERE bs.movieSchedule.id = :movieScheduleId
                          AND bs.updatedAt <= :cutOff
                          AND bs.status = 'onselect' ORDER BY bs.id
                        """)
        List<BookedSeatEntity> findExpiredSeatsForUpdate(
                        @Param("movieScheduleId") String movieScheduleId,
                        @Param("cutOff") OffsetDateTime cutOff);
}
