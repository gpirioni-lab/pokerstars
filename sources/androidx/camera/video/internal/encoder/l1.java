package androidx.camera.video.internal.encoder;

import android.os.SystemClock;
import androidx.annotation.RequiresApi;
import java.util.concurrent.TimeUnit;

@RequiresApi
public class l1 implements m1 {
    public long a() {
        return TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
    }

    public long b() {
        return TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
    }
}
