package com.exception.pratice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserInputDto {

    @NotBlank(message = "User name should not be blank")
    private String userName;

    @NotBlank(message = "Address should not be blank")
    @Size(min = 3, max = 30,
            message = "Address should be minimum 3 and maximum 30 characters")
    private String userAddress;

    @NotBlank(message = "Mobile number should not be blank")
    @Pattern(regexp = "^[0-9]{10}$",
            message = "Mobile number must be exactly 10 digits")
    private String userNumber;

    // getters & setters
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(String userAddress) {
        this.userAddress = userAddress;
    }

    public String getUserNumber() {
        return userNumber;
    }

    public void setUserNumber(String userNumber) {
        this.userNumber = userNumber;
    }
}
