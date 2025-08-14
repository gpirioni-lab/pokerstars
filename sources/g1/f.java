package g1;

import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.core.util.k;
import b1.a;
import d1.h;

@RequiresApi
public final class f implements k<h.g> {

    /* renamed from: a  reason: collision with root package name */
    private final a f11405a;

    public f(@NonNull a aVar) {
        this.f11405a = aVar;
    }

    @NonNull
    /* renamed from: a */
    public h.g get() {
        int i10;
        int e10 = b.e(this.f11405a);
        int f10 = b.f(this.f11405a);
        int c10 = this.f11405a.c();
        if (c10 == -1) {
            c10 = 1;
            e2.a("DefAudioSrcResolver", "Using fallback AUDIO channel count: " + 1);
        } else {
            e2.a("DefAudioSrcResolver", "Using supplied AUDIO channel count: " + c10);
        }
        Range<Integer> d10 = this.f11405a.d();
        if (a.f7753b.equals(d10)) {
            i10 = 44100;
            e2.a("DefAudioSrcResolver", "Using fallback AUDIO sample rate: " + 44100 + "Hz");
        } else {
            i10 = b.i(d10, c10, f10, d10.getUpper().intValue());
            e2.a("DefAudioSrcResolver", "Using AUDIO sample rate resolved from AudioSpec: " + i10 + "Hz");
        }
        return h.g.a().d(e10).c(f10).e(c10).f(i10).b();
    }
}
