package com.urbanairship.images;

import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.images.ImageLoader;
import java.util.Map;
import java.util.WeakHashMap;

public class DefaultImageLoader implements ImageLoader {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Map<ImageView, e> f37353a = new WeakHashMap();

    /* renamed from: b  reason: collision with root package name */
    private final a f37354b;

    class a extends e {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ ImageRequestOptions f37355l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Context context, a aVar, ImageView imageView, ImageRequestOptions imageRequestOptions, ImageRequestOptions imageRequestOptions2) {
            super(context, aVar, imageView, imageRequestOptions);
            this.f37355l = imageRequestOptions2;
        }

        /* access modifiers changed from: package-private */
        public void m(@Nullable ImageView imageView, boolean z10) {
            if (imageView != null) {
                DefaultImageLoader.this.f37353a.remove(imageView);
                ImageLoader.ImageLoadedCallback callback = this.f37355l.getCallback();
                if (callback != null) {
                    callback.onImageLoaded(z10);
                }
            }
        }
    }

    public DefaultImageLoader(@NonNull Context context) {
        this.f37354b = new a(context);
    }

    private void b(@Nullable ImageView imageView) {
        e remove;
        if (imageView != null && (remove = this.f37353a.remove(imageView)) != null) {
            remove.f();
        }
    }

    public void load(@NonNull Context context, @NonNull ImageView imageView, @NonNull ImageRequestOptions imageRequestOptions) {
        b(imageView);
        a aVar = new a(context, this.f37354b, imageView, imageRequestOptions, imageRequestOptions);
        this.f37353a.put(imageView, aVar);
        aVar.g();
    }
}
