package androidx.camera.video.internal.encoder;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import d1.l;
import java.util.concurrent.Executor;

@RequiresApi
public interface k {

    public interface a extends b, l<g1> {
    }

    public interface b {
    }

    public interface c extends b {

        public interface a {
            void a(@NonNull Surface surface);
        }

        void a(@NonNull Executor executor, @NonNull a aVar);
    }

    @NonNull
    b a();

    void b(@NonNull m mVar, @NonNull Executor executor);

    void c(long j10);

    void d();

    void pause();

    void release();

    void start();

    void stop();
}
