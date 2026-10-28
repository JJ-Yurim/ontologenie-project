package project.example.invalid;

import jakarta.validation.constraints.NotBlank;

public record PasswordChangeRequest(
        @NotBlank String currentPassword, @NotBlank String newPassword) {}
