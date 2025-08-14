package g1;

import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.w2;
import androidx.camera.video.internal.encoder.n1;

@RequiresApi
public class k implements androidx.core.util.k<n1> {

    /* renamed from: f  reason: collision with root package name */
    private static final Size f11418f = new Size(1280, 720);

    /* renamed from: g  reason: collision with root package name */
    private static final Range<Integer> f11419g = new Range<>(1, 60);

    /* renamed from: a  reason: collision with root package name */
    private final String f11420a;

    /* renamed from: b  reason: collision with root package name */
    private final w2 f11421b;

    /* renamed from: c  reason: collision with root package name */
    private final b1.n1 f11422c;

    /* renamed from: d  reason: collision with root package name */
    private final Size f11423d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final Range<Integer> f11424e;

    public k(@NonNull String str, @NonNull w2 w2Var, @NonNull b1.n1 n1Var, @NonNull Size size, @Nullable Range<Integer> range) {
        this.f11420a = str;
        this.f11421b = w2Var;
        this.f11422c = n1Var;
        this.f11423d = size;
        this.f11424e = range;
    }

    private int b() {
        int i10;
        Range<Integer> d10 = this.f11422c.d();
        if (!b1.n1.f7879a.equals(d10)) {
            i10 = f11419g.clamp(d10.getUpper()).intValue();
        } else {
            i10 = 30;
        }
        e2.a("VidEncCfgDefaultRslvr", String.format("Frame rate default: %dfps. [Requested range: %s, Expected operating range: %s]", new Object[]{Integer.valueOf(i10), d10, this.f11424e}));
        return i.a(d10, i10, this.f11424e);
    }

    @NonNull
    /* renamed from: a */
    public n1 get() {
        int b10 = b();
        e2.a("VidEncCfgDefaultRslvr", "Resolved VIDEO frame rate: " + b10 + "fps");
        Range<Integer> c10 = this.f11422c.c();
        e2.a("VidEncCfgDefaultRslvr", "Using fallback VIDEO bitrate");
        int width = this.f11423d.getWidth();
        Size size = f11418f;
        return n1.c().g(this.f11420a).f(this.f11421b).h(this.f11423d).b(i.d(14000000, b10, 30, width, size.getWidth(), this.f11423d.getHeight(), size.getHeight(), c10)).d(b10).a();
    }
}
