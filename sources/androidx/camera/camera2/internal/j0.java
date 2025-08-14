package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.l;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.utils.c;
import androidx.camera.core.impl.w2;
import androidx.camera.core.k0;
import androidx.camera.core.w;
import androidx.camera.core.y3;
import androidx.core.util.i;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import n0.f0;
import n0.j;
import n0.x0;
import p0.g;
import r0.h;

@RequiresApi
public final class j0 implements h0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f1826a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f1827b;

    /* renamed from: c  reason: collision with root package name */
    private final h f1828c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f1829d = new Object();
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private t f1830e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private a<Integer> f1831f = null;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private a<y3> f1832g = null;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private final a<w> f1833h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private List<Pair<n, Executor>> f1834i = null;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    private final j2 f1835j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    private final l f1836k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    private final x0 f1837l;

    static class a<T> extends b0<T> {

        /* renamed from: c  reason: collision with root package name */
        private LiveData<T> f1838c;

        /* renamed from: d  reason: collision with root package name */
        private final T f1839d;

        a(T t10) {
            this.f1839d = t10;
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull LiveData<T> liveData) {
            LiveData<T> liveData2 = this.f1838c;
            if (liveData2 != null) {
                super.c(liveData2);
            }
            this.f1838c = liveData;
            super.b(liveData, new i0(this));
        }

        public T getValue() {
            LiveData<T> liveData = this.f1838c;
            return liveData == null ? this.f1839d : liveData.getValue();
        }
    }

    j0(@NonNull String str, @NonNull x0 x0Var) throws j {
        String str2 = (String) i.g(str);
        this.f1826a = str2;
        this.f1837l = x0Var;
        f0 c10 = x0Var.c(str2);
        this.f1827b = c10;
        this.f1828c = new h(this);
        this.f1835j = g.a(str, c10);
        this.f1836k = new d(str, c10);
        this.f1833h = new a<>(w.a(w.b.CLOSED));
    }

    private void o() {
        p();
    }

    private void p() {
        String str;
        int m10 = m();
        if (m10 == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (m10 == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (m10 == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (m10 == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (m10 != 4) {
            str = "Unknown value: " + m10;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        e2.e("Camera2CameraInfo", "Device Level: " + str);
    }

    @NonNull
    public String a() {
        return this.f1826a;
    }

    public void b(@NonNull Executor executor, @NonNull n nVar) {
        synchronized (this.f1829d) {
            t tVar = this.f1830e;
            if (tVar == null) {
                if (this.f1834i == null) {
                    this.f1834i = new ArrayList();
                }
                this.f1834i.add(new Pair(nVar, executor));
                return;
            }
            tVar.u(executor, nVar);
        }
    }

    @Nullable
    public Integer c() {
        Integer num = (Integer) this.f1827b.a(CameraCharacteristics.LENS_FACING);
        i.g(num);
        int intValue = num.intValue();
        if (intValue == 0) {
            return 0;
        }
        if (intValue != 1) {
            return null;
        }
        return 1;
    }

    @NonNull
    public l d() {
        return this.f1836k;
    }

    @NonNull
    public j2 e() {
        return this.f1835j;
    }

    public void f(@NonNull n nVar) {
        synchronized (this.f1829d) {
            t tVar = this.f1830e;
            if (tVar == null) {
                List<Pair<n, Executor>> list = this.f1834i;
                if (list != null) {
                    Iterator<Pair<n, Executor>> it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next().first == nVar) {
                            it.remove();
                        }
                    }
                    return;
                }
                return;
            }
            tVar.Z(nVar);
        }
    }

    @NonNull
    public k0 g() {
        synchronized (this.f1829d) {
            t tVar = this.f1830e;
            if (tVar == null) {
                k0 e10 = c2.e(this.f1827b);
                return e10;
            }
            k0 f10 = tVar.x().f();
            return f10;
        }
    }

    @NonNull
    public w2 h() {
        Integer num = (Integer) this.f1827b.a(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
        i.g(num);
        if (num.intValue() != 1) {
            return w2.UPTIME;
        }
        return w2.REALTIME;
    }

    @NonNull
    public String i() {
        return m() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    public int j(int i10) {
        int l10 = l();
        int b10 = c.b(i10);
        Integer c10 = c();
        boolean z10 = true;
        if (c10 == null || 1 != c10.intValue()) {
            z10 = false;
        }
        return c.a(b10, l10, z10);
    }

    @NonNull
    public f0 k() {
        return this.f1827b;
    }

    /* access modifiers changed from: package-private */
    public int l() {
        Integer num = (Integer) this.f1827b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        i.g(num);
        return num.intValue();
    }

    /* access modifiers changed from: package-private */
    public int m() {
        Integer num = (Integer) this.f1827b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        i.g(num);
        return num.intValue();
    }

    /* access modifiers changed from: package-private */
    public void n(@NonNull t tVar) {
        synchronized (this.f1829d) {
            this.f1830e = tVar;
            a<y3> aVar = this.f1832g;
            if (aVar != null) {
                aVar.d(tVar.H().d());
            }
            a<Integer> aVar2 = this.f1831f;
            if (aVar2 != null) {
                aVar2.d(this.f1830e.F().f());
            }
            List<Pair<n, Executor>> list = this.f1834i;
            if (list != null) {
                for (Pair next : list) {
                    this.f1830e.u((Executor) next.second, (n) next.first);
                }
                this.f1834i = null;
            }
        }
        o();
    }

    /* access modifiers changed from: package-private */
    public void q(@NonNull LiveData<w> liveData) {
        this.f1833h.d(liveData);
    }
}
