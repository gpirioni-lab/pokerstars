package androidx.camera.video.internal.encoder;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;

@RequiresApi
public interface g1 {
    void a(boolean z10);

    boolean b();

    void c(long j10);

    boolean cancel();

    @NonNull
    ListenableFuture<Void> d();

    @NonNull
    ByteBuffer e();
}
