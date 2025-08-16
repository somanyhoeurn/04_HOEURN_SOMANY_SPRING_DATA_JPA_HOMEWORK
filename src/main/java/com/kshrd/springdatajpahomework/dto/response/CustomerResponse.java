package com.kshrd.springdatajpahomework.dto.response;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponse {

    private Long customerId;
    private String name;
    private String address;
    private String phoneNumber;
    private String username;
    private String password;
    private Boolean isActive;

}
