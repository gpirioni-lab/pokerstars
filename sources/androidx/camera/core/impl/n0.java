package androidx.camera.core.impl;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;
import java.util.concurrent.Executor;

@RequiresApi
@AutoValue
public abstract class n0 {
    @NonNull
    public static n0 a(@NonNull Executor executor, @NonNull Handler handler) {
        return new d(executor, handler);
    }

    @NonNull
    public abstract Executor b();

    @NonNull
    public abstract Handler c();
}
