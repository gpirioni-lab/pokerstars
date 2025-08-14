package com.plaid.internal;

import android.webkit.WebResourceResponse;
import org.jetbrains.annotations.NotNull;

public final class mg {
    @NotNull
    public static final String a(@NotNull WebResourceResponse webResourceResponse) {
        return "WebResourceResponse{, MimeType='" + webResourceResponse.getMimeType() + "', Encoding='" + webResourceResponse.getEncoding() + "', StatusCode=" + webResourceResponse.getStatusCode() + ", ReasonPhrase='" + webResourceResponse.getReasonPhrase() + "', ResponseHeaders=" + webResourceResponse.getResponseHeaders() + ", data=" + webResourceResponse.getData() + '}';
    }
}
