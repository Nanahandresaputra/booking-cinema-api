package com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice;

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
public class XenditFeesInfo {
    
    private String type;
    private Integer value;

}
