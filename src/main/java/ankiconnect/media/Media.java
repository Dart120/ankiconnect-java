package ankiconnect.media;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.AnkiConnectResponse;
import ankiconnect.EndpointGroup;
import ankiconnect.operations.Operations;
import ankiconnect.media.request.Delete;
import ankiconnect.media.request.Get;
import ankiconnect.media.request.GetDirectory;
import ankiconnect.media.request.ListMedia;
import ankiconnect.media.request.Store;
import ankiconnect.media.response.MediaContent;
import ankiconnect.media.response.MediaDirectory;
import ankiconnect.media.response.MediaStored;
import ankiconnect.shared.Ack;
import ankiconnect.shared.OperationHandle;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * The {@code media.*} endpoint group; obtain it via {@link AnkiConnect#media()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #listMedia(ListMedia)} calls {@code media.list}.</p>
 *
 * <p>{@code store} runs as an operation: it returns an {@link OperationHandle} whose result is a
 * {@link MediaStored}.</p>
 */
public class Media extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Media.class);

    public Media(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Lists media filenames ({@code media.list}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public List<String> listMedia(ListMedia params) {
        log.info("Listing media");
        return request("media.list", params, new TypeReference<AnkiConnectResponse<List<String>>>() { }).result();
    }

    /**
     * Convenience overload of {@link #listMedia(ListMedia)} for all media files.
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public List<String> listMedia() {
        return listMedia(ListMedia.of());
    }

    /**
     * Reads a media file's bytes ({@code media.get}).
     *
     * @throws AnkiConnectException if the file does not exist or the API returns an error
     */
    public MediaContent getMedia(Get params) {
        log.info("Getting media {}", params.filename());
        return request("media.get", params, MediaContent.class).result();
    }

    /**
     * Convenience overload of {@link #getMedia(Get)} for a bare filename.
     *
     * @throws AnkiConnectException if the file does not exist or the API returns an error
     */
    public MediaContent getMedia(String filename) {
        return getMedia(Get.of(filename));
    }

    /**
     * Reads the collection's media directory ({@code media.getDirectory}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public MediaDirectory getMediaDirectory() {
        log.info("Getting media directory");
        return request("media.getDirectory", new GetDirectory(null), MediaDirectory.class).result();
    }

    /**
     * Stores a media file ({@code media.store}).
     *
     * <p>The operation's result is a {@link MediaStored}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle storeMedia(Store params) {
        log.info("Storing media {}", params.filename());
        return request("media.store", params, OperationHandle.class).result();
    }

    /**
     * Deletes a media file ({@code media.delete}).
     *
     * @throws AnkiConnectException if the file does not exist or the API returns an error
     */
    public Ack deleteMedia(Delete params) {
        log.info("Deleting media {}", params.filename());
        return request("media.delete", params, Ack.class).result();
    }

    /**
     * Convenience overload of {@link #deleteMedia(Delete)} for a bare filename.
     *
     * @throws AnkiConnectException if the file does not exist or the API returns an error
     */
    public Ack deleteMedia(String filename) {
        return deleteMedia(Delete.of(filename));
    }
}