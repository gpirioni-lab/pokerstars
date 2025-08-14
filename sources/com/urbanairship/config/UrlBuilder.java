package com.urbanairship.config;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class UrlBuilder {

    /* renamed from: a  reason: collision with root package name */
    private Uri.Builder f36973a;

    public UrlBuilder(@Nullable String str) {
        if (str != null) {
            this.f36973a = Uri.parse(str).buildUpon();
        }
    }

    @NonNull
    public UrlBuilder appendEncodedPath(@NonNull String str) {
        Uri.Builder builder = this.f36973a;
        if (builder != null) {
            builder.appendEncodedPath(str);
        }
        return this;
    }

    @NonNull
    public UrlBuilder appendPath(@NonNull String str) {
        Uri.Builder builder = this.f36973a;
        if (builder != null) {
            builder.appendPath(str);
        }
        return this;
    }

    @NonNull
    public UrlBuilder appendQueryParameter(@NonNull String str, @NonNull String str2) {
        Uri.Builder builder = this.f36973a;
        if (builder != null) {
            builder.appendQueryParameter(str, str2);
        }
        return this;
    }

    @Nullable
    public Uri build() {
        Uri.Builder builder = this.f36973a;
        if (builder == null) {
            return null;
        }
        return builder.build();
    }
}
