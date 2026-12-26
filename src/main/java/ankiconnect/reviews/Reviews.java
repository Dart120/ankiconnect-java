package ankiconnect.reviews;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.AnkiConnectResponse;
import ankiconnect.EndpointGroup;
import ankiconnect.reviews.request.GetLatestId;
import ankiconnect.reviews.request.ListReviews;
import ankiconnect.reviews.response.LatestReviewId;
import ankiconnect.reviews.response.Review;
import ankiconnect.shared.Page;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code reviews.*} endpoint group; obtain it via {@link AnkiConnect#reviews()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #listReviews(ListReviews)} calls {@code reviews.list}.</p>
 */
public class Reviews extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Reviews.class);

    public Reviews(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Reads the review history ({@code reviews.list}).
     *
     * <p>The response is one page; follow {@code nextCursor} with
     * {@link ListReviews#withCursor(String)} until it is {@code null}.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public Page<Review> listReviews(ListReviews params) {
        log.info("Listing reviews");
        return request("reviews.list", params,
                new TypeReference<AnkiConnectResponse<Page<Review>>>() { }).result();
    }

    /**
     * Convenience overload of {@link #listReviews(ListReviews)} for all history.
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public Page<Review> listReviews() {
        return listReviews(ListReviews.of());
    }

    /**
     * Reads the id of the latest review ({@code reviews.getLatestId}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public LatestReviewId getLatestReviewId(GetLatestId params) {
        log.info("Getting latest review id");
        return request("reviews.getLatestId", params, LatestReviewId.class).result();
    }

    /**
     * Convenience overload of {@link #getLatestReviewId(GetLatestId)} for all history.
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public LatestReviewId getLatestReviewId() {
        return getLatestReviewId(GetLatestId.of());
    }
}