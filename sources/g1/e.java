package g1;

import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.m;
import androidx.core.util.k;
import b1.a;
import d1.h;

@RequiresApi
public final class e implements k<h.g> {

    /* renamed from: a  reason: collision with root package name */
    private final a f11403a;

    /* renamed from: b  reason: collision with root package name */
    private final m f11404b;

    public e(@NonNull a aVar, @NonNull m mVar) {
        this.f11403a = aVar;
        this.f11404b = mVar;
    }

    @NonNull
    /* renamed from: a */
    public h.g get() {
        int e10 = b.e(this.f11403a);
        int f10 = b.f(this.f11403a);
        int c10 = this.f11403a.c();
        Range<Integer> d10 = this.f11403a.d();
        int c11 = this.f11404b.c();
        if (c10 == -1) {
            e2.a("AudioSrcCmcrdrPrflRslvr", "Resolved AUDIO channel count from CamcorderProfile: " + c11);
            c10 = c11;
        } else {
            e2.a("AudioSrcCmcrdrPrflRslvr", "Media spec AUDIO channel count overrides CamcorderProfile [CamcorderProfile channel count: " + c11 + ", Resolved Channel Count: " + c10 + "]");
        }
        int f11 = this.f11404b.f();
        int i10 = b.i(d10, c10, f10, f11);
        e2.a("AudioSrcCmcrdrPrflRslvr", "Using resolved AUDIO sample rate or nearest supported from CamcorderProfile: " + i10 + "Hz. [CamcorderProfile sample rate: " + f11 + "Hz]");
        return h.g.a().d(e10).c(f10).e(c10).f(i10).b();
    }
}
