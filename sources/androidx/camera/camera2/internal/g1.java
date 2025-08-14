package androidx.camera.camera2.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.u0;
import q0.m;

@RequiresApi
public final class g1 implements d3 {

    /* renamed from: b  reason: collision with root package name */
    final y1 f1803b;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1804a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                androidx.camera.core.impl.d3$b[] r0 = androidx.camera.core.impl.d3.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f1804a = r0
                androidx.camera.core.impl.d3$b r1 = androidx.camera.core.impl.d3.b.IMAGE_CAPTURE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f1804a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.impl.d3$b r1 = androidx.camera.core.impl.d3.b.PREVIEW     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f1804a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.core.impl.d3$b r1 = androidx.camera.core.impl.d3.b.IMAGE_ANALYSIS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f1804a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.core.impl.d3$b r1 = androidx.camera.core.impl.d3.b.VIDEO_CAPTURE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.g1.a.<clinit>():void");
        }
    }

    public g1(@NonNull Context context) {
        this.f1803b = y1.b(context);
    }

    @NonNull
    public u0 a(@NonNull d3.b bVar, int i10) {
        Object obj;
        int i11;
        a2 L = a2.L();
        n2.b bVar2 = new n2.b();
        int[] iArr = a.f1804a;
        int i12 = iArr[bVar.ordinal()];
        int i13 = 5;
        if (i12 == 1) {
            if (i10 == 2) {
                i11 = 5;
            } else {
                i11 = 1;
            }
            bVar2.t(i11);
        } else if (i12 == 2 || i12 == 3) {
            bVar2.t(1);
        } else if (i12 == 4) {
            bVar2.t(3);
        }
        d3.b bVar3 = d3.b.PREVIEW;
        if (bVar == bVar3) {
            m.a(bVar2);
        }
        L.o(c3.f2272n, bVar2.m());
        L.o(c3.f2274p, f1.f1727a);
        q0.a aVar = new q0.a();
        int i14 = iArr[bVar.ordinal()];
        if (i14 == 1) {
            if (i10 != 2) {
                i13 = 2;
            }
            aVar.q(i13);
        } else if (i14 == 2 || i14 == 3) {
            aVar.q(1);
        } else if (i14 == 4) {
            aVar.q(3);
        }
        L.o(c3.f2273o, aVar.h());
        u0.a<q0.b> aVar2 = c3.f2275q;
        if (bVar == d3.b.IMAGE_CAPTURE) {
            obj = h2.f1811c;
        } else {
            obj = l0.f1873a;
        }
        L.o(aVar2, obj);
        if (bVar == bVar3) {
            L.o(n1.f2333l, this.f1803b.d());
        }
        L.o(n1.f2329h, Integer.valueOf(this.f1803b.c().getRotation()));
        if (bVar == d3.b.VIDEO_CAPTURE) {
            L.o(c3.f2279u, Boolean.TRUE);
        }
        return f2.J(L);
    }
}
