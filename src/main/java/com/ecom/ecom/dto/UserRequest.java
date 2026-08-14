package com.ecom.ecom.dto;

import com.ecom.ecom.model.UserRole;
import lombok.Data;


@Data
public class UserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private AddressDTO address;
//    private UserRole role= UserRole.CUSTOMER;
}
