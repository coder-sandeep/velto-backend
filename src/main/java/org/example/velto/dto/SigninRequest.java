package org.example.velto.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SigninRequest {

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;
}
