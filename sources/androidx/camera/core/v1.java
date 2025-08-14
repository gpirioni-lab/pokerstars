package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

@RequiresApi
public interface v1 extends AutoCloseable {

    public interface a {
        @NonNull
        ByteBuffer c();

        int d();

        int e();
    }

    @NonNull
    s1 G0();

    @Nullable
    Image L0();

    void U(@Nullable Rect rect);

    void close();

    int getFormat();

    int getHeight();

    int getWidth();

    @SuppressLint({"ArrayReturn"})
    @NonNull
    a[] m0();

    @NonNull
    Rect t0();
}
