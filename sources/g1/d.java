package g1;

import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.w2;
import androidx.camera.video.internal.encoder.a;
import androidx.core.util.k;
import com.google.android.exoplayer2.audio.OpusUtil;
import d1.h;

@RequiresApi
public final class d implements k<a> {

    /* renamed from: a  reason: collision with root package name */
    private final String f11398a;

    /* renamed from: b  reason: collision with root package name */
    private final int f11399b;

    /* renamed from: c  reason: collision with root package name */
    private final b1.a f11400c;

    /* renamed from: d  reason: collision with root package name */
    private final h.g f11401d;

    /* renamed from: e  reason: collision with root package name */
    private final w2 f11402e;

    public d(@NonNull String str, int i10, @NonNull w2 w2Var, @NonNull b1.a aVar, @NonNull h.g gVar) {
        this.f11398a = str;
        this.f11399b = i10;
        this.f11402e = w2Var;
        this.f11400c = aVar;
        this.f11401d = gVar;
    }

    @NonNull
    /* renamed from: a */
    public a get() {
        Range<Integer> b10 = this.f11400c.b();
        e2.a("AudioEncCfgDefaultRslvr", "Using fallback AUDIO bitrate");
        return a.c().f(this.f11398a).g(this.f11399b).e(this.f11402e).d(this.f11401d.d()).h(this.f11401d.e()).c(b.h(156000, this.f11401d.d(), 2, this.f11401d.e(), OpusUtil.SAMPLE_RATE, b10)).b();
    }
}
