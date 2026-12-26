package ankiconnect.media.request;

/**
 * Validation for media filenames: non-empty, without path separators or NUL bytes, and neither
 * {@code "."} nor {@code ".."}.
 */
final class MediaFilenames {

    static String check(String filename) {
        if (filename == null || filename.isEmpty()
                || filename.contains("/") || filename.contains("\\") || filename.indexOf('\0') >= 0
                || filename.equals(".") || filename.equals("..")) {
            throw new IllegalStateException("Invalid media filename: " + filename);
        }
        return filename;
    }

    private MediaFilenames() {
    }
}