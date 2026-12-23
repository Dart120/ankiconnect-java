package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.EntityId;

import java.util.List;

public record NoteCreated(EntityId noteId, List<EntityId> cardIds) {
}
