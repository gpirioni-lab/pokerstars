package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class w {

    @AutoValue
    public static abstract class a {
        @NonNull
        public static a a(int i10) {
            return b(i10, (Throwable) null);
        }

        @NonNull
        public static a b(int i10, @Nullable Throwable th2) {
            return new g(i10, th2);
        }

        @Nullable
        public abstract Throwable c();

        public abstract int d();
    }

    public enum b {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    @NonNull
    public static w a(@NonNull b bVar) {
        return b(bVar, (a) null);
    }

    @NonNull
    public static w b(@NonNull b bVar, @Nullable a aVar) {
        return new f(bVar, aVar);
    }

    @Nullable
    public abstract a c();

    @NonNull
    public abstract b d();
}
