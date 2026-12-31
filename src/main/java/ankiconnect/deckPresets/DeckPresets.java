package ankiconnect.deckPresets;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.AnkiConnectResponse;
import ankiconnect.EndpointGroup;
import ankiconnect.operations.Operations;
import ankiconnect.deckPresets.request.Assign;
import ankiconnect.deckPresets.request.Create;
import ankiconnect.deckPresets.request.Delete;
import ankiconnect.deckPresets.request.Get;
import ankiconnect.deckPresets.request.Update;
import ankiconnect.deckPresets.response.DeckPreset;
import ankiconnect.shared.EntitySummary;
import ankiconnect.shared.OperationHandle;
import ankiconnect.shared.Reference;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

/**
 * The {@code deckPresets.*} endpoint group; obtain it via {@link AnkiConnect#deckPresets()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #listDeckPresets()} calls {@code deckPresets.list}.</p>
 *
 * <p>{@code update}, {@code assign}, and {@code delete} run as operations: they return an
 * {@link OperationHandle} to track via {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
 */
public class DeckPresets extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(DeckPresets.class);

    public DeckPresets(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Lists the available deck presets ({@code deckPresets.list}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public List<EntitySummary> listDeckPresets() {
        log.info("Listing deck presets");
        return request("deckPresets.list", Map.of(), new TypeReference<AnkiConnectResponse<List<EntitySummary>>>() { }).result();
    }

    /**
     * Reads a preset's settings ({@code deckPresets.get}).
     *
     * @throws AnkiConnectException if the preset does not exist or the API returns an error
     */
    public DeckPreset getDeckPreset(Get params) {
        log.info("Getting deck preset {}", params.preset());
        return request("deckPresets.get", params, DeckPreset.class).result();
    }

    /**
     * Convenience overload of {@link #getDeckPreset(Get)} for a bare preset reference.
     *
     * @throws AnkiConnectException if the preset does not exist or the API returns an error
     */
    public DeckPreset getDeckPreset(Reference preset) {
        return getDeckPreset(Get.of(preset));
    }

    /**
     * Creates a preset by cloning another preset or the native defaults
     * ({@code deckPresets.create}).
     *
     * @throws AnkiConnectException if the name repeats another preset, or the API returns an
     *              error
     */
    public DeckPreset createDeckPreset(Create params) {
        log.info("Creating deck preset {}", params.name());
        return request("deckPresets.create", params, DeckPreset.class).result();
    }

    /**
     * Updates a preset and all dependent cards ({@code deckPresets.update}).
     *
     * <p>Known issue: as of AnkiConnect 26.12.7.0, the operation reports
     * {@code internalError} whenever the preset's {@code easyDaysPercentages} is empty — the
     * response schema requires exactly seven entries, while Default-cloned presets carry none.
     * The update itself is applied; only the reported result is lost.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle updateDeckPreset(Update params) {
        log.info("Updating deck preset {}", params.preset());
        return request("deckPresets.update", params, OperationHandle.class).result();
    }

    /**
     * Assigns a preset to decks and updates their dependent cards
     * ({@code deckPresets.assign}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle assignDeckPreset(Assign params) {
        log.info("Assigning deck preset {} to {} decks", params.preset(), params.decks().size());
        return request("deckPresets.assign", params, OperationHandle.class).result();
    }

    /**
     * Deletes a preset, explicitly reassigning dependent decks first
     * ({@code deckPresets.delete}).
     *
     * @throws AnkiConnectException if the preset is in use without a replacement, is the Default
     *              preset, or the API returns an error
     */
    public OperationHandle deleteDeckPreset(Delete params) {
        log.info("Deleting deck preset {}", params.preset());
        return request("deckPresets.delete", params, OperationHandle.class).result();
    }
}