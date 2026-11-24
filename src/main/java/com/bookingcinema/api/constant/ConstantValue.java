
package com.bookingcinema.api.constant;

import java.util.List;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

public class ConstantValue {
    private ConstantValue() {
    }

    public static final List<String> ALLOWED_TYPES_IMAGE = List.of("image/jpeg", "image/png", "image/webp",
            "image/avif");
    public static final String MOVIE_FOLDER_LABEL = "movies";

    public static final String SUCCESS_MESSAGE = "Success";

    @Getter
    @RequiredArgsConstructor
    public enum USER_ROLE {
        ADMIN("admin"),
        CUSTOMER("customer"),
        SUPER_ADMIN("super_admin");

        private final String value;

        public static USER_ROLE fromValue(String value) {
            for (USER_ROLE role : values()) {
                if (role.value.equalsIgnoreCase(value)) {
                    return role;
                }
            }
            throw new IllegalArgumentException("Unknown role: " + value);
        }
    }

    @Getter
    @RequiredArgsConstructor
    public enum SEAT_LAYOUT_DISPLAY {
        SHOW("show"),
        NONE("none");

        private final String value;

        public static SEAT_LAYOUT_DISPLAY fromValue(String value) {
            for (SEAT_LAYOUT_DISPLAY display : values()) {
                if (display.value.equalsIgnoreCase(value)) {
                    return display;
                }
            }
            throw new IllegalArgumentException("Unknown display: " + value);
        }
    }

    @Getter
    @RequiredArgsConstructor
    public enum BOOKED_SEAT_STATUS {
        ONSELECT("onselect"),
        ONAVALILABLE("onavailable"),
        BOOKED("booked");

        private final String value;

        public static BOOKED_SEAT_STATUS fromValue(String value) {
            for (BOOKED_SEAT_STATUS status : values()) {
                if (status.value.equalsIgnoreCase(value)) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown status: " + value);
        }
    }

    @Getter
    @RequiredArgsConstructor
    public enum PAYMENT_METHOD_TYPE {
        VA("virtual_account"),
        E_WALLET("e_wallet"),
        BANK_TF("bank_transfer"),
        QRIS("qris");

        private final String value;

        public static PAYMENT_METHOD_TYPE fromValue(String value) {
            for (PAYMENT_METHOD_TYPE type : values()) {
                if (type.value.equalsIgnoreCase(value)) {
                    return type;
                }
            }
            throw new IllegalArgumentException("Unknown role: " + value);
        }
    }

    @Getter
    @RequiredArgsConstructor
    public enum ORDER_STATUS {
        PENDING("pending"),
        CANCELED("canceled"),
        SUCCESS("success");

        private final String value;

        public static ORDER_STATUS fromValue(String value) {
            for (ORDER_STATUS status : values()) {
                if (status.value.equalsIgnoreCase(value)) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown status: " + value);
        }
    }

    @Getter
    @RequiredArgsConstructor
    public enum MOVIE_SCHEDULE_STATUS {
        DRAFT("draft"),
        PUBLISHED("published"),
        TAKEDOWN_OR_EXPIRED("takedown_or_expired");

        private final String value;

        public static MOVIE_SCHEDULE_STATUS fromValue(String value) {
            for (MOVIE_SCHEDULE_STATUS status : values()) {
                if (status.value.equalsIgnoreCase(value)) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown status: " + value);
        }
    }

    @Getter
    @RequiredArgsConstructor
    public enum ERROR_MESSAGE {
        BAD_REQUEST("Bad Request."),
        FORBIDDEN("Forbidden."),
        UNAUTHORIZED("Unauthorized."),
        INVALID_CREDENTIAL("Invalid email or password."),
        NOT_FOUND("Data not found."),
        INVALID_STATUS_DRAFT("Only 'draft' data can be updated."),
        INVALID_STATUS_GENERAL("Cannot update data in its current status."),
        INTERNAL_SERVER_ERROR("Internal Server Error.");

        private final String value;

        public static ERROR_MESSAGE fromValue(String value) {
            for (ERROR_MESSAGE message : values()) {
                if (message.value.equalsIgnoreCase(value)) {
                    return message;
                }
            }
            throw new IllegalArgumentException("Unknown error type: " + value);
        }
    }

    public static boolean validateMovieScheduleStatus(String statusData) {
        return statusData.equals(MOVIE_SCHEDULE_STATUS.DRAFT.getValue())
                || statusData.equals(MOVIE_SCHEDULE_STATUS.PUBLISHED.getValue())
                || statusData.equals(MOVIE_SCHEDULE_STATUS.TAKEDOWN_OR_EXPIRED.getValue());
    }

    public static boolean validateBookedSeatStatus(String statusData) {
        return statusData.equals(ConstantValue.BOOKED_SEAT_STATUS.BOOKED.getValue())
                || statusData.equals(ConstantValue.BOOKED_SEAT_STATUS.ONSELECT.getValue())
                || statusData.equals(ConstantValue.BOOKED_SEAT_STATUS.ONAVALILABLE.getValue());
    }

    @Getter
    @RequiredArgsConstructor
    public enum XENDIT_PAYMENT_STATUS {
        VOIDED("VOIDED"),
        REVERSED("REVERSED"),
        SUCCESS("SUCCESS");

        private final String value;

        public static XENDIT_PAYMENT_STATUS fromValue(String value) {
            for (XENDIT_PAYMENT_STATUS status : values()) {
                if (status.value.equalsIgnoreCase(value)) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown status: " + value);
        }
    }
}
