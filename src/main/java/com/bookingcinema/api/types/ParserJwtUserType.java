package com.bookingcinema.api.types;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor 
@AllArgsConstructor
@Builder 
public class ParserJwtUserType {
    private String id;
    private String email;
    private String name;
}
