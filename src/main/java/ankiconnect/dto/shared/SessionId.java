package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Objects;

public record SessionId(String sessionId) {

    public SessionId {
        Objects.requireNonNull(sessionId, "sessionId must not be null");
        if (sessionId.isEmpty()) {
            throw new IllegalStateException("Session ID cannot be empty");
        }
    }

    @JsonValue
    public String sessionId() {
        return sessionId;
    }

    @JsonCreator
    public static SessionId from(String sessionId) {
        return new SessionId(sessionId);
    }
}