package com.example.timetrip.global.util;

import java.nio.charset.StandardCharsets;
import org.springframework.web.util.UriUtils;

public class MediaUrlUtils {

    private MediaUrlUtils() {
    }

    public static String encodeHttpUrl(String url) {
        if (url == null || url.isBlank() || !isHttpUrl(url)) {
            return url;
        }

        int schemeEnd = url.indexOf("://");
        int pathStart = url.indexOf('/', schemeEnd + 3);
        if (pathStart < 0) {
            return url;
        }

        String prefix = url.substring(0, pathStart);
        String remainder = url.substring(pathStart);
        String fragment = "";
        int fragmentStart = remainder.indexOf('#');
        if (fragmentStart >= 0) {
            fragment = remainder.substring(fragmentStart);
            remainder = remainder.substring(0, fragmentStart);
        }

        String query = "";
        int queryStart = remainder.indexOf('?');
        if (queryStart >= 0) {
            query = remainder.substring(queryStart);
            remainder = remainder.substring(0, queryStart);
        }

        return prefix + encodePath(remainder) + query + fragment;
    }

    private static boolean isHttpUrl(String url) {
        return url.startsWith("http://") || url.startsWith("https://");
    }

    private static String encodePath(String path) {
        String[] segments = path.split("/", -1);
        StringBuilder encodedPath = new StringBuilder(path.length());
        for (int i = 0; i < segments.length; i++) {
            if (i > 0) {
                encodedPath.append('/');
            }
            encodedPath.append(encodePathSegment(segments[i]));
        }
        return encodedPath.toString();
    }

    private static String encodePathSegment(String segment) {
        if (segment.isEmpty()) {
            return segment;
        }

        try {
            return UriUtils.encodePathSegment(UriUtils.decode(segment, StandardCharsets.UTF_8), StandardCharsets.UTF_8);
        } catch (IllegalArgumentException ignored) {
            return UriUtils.encodePathSegment(segment, StandardCharsets.UTF_8);
        }
    }
}
