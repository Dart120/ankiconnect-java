package ankiconnect.advanced.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code advanced.reviews.import}: import review history. Runs as an operation.
 *
 * <p>The import is transactional: every record is validated before any is written, and duplicate
 * ids — both within the request and against the collection — are rejected.</p>
 *
 * @param reviews the review history records to import
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ImportReviews(List<ReviewImport> reviews, SessionId session) {

    public ImportReviews {
        Objects.requireNonNull(reviews, "reviews must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static ImportReviews of(List<ReviewImport> reviews) {
        return new ImportReviews(reviews, null);
    }

    public ImportReviews withSession(SessionId session) {
        return new ImportReviews(reviews, session);
    }
}