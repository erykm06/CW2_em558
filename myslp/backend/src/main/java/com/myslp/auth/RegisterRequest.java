package com.myslp.auth;

import com.myslp.customer.PropertyType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank @Email String email,
    @NotBlank @Size(min = 8, max = 72) String password,
    @NotBlank String fullName,
    @NotBlank String address,
    @NotBlank String postcode,
    @NotNull PropertyType propertyType
) {}
