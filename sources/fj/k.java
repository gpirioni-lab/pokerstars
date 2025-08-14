package fj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.l;
import fj.f;
import fj.h;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class k extends j {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f38444a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, m> f38445b;

    class a implements h.a<f.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f38446a;

        a(l lVar) {
            this.f38446a = lVar;
        }

        public void a(@NonNull List<f.b> list) {
            m b10;
            for (f.b next : list) {
                if (next.isClosed() && (b10 = k.this.b(next.name())) != null) {
                    b10.a(this.f38446a, k.this, next);
                }
            }
        }
    }

    class b implements h.a<f.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f38448a;

        b(l lVar) {
            this.f38448a = lVar;
        }

        public void a(@NonNull List<f.a> list) {
            for (f.a next : list) {
                if (next.isClosed()) {
                    m b10 = k.this.b(next.name());
                    if (b10 != null) {
                        b10.a(this.f38448a, k.this, next);
                    } else {
                        a(next.e());
                    }
                }
            }
        }
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, m> f38450a = new HashMap(2);

        /* renamed from: b  reason: collision with root package name */
        private boolean f38451b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f38452c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f38453d;

        c() {
        }

        private void c() {
            if (this.f38453d) {
                throw new IllegalStateException("Builder has been already built");
            }
        }

        /* access modifiers changed from: package-private */
        public void a(@NonNull m mVar) {
            for (String next : mVar.b()) {
                if (!this.f38450a.containsKey(next)) {
                    this.f38450a.put(next, mVar);
                }
            }
        }

        @NonNull
        public j b() {
            c();
            this.f38453d = true;
            if (this.f38450a.size() > 0) {
                return new k(this.f38451b, Collections.unmodifiableMap(this.f38450a));
            }
            return new l();
        }

        /* access modifiers changed from: package-private */
        public boolean d() {
            return this.f38452c;
        }
    }

    k(boolean z10, @NonNull Map<String, m> map) {
        this.f38444a = z10;
        this.f38445b = map;
    }

    public void a(@NonNull l lVar, @NonNull h hVar) {
        int i10;
        if (!this.f38444a) {
            i10 = -1;
        } else {
            i10 = lVar.length();
        }
        hVar.b(i10, new a(lVar));
        hVar.a(i10, new b(lVar));
        hVar.d();
    }

    @Nullable
    public m b(@NonNull String str) {
        return this.f38445b.get(str);
    }
}
