package com.LOVABLECLONE.LOVABLE.CLONE.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupRequest(@NotBlank @Email String username, @NotBlank String name, @Size(min = 4, max = 10) String password) {
}
