package com.project.FlowCart.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequest{


@Email
@NotBlank(message = "INVALID, EMAIL, LOOKS  EMPTY")
private String email;

@NotBlank(message = "INVALID, PASSWORD LOOKS EMPTY")
private String password;

//CONSTRUCTOR
public LoginRequest() {
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public String getPassword() {
    return password;
}

public void setPassword(String password) {
    this.password= password;

}


}