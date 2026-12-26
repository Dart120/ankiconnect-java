package ankiconnect.media.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The hash algorithm of a {@link SkipIfHash} digest.
 */
public enum HashAlgorithm {

    @JsonProperty("md5")
    MD5,

    @JsonProperty("sha256")
    SHA256
}