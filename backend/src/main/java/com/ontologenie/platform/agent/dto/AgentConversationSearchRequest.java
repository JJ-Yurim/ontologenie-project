package project.example.invalid;

import jakarta.validation.constraints.Min;

public record AgentConversationSearchRequest(@Min(0) Integer page, @Min(1) Integer size) {}
