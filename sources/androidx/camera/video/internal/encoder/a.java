package androidx.camera.video.internal.encoder;

import android.media.MediaFormat;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.w2;
import androidx.camera.video.internal.encoder.c;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.common.Scopes;
import com.google.auto.value.AutoValue;
import java.util.Objects;

@RequiresApi
@AutoValue
public abstract class a implements n {

    @AutoValue.Builder
    /* renamed from: androidx.camera.video.internal.encoder.a$a  reason: collision with other inner class name */
    public static abstract class C0026a {
        C0026a() {
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract a a();

        @NonNull
        public a b() {
            a a10 = a();
            if (!Objects.equals(a10.getMimeType(), MimeTypes.AUDIO_AAC) || a10.f() != n.f3023a) {
                return a10;
            }
            throw new IllegalArgumentException("Encoder mime set to AAC, but no AAC profile was provided.");
        }

        @NonNull
        public abstract C0026a c(int i10);

        @NonNull
        public abstract C0026a d(int i10);

        @NonNull
        public abstract C0026a e(@NonNull w2 w2Var);

        @NonNull
        public abstract C0026a f(@NonNull String str);

        @NonNull
        public abstract C0026a g(int i10);

        @NonNull
        public abstract C0026a h(int i10);
    }

    a() {
    }

    @NonNull
    public static C0026a c() {
        return new c.b().g(n.f3023a);
    }

    @NonNull
    public MediaFormat a() {
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat(getMimeType(), g(), e());
        createAudioFormat.setInteger("bitrate", d());
        if (f() != n.f3023a) {
            if (getMimeType().equals(MimeTypes.AUDIO_AAC)) {
                createAudioFormat.setInteger("aac-profile", f());
            } else {
                createAudioFormat.setInteger(Scopes.PROFILE, f());
            }
        }
        return createAudioFormat;
    }

    @NonNull
    public abstract w2 b();

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract int g();

    @NonNull
    public abstract String getMimeType();
}
