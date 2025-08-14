package g1;

import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.w2;
import androidx.camera.video.internal.encoder.n1;
import androidx.core.util.k;

@RequiresApi
public class j implements k<n1> {

    /* renamed from: a  reason: collision with root package name */
    private final String f11412a;

    /* renamed from: b  reason: collision with root package name */
    private final w2 f11413b;

    /* renamed from: c  reason: collision with root package name */
    private final b1.n1 f11414c;

    /* renamed from: d  reason: collision with root package name */
    private final Size f11415d;

    /* renamed from: e  reason: collision with root package name */
    private final m f11416e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final Range<Integer> f11417f;

    public j(@NonNull String str, @NonNull w2 w2Var, @NonNull b1.n1 n1Var, @NonNull Size size, @NonNull m mVar, @Nullable Range<Integer> range) {
        this.f11412a = str;
        this.f11413b = w2Var;
        this.f11414c = n1Var;
        this.f11415d = size;
        this.f11416e = mVar;
        this.f11417f = range;
    }

    private int b() {
        Range<Integer> d10 = this.f11414c.d();
        int o10 = this.f11416e.o();
        e2.a("VidEncCmcrdrPrflRslvr", String.format("Frame rate from camcorder profile: %dfps. [Requested range: %s, Expected operating range: %s]", new Object[]{Integer.valueOf(o10), d10, this.f11417f}));
        return i.a(d10, o10, this.f11417f);
    }

    @NonNull
    /* renamed from: a */
    public n1 get() {
        int b10 = b();
        e2.a("VidEncCmcrdrPrflRslvr", "Resolved VIDEO frame rate: " + b10 + "fps");
        Range<Integer> c10 = this.f11414c.c();
        e2.a("VidEncCmcrdrPrflRslvr", "Using resolved VIDEO bitrate from CamcorderProfile");
        return n1.c().g(this.f11412a).f(this.f11413b).h(this.f11415d).b(i.d(this.f11416e.k(), b10, this.f11416e.o(), this.f11415d.getWidth(), this.f11416e.p(), this.f11415d.getHeight(), this.f11416e.n(), c10)).d(b10).a();
    }
}
