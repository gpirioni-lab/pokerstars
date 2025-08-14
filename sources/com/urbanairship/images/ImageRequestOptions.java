package com.urbanairship.images;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.images.ImageLoader;

public final class ImageRequestOptions {

    /* renamed from: a  reason: collision with root package name */
    private final int f37357a;

    /* renamed from: b  reason: collision with root package name */
    private final String f37358b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final ImageLoader.ImageLoadedCallback f37359c;

    /* renamed from: d  reason: collision with root package name */
    private final int f37360d;

    /* renamed from: e  reason: collision with root package name */
    private final int f37361e;

    public static final class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f37362a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final String f37363b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public ImageLoader.ImageLoadedCallback f37364c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f37365d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f37366e;

        @NonNull
        public ImageRequestOptions build() {
            return new ImageRequestOptions(this);
        }

        @NonNull
        public Builder setFallbackDimensions(int i10, int i11) {
            this.f37365d = i10;
            this.f37366e = i11;
            return this;
        }

        @NonNull
        public Builder setImageLoadedCallback(ImageLoader.ImageLoadedCallback imageLoadedCallback) {
            this.f37364c = imageLoadedCallback;
            return this;
        }

        @NonNull
        public Builder setPlaceHolder(int i10) {
            this.f37362a = i10;
            return this;
        }

        private Builder(@Nullable String str) {
            this.f37365d = -1;
            this.f37366e = -1;
            this.f37363b = str;
        }
    }

    @NonNull
    public static Builder newBuilder(@Nullable String str) {
        return new Builder(str);
    }

    @Nullable
    public ImageLoader.ImageLoadedCallback getCallback() {
        return this.f37359c;
    }

    public int getPlaceHolder() {
        return this.f37357a;
    }

    @Nullable
    public String getUrl() {
        return this.f37358b;
    }

    public int getZeroHeightFallback() {
        return this.f37361e;
    }

    public int getZeroWidthFallback() {
        return this.f37360d;
    }

    private ImageRequestOptions(@NonNull Builder builder) {
        this.f37358b = builder.f37363b;
        this.f37357a = builder.f37362a;
        this.f37359c = builder.f37364c;
        this.f37360d = builder.f37365d;
        this.f37361e = builder.f37366e;
    }
}
