package com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class XenditItemInfoDto {

    @NotNull
    @NotEmpty
    private String name;

    @NotNull
    @NotEmpty
    private Integer quantity;

    @NotNull
    @NotEmpty
    private Integer price;

    @NotNull
    @NotEmpty
    private String category;

}
