package com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data 
@Getter 
@Setter
public class XenditFeesInfo {
    
    private String type;
    private Integer value;

}
