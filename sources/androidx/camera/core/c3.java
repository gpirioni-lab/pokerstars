package androidx.camera.core;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.o1;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RequiresApi
final class c3 implements o1 {

    /* renamed from: a  reason: collision with root package name */
    final Object f2171a = new Object();

    /* renamed from: b  reason: collision with root package name */
    final SparseArray<c.a<v1>> f2172b = new SparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    private final SparseArray<ListenableFuture<v1>> f2173c = new SparseArray<>();

    /* renamed from: d  reason: collision with root package name */
    private final List<v1> f2174d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final List<Integer> f2175e;

    /* renamed from: f  reason: collision with root package name */
    private String f2176f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f2177g = false;

    class a implements c.C0032c<v1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f2178a;

        a(int i10) {
            this.f2178a = i10;
        }

        public Object a(@NonNull c.a<v1> aVar) {
            synchronized (c3.this.f2171a) {
                c3.this.f2172b.put(this.f2178a, aVar);
            }
            return "getImageProxy(id: " + this.f2178a + ")";
        }
    }

    c3(List<Integer> list, String str) {
        this.f2175e = list;
        this.f2176f = str;
        f();
    }

    private void f() {
        synchronized (this.f2171a) {
            for (Integer intValue : this.f2175e) {
                int intValue2 = intValue.intValue();
                this.f2173c.put(intValue2, c.a(new a(intValue2)));
            }
        }
    }

    @NonNull
    public List<Integer> a() {
        return Collections.unmodifiableList(this.f2175e);
    }

    @NonNull
    public ListenableFuture<v1> b(int i10) {
        ListenableFuture<v1> listenableFuture;
        synchronized (this.f2171a) {
            if (!this.f2177g) {
                listenableFuture = this.f2173c.get(i10);
                if (listenableFuture == null) {
                    throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + i10);
                }
            } else {
                throw new IllegalStateException("ImageProxyBundle already closed.");
            }
        }
        return listenableFuture;
    }

    /* access modifiers changed from: package-private */
    public void c(v1 v1Var) {
        synchronized (this.f2171a) {
            if (!this.f2177g) {
                Integer num = (Integer) v1Var.G0().b().c(this.f2176f);
                if (num != null) {
                    c.a aVar = this.f2172b.get(num.intValue());
                    if (aVar != null) {
                        this.f2174d.add(v1Var);
                        aVar.c(v1Var);
                        return;
                    }
                    throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + num);
                }
                throw new IllegalArgumentException("CaptureId is null.");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void d() {
        synchronized (this.f2171a) {
            if (!this.f2177g) {
                for (v1 close : this.f2174d) {
                    close.close();
                }
                this.f2174d.clear();
                this.f2173c.clear();
                this.f2172b.clear();
                this.f2177g = true;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void e() {
        synchronized (this.f2171a) {
            if (!this.f2177g) {
                for (v1 close : this.f2174d) {
                    close.close();
                }
                this.f2174d.clear();
                this.f2173c.clear();
                this.f2172b.clear();
                f();
            }
        }
    }
}
