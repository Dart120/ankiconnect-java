package ankiconnect.notes.response;

import ankiconnect.shared.EntityId;

import java.util.List;

/**
 * The result of {@code notes.create}: the ids created for a new note.
 *
 * @param cardIds the ids of the note's cards
 */
public record NoteCreated(EntityId noteId, List<EntityId> cardIds) {
}
