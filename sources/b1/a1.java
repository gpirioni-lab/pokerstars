package b1;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.l;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.utils.e;
import androidx.camera.core.t;
import androidx.core.util.i;
import b1.v;
import f1.h;
import f1.p;
import f1.q;
import f1.s;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@RequiresApi
public final class a1 {

    /* renamed from: a  reason: collision with root package name */
    private final Map<v, m> f7757a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    private final TreeMap<Size, v> f7758b = new TreeMap<>(new e());

    /* renamed from: c  reason: collision with root package name */
    private final m f7759c;

    /* renamed from: d  reason: collision with root package name */
    private final m f7760d;

    a1(@NonNull h0 h0Var) {
        l d10 = h0Var.d();
        for (v next : v.b()) {
            i.j(next instanceof v.b, "Currently only support ConstantQuality");
            int d11 = ((v.b) next).d();
            if (d10.a(d11) && g(next)) {
                m mVar = (m) i.g(d10.get(d11));
                Size size = new Size(mVar.p(), mVar.n());
                e2.a("VideoCapabilities", "profile = " + mVar);
                this.f7757a.put(next, mVar);
                this.f7758b.put(size, next);
            }
        }
        if (this.f7757a.isEmpty()) {
            e2.c("VideoCapabilities", "No supported CamcorderProfile");
            this.f7760d = null;
            this.f7759c = null;
            return;
        }
        ArrayDeque arrayDeque = new ArrayDeque(this.f7757a.values());
        this.f7759c = (m) arrayDeque.peekFirst();
        this.f7760d = (m) arrayDeque.peekLast();
    }

    private static void a(@NonNull v vVar) {
        boolean a10 = v.a(vVar);
        i.b(a10, "Unknown quality: " + vVar);
    }

    @NonNull
    public static a1 d(@NonNull t tVar) {
        return new a1((h0) tVar);
    }

    private boolean g(@NonNull v vVar) {
        for (Class a10 : Arrays.asList(new Class[]{h.class, p.class, q.class})) {
            s sVar = (s) f1.e.a(a10);
            if (sVar != null && sVar.a(vVar)) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    public m b(@NonNull Size size) {
        v c10 = c(size);
        e2.a("VideoCapabilities", "Using supported quality of " + c10 + " for size " + size);
        if (c10 == v.f7963g) {
            return null;
        }
        m e10 = e(c10);
        if (e10 != null) {
            return e10;
        }
        throw new AssertionError("Camera advertised available quality but did not produce CamcorderProfile for advertised quality.");
    }

    @NonNull
    public v c(@NonNull Size size) {
        Map.Entry<Size, v> ceilingEntry = this.f7758b.ceilingEntry(size);
        if (ceilingEntry != null) {
            return ceilingEntry.getValue();
        }
        Map.Entry<Size, v> floorEntry = this.f7758b.floorEntry(size);
        if (floorEntry != null) {
            return floorEntry.getValue();
        }
        return v.f7963g;
    }

    @Nullable
    public m e(@NonNull v vVar) {
        a(vVar);
        if (vVar == v.f7962f) {
            return this.f7759c;
        }
        if (vVar == v.f7961e) {
            return this.f7760d;
        }
        return this.f7757a.get(vVar);
    }

    @NonNull
    public List<v> f() {
        return new ArrayList(this.f7757a.keySet());
    }
}
