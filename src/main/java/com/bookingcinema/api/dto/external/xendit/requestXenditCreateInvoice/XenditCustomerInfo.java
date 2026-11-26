package com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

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
@JsonInclude(JsonInclude.Include.NON_NULL)
public class XenditCustomerInfo {

    @JsonProperty("given_names")
    private String givenNames;

    private String email;

    @JsonProperty("mobile_number")
    private String mobileNumber;
}
