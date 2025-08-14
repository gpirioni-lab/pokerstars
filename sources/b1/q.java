package b1;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.video.internal.encoder.n;
import b1.g;
import b1.n1;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.auto.value.AutoValue;
import java.util.Objects;

@RequiresApi
@AutoValue
public abstract class q {

    @AutoValue.Builder
    public static abstract class a {
        a() {
        }

        @NonNull
        public abstract q a();

        @NonNull
        public a b(@NonNull androidx.core.util.a<n1.a> aVar) {
            n1.a f10 = c().f();
            aVar.accept(f10);
            f(f10.a());
            return this;
        }

        /* access modifiers changed from: package-private */
        @SuppressLint({"KotlinPropertyAccess"})
        public abstract n1 c();

        @NonNull
        public abstract a d(@NonNull a aVar);

        @NonNull
        public abstract a e(int i10);

        @NonNull
        public abstract a f(@NonNull n1 n1Var);
    }

    q() {
    }

    @NonNull
    public static a a() {
        return new g.b().e(-1).d(a.a().a()).f(n1.a().a());
    }

    @NonNull
    public static String e(int i10) {
        return i10 != 1 ? MimeTypes.AUDIO_AAC : MimeTypes.AUDIO_VORBIS;
    }

    public static int f(int i10) {
        if (Objects.equals(e(i10), MimeTypes.AUDIO_AAC)) {
            return 2;
        }
        return n.f3023a;
    }

    static int g(int i10) {
        return i10 != 1 ? 0 : 1;
    }

    @NonNull
    public static String h(int i10) {
        return i10 != 1 ? MimeTypes.VIDEO_H264 : MimeTypes.VIDEO_VP8;
    }

    @NonNull
    public abstract a b();

    public abstract int c();

    @NonNull
    public abstract n1 d();

    @NonNull
    public abstract a i();
}
