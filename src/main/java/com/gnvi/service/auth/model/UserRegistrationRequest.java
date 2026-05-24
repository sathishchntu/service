package com.gnvi.service.auth.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRegistrationRequest {

    private String username;
    private String password;
    private String mailId;
    private String mobileNumber;
    private String companyName;
    private String companyId;
    private String role;
    private String status;

}
