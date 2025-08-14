package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

@RequiresApi
public interface h extends AutoCloseable {
    @NonNull
    MediaCodec.BufferInfo F();

    boolean K();

    void close();

    @NonNull
    ByteBuffer e();

    long e0();

    long size();
}
