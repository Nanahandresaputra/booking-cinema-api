package com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data 
@Getter 
@Setter 
@JsonInclude(JsonInclude.Include.NON_NULL)
public class XenditCustomerInfo {

    @JsonProperty("given_names")
    private String givenNames;

    private String surname;

    private  String email;

    @JsonProperty("mobile_number")
    private String mobileNumber;
}
