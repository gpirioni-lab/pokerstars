package androidx.camera.video.internal.encoder;

import android.media.MediaCodecInfo;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Objects;

@RequiresApi
public class p1 extends f1 implements o1 {

    /* renamed from: c  reason: collision with root package name */
    private final MediaCodecInfo.VideoCapabilities f3032c;

    p1(@NonNull MediaCodecInfo mediaCodecInfo, @NonNull String str) throws j1 {
        super(mediaCodecInfo, str);
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.f2994b.getVideoCapabilities();
        Objects.requireNonNull(videoCapabilities);
        MediaCodecInfo.VideoCapabilities videoCapabilities2 = videoCapabilities;
        this.f3032c = videoCapabilities;
    }

    @NonNull
    public static p1 h(@NonNull n1 n1Var) throws j1 {
        return new p1(f1.g(n1Var), n1Var.getMimeType());
    }

    @NonNull
    private static IllegalArgumentException i(@NonNull Throwable th2) {
        if (th2 instanceof IllegalArgumentException) {
            return (IllegalArgumentException) th2;
        }
        return new IllegalArgumentException(th2);
    }

    @NonNull
    public Range<Integer> a(int i10) {
        try {
            return this.f3032c.getSupportedWidthsFor(i10);
        } catch (Throwable th2) {
            throw i(th2);
        }
    }

    public int b() {
        return this.f3032c.getHeightAlignment();
    }

    public int c() {
        return this.f3032c.getWidthAlignment();
    }

    @NonNull
    public Range<Integer> d(int i10) {
        try {
            return this.f3032c.getSupportedHeightsFor(i10);
        } catch (Throwable th2) {
            throw i(th2);
        }
    }

    @NonNull
    public Range<Integer> e() {
        return this.f3032c.getSupportedWidths();
    }

    @NonNull
    public Range<Integer> f() {
        return this.f3032c.getSupportedHeights();
    }
}
