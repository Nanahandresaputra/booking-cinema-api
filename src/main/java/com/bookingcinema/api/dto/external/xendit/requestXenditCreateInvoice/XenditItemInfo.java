package com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XenditItemInfo {

    // @NotNull
    // @NotEmpty
    private String name;

    // @NotNull
    // @NotEmpty
    private Integer quantity;

    // @NotNull
    // @NotEmpty
    private Integer price;

}
