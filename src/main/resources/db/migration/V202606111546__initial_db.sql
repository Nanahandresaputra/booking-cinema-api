CREATE TABLE users (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE categories (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE cinemas (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    address VARCHAR(100),
    lat VARCHAR(20),
    long VARCHAR(20),
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE age_ratings (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL,
    code VARCHAR(50) UNIQUE NOT NULL,
    logo_img VARCHAR(500),
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE movies (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL,
    synopsis TEXT,
    age_ratings_id VARCHAR(50) NOT NULL,
    movie_rating DOUBLE PRECISION DEFAULT 0,
    poster_img VARCHAR(500),
    banner_img VARCHAR(500),
    duration INTEGER DEFAULT 0,
    trailer_url VARCHAR(500),
    producer VARCHAR(500),
    cast_member VARCHAR(500),
    writer VARCHAR(500),
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_age_rating
        FOREIGN KEY (age_ratings_id)
        REFERENCES age_ratings(id)
);

CREATE TABLE movie_category_pivot (
    id VARCHAR(50) PRIMARY KEY,
    movies_id VARCHAR(50) NOT NULL,
    categories_id VARCHAR(50) NOT NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_movie_category
        FOREIGN KEY (movies_id)
        REFERENCES movies(id),

    CONSTRAINT fk_category_movie
        FOREIGN KEY (categories_id)
        REFERENCES categories(id)
);

CREATE TABLE studio (
    id VARCHAR(50) PRIMARY KEY,
    type VARCHAR(50) NOT NULL,
    cinemas_id VARCHAR(50) NOT NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_cinemas_studio
        FOREIGN KEY (cinemas_id)
        REFERENCES cinemas(id)
);

CREATE TABLE seat_layout (
    id VARCHAR(50) PRIMARY KEY,
    number_seat VARCHAR(10) NOT NULL,
    row_index INTEGER NOT NULL,
    display VARCHAR(10) NOT NULL,
    studio_id VARCHAR(50) NOT NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,   
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_seat_studio_layout
        FOREIGN KEY (studio_id)
        REFERENCES studio(id)
);

CREATE TABLE movie_schedules (
    id VARCHAR(50) PRIMARY KEY,
    time_schedule TIME(0) NOT NULL,
    date_schedule DATE NOT NULL,
    movies_id VARCHAR(50) NOT NULL,
    studio_id VARCHAR(50) NOT NULL,
    price INTEGER NOT NULL DEFAULT 0,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,   
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_movie_schedule
        FOREIGN KEY (movies_id)
        REFERENCES movies(id),
    
    CONSTRAINT fk_studio_schedule
        FOREIGN KEY (studio_id)
        REFERENCES studio(id)
);

CREATE TABLE payment_method (
    id VARCHAR(50) PRIMARY KEY,
    type VARCHAR(50) NOT NULL,
    provider VARCHAR(50) NOT NULL,
    logo_img VARCHAR(500),
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,   
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE booked_seat (
    id VARCHAR(50) PRIMARY KEY,
    status VARCHAR(20),
    users_id VARCHAR(50) NOT NULL,
    seat_layout_id VARCHAR(50) NOT NULL,
    movie_schedules_id VARCHAR(50) NOT NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,   
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_users_booked_seat
        FOREIGN KEY (users_id)
        REFERENCES users(id),

    CONSTRAINT fk_seat_layout_booked_seat
        FOREIGN KEY (seat_layout_id)
        REFERENCES seat_layout(id),

    CONSTRAINT fk_movie_schedule_booked_seat
        FOREIGN KEY (movie_schedules_id)
        REFERENCES movie_schedules(id)
);

CREATE TABLE orders (
    id VARCHAR(50) PRIMARY KEY,
    code VARCHAR(50) NOT NULL,
    payment_method_id VARCHAR(50) NOT NULL,
    users_id VARCHAR(50) NOT NULL,
    movie_schedules_id VARCHAR(50) NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,   
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_users_orders
        FOREIGN KEY (users_id)
        REFERENCES users(id),

     CONSTRAINT fk_payment_orders
        FOREIGN KEY (payment_method_id)
        REFERENCES payment_method(id),

     CONSTRAINT fk_movie_schedules_orders
        FOREIGN KEY (movie_schedules_id)
        REFERENCES movie_schedules(id)
);

CREATE TABLE order_items (
    id VARCHAR(50) PRIMARY KEY,
    booked_seat_id VARCHAR(50) NOT NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,   
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_booked_seat_order_items
        FOREIGN KEY (booked_seat_id)
        REFERENCES booked_seat(id)
);