package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.n2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

@RequiresApi
public final class a3 {

    /* renamed from: a  reason: collision with root package name */
    private final String f2240a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, b> f2241b = new LinkedHashMap();

    private interface a {
        boolean a(b bVar);
    }

    private static final class b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final n2 f2242a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final c3<?> f2243b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f2244c = false;

        /* renamed from: d  reason: collision with root package name */
        private boolean f2245d = false;

        b(@NonNull n2 n2Var, @NonNull c3<?> c3Var) {
            this.f2242a = n2Var;
            this.f2243b = c3Var;
        }

        /* access modifiers changed from: package-private */
        public boolean a() {
            return this.f2245d;
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return this.f2244c;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public n2 c() {
            return this.f2242a;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public c3<?> d() {
            return this.f2243b;
        }

        /* access modifiers changed from: package-private */
        public void e(boolean z10) {
            this.f2245d = z10;
        }

        /* access modifiers changed from: package-private */
        public void f(boolean z10) {
            this.f2244c = z10;
        }
    }

    public a3(@NonNull String str) {
        this.f2240a = str;
    }

    private b i(@NonNull String str, @NonNull n2 n2Var, @NonNull c3<?> c3Var) {
        b bVar = this.f2241b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(n2Var, c3Var);
        this.f2241b.put(str, bVar2);
        return bVar2;
    }

    private Collection<n2> j(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f2241b.entrySet()) {
            if (aVar == null || aVar.a((b) next.getValue())) {
                arrayList.add(((b) next.getValue()).c());
            }
        }
        return arrayList;
    }

    private Collection<c3<?>> k(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f2241b.entrySet()) {
            if (aVar == null || aVar.a((b) next.getValue())) {
                arrayList.add(((b) next.getValue()).d());
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean m(b bVar) {
        return bVar.a() && bVar.b();
    }

    @NonNull
    public n2.g d() {
        n2.g gVar = new n2.g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f2241b.entrySet()) {
            b bVar = (b) next.getValue();
            if (bVar.a() && bVar.b()) {
                gVar.a(bVar.c());
                arrayList.add((String) next.getKey());
            }
        }
        e2.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f2240a);
        return gVar;
    }

    @NonNull
    public Collection<n2> e() {
        return Collections.unmodifiableCollection(j(new z2()));
    }

    @NonNull
    public n2.g f() {
        n2.g gVar = new n2.g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f2241b.entrySet()) {
            b bVar = (b) next.getValue();
            if (bVar.b()) {
                gVar.a(bVar.c());
                arrayList.add((String) next.getKey());
            }
        }
        e2.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f2240a);
        return gVar;
    }

    @NonNull
    public Collection<n2> g() {
        return Collections.unmodifiableCollection(j(new x2()));
    }

    @NonNull
    public Collection<c3<?>> h() {
        return Collections.unmodifiableCollection(k(new y2()));
    }

    public boolean l(@NonNull String str) {
        if (!this.f2241b.containsKey(str)) {
            return false;
        }
        return this.f2241b.get(str).b();
    }

    public void p(@NonNull String str) {
        this.f2241b.remove(str);
    }

    public void q(@NonNull String str, @NonNull n2 n2Var, @NonNull c3<?> c3Var) {
        i(str, n2Var, c3Var).e(true);
    }

    public void r(@NonNull String str, @NonNull n2 n2Var, @NonNull c3<?> c3Var) {
        i(str, n2Var, c3Var).f(true);
    }

    public void s(@NonNull String str) {
        if (this.f2241b.containsKey(str)) {
            b bVar = this.f2241b.get(str);
            bVar.f(false);
            if (!bVar.a()) {
                this.f2241b.remove(str);
            }
        }
    }

    public void t(@NonNull String str) {
        if (this.f2241b.containsKey(str)) {
            b bVar = this.f2241b.get(str);
            bVar.e(false);
            if (!bVar.b()) {
                this.f2241b.remove(str);
            }
        }
    }

    public void u(@NonNull String str, @NonNull n2 n2Var, @NonNull c3<?> c3Var) {
        if (this.f2241b.containsKey(str)) {
            b bVar = new b(n2Var, c3Var);
            b bVar2 = this.f2241b.get(str);
            bVar.f(bVar2.b());
            bVar.e(bVar2.a());
            this.f2241b.put(str, bVar);
        }
    }
}
