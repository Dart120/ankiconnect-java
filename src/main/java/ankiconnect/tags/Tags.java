package ankiconnect.tags;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.AnkiConnectResponse;
import ankiconnect.EndpointGroup;
import ankiconnect.shared.Count;
import ankiconnect.shared.EntityId;
import ankiconnect.shared.Items;
import ankiconnect.tags.request.Add;
import ankiconnect.tags.request.Remove;
import ankiconnect.tags.request.Replace;
import ankiconnect.tags.response.TagAddItem;
import ankiconnect.tags.response.TagRemoveItem;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

/**
 * The {@code tags.*} endpoint group; obtain it via {@link AnkiConnect#tags()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #addTags(Add)} calls {@code tags.add}.</p>
 */
public class Tags extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Tags.class);

    public Tags(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Lists the registered tags ({@code tags.list}).
     *
     * @return all registered tag names
     * @throws AnkiConnectException if no collection is open or the API returns an error
     */
    public List<String> listTags() {
        log.info("Listing tags");
        return request("tags.list", Map.of(), new TypeReference<AnkiConnectResponse<List<String>>>() { }).result();
    }

    /**
     * Adds tags on selected notes ({@code tags.add}).
     *
     * <p>Items correspond to the input notes by index; a failed addition carries an error
     * (see {@link TagAddItem#isError()}).</p>
     *
     * @param params the notes, the tags to add, and an optional session
     * @return one item per input note
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<TagAddItem> addTags(Add params) {
        log.info("Adding tags to {} notes", params.noteIds().size());
        return request("tags.add", params, new TypeReference<AnkiConnectResponse<Items<TagAddItem>>>() { }).result().items();
    }

    /**
     * Convenience overload of {@link #addTags(Add)} for bare note ids and tags.
     *
     * @param noteIds the notes to add the tags to
     * @return one item per input note
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<TagAddItem> addTags(List<EntityId> noteIds, List<String> tags) {
        return addTags(Add.of(noteIds, tags));
    }

    /**
     * Removes tags on selected notes ({@code tags.remove}).
     *
     * <p>Items correspond to the input notes by index; a failed removal carries an error
     * (see {@link TagRemoveItem#isError()}).</p>
     *
     * @param params the notes, the tags to remove, and an optional session
     * @return one item per input note
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<TagRemoveItem> removeTags(Remove params) {
        log.info("Removing tags from {} notes", params.noteIds().size());
        return request("tags.remove", params, new TypeReference<AnkiConnectResponse<Items<TagRemoveItem>>>() { }).result().items();
    }

    /**
     * Convenience overload of {@link #removeTags(Remove)} for bare note ids and tags.
     *
     * @param noteIds the notes to remove the tags from
     * @return one item per input note
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<TagRemoveItem> removeTags(List<EntityId> noteIds, List<String> tags) {
        return removeTags(Remove.of(noteIds, tags));
    }

    /**
     * Replaces a tag on explicit notes or all notes ({@code tags.replace}).
     *
     * @param params the tags to swap, exactly one selector (note ids or all notes), and an
     *               optional session
     * @return how many notes were changed
     * @throws AnkiConnectException if the API returns an error
     */
    public Count replaceTags(Replace params) {
        log.info("Replacing tag {}", params.from());
        return request("tags.replace", params, new TypeReference<AnkiConnectResponse<Count>>() { }).result();
    }

    /**
     * Removes unused tag registrations ({@code tags.deleteUnused}).
     *
     * @return how many tag registrations were removed
     * @throws AnkiConnectException if no collection is open or the API returns an error
     */
    public Count deleteUnusedTags() {
        log.info("Deleting unused tags");
        return request("tags.deleteUnused", Map.of(), new TypeReference<AnkiConnectResponse<Count>>() { }).result();
    }
}