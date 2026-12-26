package ankiconnect.api.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The runtime limits reported by {@code api.describe}.
 *
 * @param maxRequestBytes the maximum JSON request body size, in bytes
 * @param maxBatchItems the maximum number of requests in a JSON-RPC batch
 * @param maxPageSize the maximum page size for paginated results
 * @param operationRetentionSeconds how long completed operations are retained
 * @param maxActiveOperations the maximum number of simultaneously active operations
 * @param maxRetainedOperations the maximum number of retained operation records
 * @param maxMediaBytes the maximum media file size, in bytes
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Limits(int maxRequestBytes,
                     int maxBatchItems,
                     int maxPageSize,
                     int operationRetentionSeconds,
                     int maxActiveOperations,
                     int maxRetainedOperations,
                     int maxMediaBytes) {
}