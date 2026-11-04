package project.example.invalid;

import jakarta.validation.constraints.Min;

public record AgentMessageSearchRequest(@Min(0) Integer page, @Min(1) Integer size) {}
