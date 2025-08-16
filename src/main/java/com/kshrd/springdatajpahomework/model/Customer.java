package com.kshrd.springdatajpahomework.model;

import com.kshrd.springdatajpahomework.dto.response.CustomerResponse;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "customers")
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long id;

    private String name;

    private String address;

    @Column(name = "phone_number")
    private String phoneNumber;

    @OneToOne(mappedBy = "customer",cascade = CascadeType.ALL, orphanRemoval = true)
    private CustomerAccount account;

    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Order> orders;

    public CustomerResponse toResponse() {
        return CustomerResponse.builder()
                .customerId(id)
                .name(name)
                .address(address)
                .phoneNumber(phoneNumber)
                .username(account.getUsername())
                .password(account.getPassword())
                .isActive(account.getIsActive())
                .build();
    }

}
