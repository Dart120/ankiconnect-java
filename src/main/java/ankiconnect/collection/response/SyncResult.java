package ankiconnect.collection.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The final result of a {@code collection.sync} operation.
 *
 * @param collectionComplete whether the collection part of the sync completed
 * @param mediaComplete whether the media part of the sync completed
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record SyncResult(boolean collectionComplete, boolean mediaComplete) {
}