package ankiconnect.media.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Objects;

/**
 * A hash to skip a media store when the incoming bytes match an existing file.
 *
 * @param algorithm the digest algorithm
 * @param digest the expected digest, hex-encoded
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record SkipIfHash(HashAlgorithm algorithm, String digest) {

    public SkipIfHash {
        Objects.requireNonNull(algorithm, "algorithm must not be null");
        Objects.requireNonNull(digest, "digest must not be null");
        if (digest.isEmpty()) {
            throw new IllegalStateException("digest cannot be empty");
        }
    }
}