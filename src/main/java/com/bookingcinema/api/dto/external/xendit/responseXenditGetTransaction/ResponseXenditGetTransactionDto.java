package com.bookingcinema.api.dto.external.xendit.responseXenditGetTransaction;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseXenditGetTransactionDto {
    private String id;

    @JsonProperty("product_id")
    private String productId;

    private String type;

    private String status;

    @JsonProperty("channel_category")
    private String channelCategory;

    @JsonProperty("channel_code")
    private String channelCode;

    @JsonProperty("reference_id")
    private String referenceId;

    @JsonProperty("account_identifier")
    private String accountIdentifier;

    private String currency;

    private Integer amount;

    @JsonProperty("net_amount")
    private Integer netAmount;

    @JsonProperty("net_amount_currency")
    private String netAmountCurrency;

    private String cashflow;

    @JsonProperty("settlement_status")
    private String settlementStatus;

    @JsonProperty("business_id")
    private String businessId;

    private String created;

    private String updated;
}
