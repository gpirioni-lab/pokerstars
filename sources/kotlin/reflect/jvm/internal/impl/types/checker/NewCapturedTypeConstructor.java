package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.u1;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import sk.m;
import sk.q;

public final class NewCapturedTypeConstructor implements qm.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j1 f42941a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Function0<? extends List<? extends u1>> f42942b;

    /* renamed from: c  reason: collision with root package name */
    private final NewCapturedTypeConstructor f42943c;

    /* renamed from: d  reason: collision with root package name */
    private final f1 f42944d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final m f42945e;

    static final class a extends t implements Function0<List<? extends u1>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ List<u1> f42946l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(List<? extends u1> list) {
            super(0);
            this.f42946l = list;
        }

        @NotNull
        public final List<u1> invoke() {
            return this.f42946l;
        }
    }

    static final class b extends t implements Function0<List<? extends u1>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ List<u1> f42947l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(List<? extends u1> list) {
            super(0);
            this.f42947l = list;
        }

        @NotNull
        public final List<u1> invoke() {
            return this.f42947l;
        }
    }

    static final class c extends t implements Function0<List<? extends u1>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ NewCapturedTypeConstructor f42948l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ g f42949m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(NewCapturedTypeConstructor newCapturedTypeConstructor, g gVar) {
            super(0);
            this.f42948l = newCapturedTypeConstructor;
            this.f42949m = gVar;
        }

        @NotNull
        public final List<u1> invoke() {
            List<u1> c10 = this.f42948l.i();
            g gVar = this.f42949m;
            ArrayList arrayList = new ArrayList(s.u(c10, 10));
            for (u1 P0 : c10) {
                arrayList.add(P0.P0(gVar));
            }
            return arrayList;
        }
    }

    public NewCapturedTypeConstructor(@NotNull j1 j1Var, Function0<? extends List<? extends u1>> function0, NewCapturedTypeConstructor newCapturedTypeConstructor, f1 f1Var) {
        this.f42941a = j1Var;
        this.f42942b = function0;
        this.f42943c = newCapturedTypeConstructor;
        this.f42944d = f1Var;
        this.f42945e = o.b(q.PUBLICATION, new NewCapturedTypeConstructor$_supertypes$2(this));
    }

    private final List<u1> d() {
        return (List) this.f42945e.getValue();
    }

    @NotNull
    /* renamed from: c */
    public List<u1> i() {
        List<u1> d10 = d();
        return d10 == null ? r.j() : d10;
    }

    public final void e(@NotNull List<? extends u1> list) {
        this.f42942b = new b(list);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<NewCapturedTypeConstructor> cls2 = NewCapturedTypeConstructor.class;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.a(cls2, cls)) {
            return false;
        }
        NewCapturedTypeConstructor newCapturedTypeConstructor = (NewCapturedTypeConstructor) obj;
        NewCapturedTypeConstructor newCapturedTypeConstructor2 = this.f42943c;
        if (newCapturedTypeConstructor2 == null) {
            newCapturedTypeConstructor2 = this;
        }
        NewCapturedTypeConstructor newCapturedTypeConstructor3 = newCapturedTypeConstructor.f42943c;
        if (newCapturedTypeConstructor3 != null) {
            newCapturedTypeConstructor = newCapturedTypeConstructor3;
        }
        if (newCapturedTypeConstructor2 == newCapturedTypeConstructor) {
            return true;
        }
        return false;
    }

    @NotNull
    /* renamed from: f */
    public NewCapturedTypeConstructor m(@NotNull g gVar) {
        c cVar;
        j1 m10 = getProjection().m(gVar);
        if (this.f42942b != null) {
            cVar = new c(this, gVar);
        } else {
            cVar = null;
        }
        NewCapturedTypeConstructor newCapturedTypeConstructor = this.f42943c;
        if (newCapturedTypeConstructor == null) {
            newCapturedTypeConstructor = this;
        }
        return new NewCapturedTypeConstructor(m10, cVar, newCapturedTypeConstructor, this.f42944d);
    }

    @NotNull
    public List<f1> getParameters() {
        return r.j();
    }

    @NotNull
    public j1 getProjection() {
        return this.f42941a;
    }

    public int hashCode() {
        NewCapturedTypeConstructor newCapturedTypeConstructor = this.f42943c;
        return newCapturedTypeConstructor != null ? newCapturedTypeConstructor.hashCode() : super.hashCode();
    }

    @NotNull
    public h l() {
        return en.a.i(getProjection().getType());
    }

    public pl.h n() {
        return null;
    }

    public boolean o() {
        return false;
    }

    @NotNull
    public String toString() {
        return "CapturedType(" + getProjection() + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NewCapturedTypeConstructor(j1 j1Var, Function0 function0, NewCapturedTypeConstructor newCapturedTypeConstructor, f1 f1Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j1Var, (i10 & 2) != 0 ? null : function0, (i10 & 4) != 0 ? null : newCapturedTypeConstructor, (i10 & 8) != 0 ? null : f1Var);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NewCapturedTypeConstructor(j1 j1Var, List list, NewCapturedTypeConstructor newCapturedTypeConstructor, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j1Var, list, (i10 & 4) != 0 ? null : newCapturedTypeConstructor);
    }

    public NewCapturedTypeConstructor(@NotNull j1 j1Var, @NotNull List<? extends u1> list, NewCapturedTypeConstructor newCapturedTypeConstructor) {
        this(j1Var, new a(list), newCapturedTypeConstructor, (f1) null, 8, (DefaultConstructorMarker) null);
    }
}
