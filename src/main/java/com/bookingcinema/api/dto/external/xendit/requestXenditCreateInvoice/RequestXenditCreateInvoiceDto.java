package com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RequestXenditCreateInvoiceDto {

    // @NotNull
    // @NotEmpty
    @JsonProperty("external_id")
    private String externalId;

    // @NotNull
    // @NotEmpty
    private Integer amount;

    // @NotNull
    // @NotEmpty
    private XenditCustomerInfo customer;

    // @NotNull
    // @NotEmpty
    private String currency;

    // @NotNull
    // @NotEmpty
    List<XenditFeesInfo> fees;

    // @NotNull
    // @NotEmpty
    @JsonProperty("payment_methods")
    private List<String> paymentMethods;

    // @NotNull
    // @NotEmpty
    private List<XenditItemInfo> items;

    // @NotNull 
    // @NotEmpty 
    @JsonProperty("metadata")
    private XenditMetaDataInfo metaData;
}
