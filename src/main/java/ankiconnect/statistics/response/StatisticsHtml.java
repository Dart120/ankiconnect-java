package ankiconnect.statistics.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The collection's statistics report as HTML.
 *
 * @param html the report's HTML
 * @param format always {@code legacyReport}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record StatisticsHtml(String html, String format) {
}