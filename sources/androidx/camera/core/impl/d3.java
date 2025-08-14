package androidx.camera.core.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.d2;

@RequiresApi
public interface d3 {

    /* renamed from: a  reason: collision with root package name */
    public static final d3 f2284a = new a();

    class a implements d3 {
        a() {
        }

        @Nullable
        public u0 a(@NonNull b bVar, int i10) {
            return null;
        }
    }

    public enum b {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE
    }

    public interface c {
        @NonNull
        d3 a(@NonNull Context context) throws d2;
    }

    @Nullable
    u0 a(@NonNull b bVar, int i10);
}
