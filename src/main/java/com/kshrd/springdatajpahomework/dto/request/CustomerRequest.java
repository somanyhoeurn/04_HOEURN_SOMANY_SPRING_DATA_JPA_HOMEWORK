package com.kshrd.springdatajpahomework.dto.request;
import com.kshrd.springdatajpahomework.model.Customer;
import com.kshrd.springdatajpahomework.model.CustomerAccount;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerRequest {

    @NotBlank(message = "must not be blank")
    private String name;

    private String address;

    @Pattern(
            regexp = "^(0\\d{8}|\\+855\\d{8})$",
            message = "Phone number must be a valid Cambodian mobile number (0XXXXXXXX or +855XXXXXXXX)"
    )
    private String phoneNumber;

    @NotBlank(message = "must not be blank")
    private String username;

    @NotBlank(message = "must not be blank")
    private String password;

    public Customer toEntity() {
        return Customer.builder()
                .name(name)
                .address(address)
                .phoneNumber(phoneNumber)
                .account(CustomerAccount.builder()
                        .username(username)
                        .password(password)
                        .build())
                .build();
    }

}
