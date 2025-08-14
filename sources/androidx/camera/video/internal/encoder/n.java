package androidx.camera.video.internal.encoder;

import android.media.MediaFormat;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.w2;

@RequiresApi
public interface n {

    /* renamed from: a  reason: collision with root package name */
    public static final int f3023a = m.f2319a;

    @NonNull
    MediaFormat a() throws j1;

    @NonNull
    w2 b();

    @NonNull
    String getMimeType();
}
