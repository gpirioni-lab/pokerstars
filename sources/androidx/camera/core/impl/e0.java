package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.n2;
import androidx.camera.core.n;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;
import u0.f;

@RequiresApi
public interface e0 extends n {

    /* renamed from: a  reason: collision with root package name */
    public static final e0 f2288a = new a();

    class a implements e0 {
        a() {
        }

        public void a(@NonNull n2.b bVar) {
        }

        @NonNull
        public ListenableFuture<List<Void>> b(@NonNull List<q0> list, int i10, int i11) {
            return f.h(Collections.emptyList());
        }

        @NonNull
        public Rect c() {
            return new Rect();
        }

        public void d(int i10) {
        }

        @NonNull
        public ListenableFuture<Void> e(boolean z10) {
            return f.h(null);
        }

        @NonNull
        public u0 f() {
            return null;
        }

        public void g(@NonNull u0 u0Var) {
        }

        @NonNull
        public ListenableFuture<Integer> h(int i10) {
            return f.h(0);
        }

        public void i() {
        }
    }

    public static final class b extends Exception {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private p f2289a;

        public b(@NonNull p pVar) {
            this.f2289a = pVar;
        }
    }

    public interface c {
        void a();

        void b(@NonNull List<q0> list);
    }

    void a(@NonNull n2.b bVar);

    @NonNull
    ListenableFuture<List<Void>> b(@NonNull List<q0> list, int i10, int i11);

    @NonNull
    Rect c();

    void d(int i10);

    @NonNull
    u0 f();

    void g(@NonNull u0 u0Var);

    void i();
}
