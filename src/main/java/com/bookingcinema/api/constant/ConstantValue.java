
package com.bookingcinema.api.constant;

import java.util.List;

public class ConstantValue {
    private ConstantValue() {
    }

    public static final List<String> ALLOWED_TYPES_IMAGE = List.of("image/jpeg", "image/png", "image/webp", "image/avif");
    public static final String MOVIE_FOLDER_LABEL = "movies";
}