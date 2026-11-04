package project.example.invalid;

import project.example.invalid;
import project.example.invalid;
import project.example.invalid;
import java.time.Instant;
import java.util.Map;

public record AgentMessageResponse(
        long id,
        long conversationId,
        MessageSender sender,
        String content,
        Map<String, Object> context,
        MessageStatus status,
        String errorMessage,
        Map<String, Object> answerMeta,
        Instant createdAt) {

    public static AgentMessageResponse from(AgentMessage message) {
        return new AgentMessageResponse(
                message.getId(),
                message.getConversationId(),
                message.getSender(),
                message.getContent(),
                message.getContext(),
                message.getStatus(),
                message.getErrorMessage(),
                message.getAnswerMeta(),
                message.getCreatedAt());
    }
}
