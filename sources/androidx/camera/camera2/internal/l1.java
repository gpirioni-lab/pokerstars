package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.m0;
import androidx.camera.core.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import java.util.Objects;

@RequiresApi
class l1 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final m0 f1874a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final d0<w> f1875b;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1876a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.camera.core.impl.j0$a[] r0 = androidx.camera.core.impl.j0.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f1876a = r0
                androidx.camera.core.impl.j0$a r1 = androidx.camera.core.impl.j0.a.PENDING_OPEN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f1876a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.impl.j0$a r1 = androidx.camera.core.impl.j0.a.OPENING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f1876a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.core.impl.j0$a r1 = androidx.camera.core.impl.j0.a.OPEN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f1876a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.core.impl.j0$a r1 = androidx.camera.core.impl.j0.a.CLOSING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f1876a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.camera.core.impl.j0$a r1 = androidx.camera.core.impl.j0.a.RELEASING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f1876a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.camera.core.impl.j0$a r1 = androidx.camera.core.impl.j0.a.CLOSED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f1876a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.camera.core.impl.j0$a r1 = androidx.camera.core.impl.j0.a.RELEASED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.l1.a.<clinit>():void");
        }
    }

    l1(@NonNull m0 m0Var) {
        this.f1874a = m0Var;
        d0<w> d0Var = new d0<>();
        this.f1875b = d0Var;
        d0Var.postValue(w.a(w.b.CLOSED));
    }

    private w b() {
        if (this.f1874a.a()) {
            return w.a(w.b.OPENING);
        }
        return w.a(w.b.PENDING_OPEN);
    }

    @NonNull
    public LiveData<w> a() {
        return this.f1875b;
    }

    public void c(@NonNull j0.a aVar, @Nullable w.a aVar2) {
        w wVar;
        switch (a.f1876a[aVar.ordinal()]) {
            case 1:
                wVar = b();
                break;
            case 2:
                wVar = w.b(w.b.OPENING, aVar2);
                break;
            case 3:
                wVar = w.b(w.b.OPEN, aVar2);
                break;
            case 4:
            case 5:
                wVar = w.b(w.b.CLOSING, aVar2);
                break;
            case 6:
            case 7:
                wVar = w.b(w.b.CLOSED, aVar2);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + aVar);
        }
        e2.a("CameraStateMachine", "New public camera state " + wVar + " from " + aVar + " and " + aVar2);
        if (!Objects.equals(this.f1875b.getValue(), wVar)) {
            e2.a("CameraStateMachine", "Publishing new public camera state " + wVar);
            this.f1875b.postValue(wVar);
        }
    }
}
