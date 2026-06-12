ALTER TABLE movie_schedules ADD COLUMN movies_id VARCHAR(50) NOT NULL;

ALTER TABLE movie_schedules ADD CONSTRAINT fk_movie_schedule
        FOREIGN KEY (movies_id)
        REFERENCES movies(id);