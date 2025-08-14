package g1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.m;
import androidx.camera.video.internal.encoder.n;
import com.google.auto.value.AutoValue;
import g1.g;

@RequiresApi
@AutoValue
public abstract class h {

    @AutoValue.Builder
    public static abstract class a {
        @NonNull
        public abstract h a();

        @NonNull
        public abstract a b(@Nullable m mVar);

        @NonNull
        public abstract a c(int i10);
    }

    @NonNull
    public static a a(@NonNull String str) {
        return new g.b().d(str).c(n.f3023a);
    }

    @Nullable
    public abstract m b();

    @NonNull
    public abstract String c();

    public abstract int d();
}
