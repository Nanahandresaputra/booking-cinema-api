package com.bookingcinema.api.dto.external.xendit.responseXenditCreateInvoice;

import java.util.List;

import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.XenditCustomerInfo;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.XenditFeesInfo;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.XenditItemInfo;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.XenditMetaDataInfo;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseXenditCreateInvoiceDto {
    private String id;

    @JsonProperty("external_id")
    private String externalId;

    @JsonProperty("user_id")
    private String userId;

    private String status;

    @JsonProperty("merchant_name")
    private String merchantName;

    @JsonProperty("merchant_profile_picture_url")
    private String merchantProfilePictureUrl;

    private Integer amount;

    private String description;

    @JsonProperty("expiry_date")
    private String expiryDate;

    @JsonProperty("invoice_url")
    private String invoiceUrl;

    private String created;

    private String updated;

    private String currency;

    private List<XenditItemInfo> items;

    private List<XenditFeesInfo> fees;

    private XenditCustomerInfo customer;

    @JsonProperty("payment_channel")
    private String paymentChannel;

    @JsonProperty("metadata")
    private XenditMetaDataInfo metaData;

}
