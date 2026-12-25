package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.EntityId;

import java.util.List;

/**
 * The result of {@code notes.create}: the ids created for a new note.
 *
 * @param noteId the new note's id
 * @param cardIds the ids of the note's cards
 */
public record NoteCreated(EntityId noteId, List<EntityId> cardIds) {
}
