package com.urbanairship.images;

import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.NonNull;

public interface ImageLoader {

    public interface ImageLoadedCallback {
        void onImageLoaded(boolean z10);
    }

    void load(@NonNull Context context, @NonNull ImageView imageView, @NonNull ImageRequestOptions imageRequestOptions);
}
