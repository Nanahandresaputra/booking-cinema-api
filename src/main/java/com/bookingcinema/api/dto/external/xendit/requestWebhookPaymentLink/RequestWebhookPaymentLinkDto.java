package com.bookingcinema.api.dto.external.xendit.requestWebhookPaymentLink;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestWebhookPaymentLinkDto {
    private String id;

    @JsonProperty("external_id")
    private String externalId;

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("is_high")
    private Boolean isHigh;

    @JsonProperty("payment_method")
    private String paymentMethod;

    private String status;

    @JsonProperty("merchant_name")
    private String merchantName;

    private Integer amount;

    @JsonProperty("paid_amount")
    private Integer paidAmount;

    @JsonProperty("paid_at")
    private String paidAt;

    @JsonProperty("payer_email")
    private String payerEmail;

    private String description;

    @JsonProperty("adjusted_received_amount")
    private Integer adjustedReceivedAmount;

    @JsonProperty("fees_paid_amount")
    private Integer feesPaidAmount;

    private String updated;

    private String created;

    private String currency;

    @JsonProperty("payment_channel")
    private String paymentChannel;

    @JsonProperty("payment_destination")
    private String paymentDestination;

}
