package androidx.camera.video.internal.encoder;

import android.media.MediaFormat;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.w2;
import androidx.camera.video.internal.encoder.d;
import com.google.android.gms.common.Scopes;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class n1 implements n {

    @AutoValue.Builder
    public static abstract class a {
        a() {
        }

        @NonNull
        public abstract n1 a();

        @NonNull
        public abstract a b(int i10);

        @NonNull
        public abstract a c(int i10);

        @NonNull
        public abstract a d(int i10);

        @NonNull
        public abstract a e(int i10);

        @NonNull
        public abstract a f(@NonNull w2 w2Var);

        @NonNull
        public abstract a g(@NonNull String str);

        @NonNull
        public abstract a h(@NonNull Size size);
    }

    n1() {
    }

    @NonNull
    public static a c() {
        return new d.b().i(n.f3023a).e(1).c(2130708361);
    }

    @NonNull
    public MediaFormat a() {
        Size i10 = i();
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(getMimeType(), i10.getWidth(), i10.getHeight());
        createVideoFormat.setInteger("color-format", e());
        createVideoFormat.setInteger("bitrate", d());
        createVideoFormat.setInteger("frame-rate", f());
        createVideoFormat.setInteger("i-frame-interval", g());
        if (h() != n.f3023a) {
            createVideoFormat.setInteger(Scopes.PROFILE, h());
        }
        return createVideoFormat;
    }

    @NonNull
    public abstract w2 b();

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract int g();

    @NonNull
    public abstract String getMimeType();

    public abstract int h();

    @NonNull
    public abstract Size i();
}
