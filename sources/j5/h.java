package j5;

import c5.j;
import cl.n;
import j5.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m0;
import on.g;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u001a\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002\"\u0018\u0010\u000b\u001a\u00020\b*\u00020\u00008@X\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lc5/j;", "response", "Lon/f;", "Lokio/g;", "d", "", "contentType", "b", "", "c", "(Lc5/j;)Z", "isMultipart", "apollo-runtime"}, k = 2, mv = {1, 5, 1})
public final class h {

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lon/g;", "Lokio/g;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @f(c = "com.apollographql.apollo3.internal.MultipartKt$multipartBodyFlow$1", f = "multipart.kt", l = {28}, m = "invokeSuspend")
    static final class a extends l implements Function2<g<? super okio.g>, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f11780q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f11781r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ m0<i> f11782s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ j f11783t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(m0<i> m0Var, j jVar, d<? super a> dVar) {
            super(2, dVar);
            this.f11782s = m0Var;
            this.f11783t = jVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f11782s, this.f11783t, dVar);
            aVar.f11781r = obj;
            return aVar;
        }

        public final Object invoke(@NotNull g<? super okio.g> gVar, d<? super Unit> dVar) {
            return ((a) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            g gVar;
            okio.g a10;
            Object f10 = d.f();
            int i10 = this.f11780q;
            if (i10 == 0) {
                u.b(obj);
                g gVar2 = (g) this.f11781r;
                m0<i> m0Var = this.f11782s;
                okio.g a11 = this.f11783t.a();
                String a12 = h.b(c5.f.a(this.f11783t.b(), "Content-Type"));
                if (a12 != null) {
                    m0Var.f39149a = new i(a11, a12);
                    gVar = gVar2;
                } else {
                    throw new h5.a("Expected the Content-Type to have a boundary parameter", (Throwable) null, 2, (DefaultConstructorMarker) null);
                }
            } else if (i10 == 1) {
                gVar = (g) this.f11781r;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            do {
                i.b p10 = ((i) this.f11782s.f39149a).p();
                if (p10 == null) {
                    return Unit.f39065a;
                }
                a10 = p10.a();
                this.f11781r = gVar;
                this.f11780q = 1;
            } while (gVar.emit(a10, this) != f10);
            return f10;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H@"}, d2 = {"Lon/g;", "Lokio/g;", "", "it", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @f(c = "com.apollographql.apollo3.internal.MultipartKt$multipartBodyFlow$2", f = "multipart.kt", l = {}, m = "invokeSuspend")
    static final class b extends l implements n<g<? super okio.g>, Throwable, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f11784q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f11785r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ m0<i> f11786s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(m0<i> m0Var, d<? super b> dVar) {
            super(3, dVar);
            this.f11786s = m0Var;
        }

        public final Object invoke(@NotNull g<? super okio.g> gVar, Throwable th2, d<? super Unit> dVar) {
            b bVar = new b(this.f11786s, dVar);
            bVar.f11785r = gVar;
            return bVar.invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Unit unit;
            Object unused = d.f();
            if (this.f11784q == 0) {
                u.b(obj);
                g gVar = (g) this.f11785r;
                m0<i> m0Var = this.f11786s;
                try {
                    t.a aVar = t.f39789b;
                    i iVar = (i) m0Var.f39149a;
                    if (iVar != null) {
                        iVar.close();
                        unit = Unit.f39065a;
                    } else {
                        unit = null;
                    }
                    t.b(unit);
                } catch (Throwable th2) {
                    t.a aVar2 = t.f39789b;
                    t.b(u.a(th2));
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* access modifiers changed from: private */
    public static final String b(String str) {
        Object obj;
        List N0;
        String str2;
        if (str == null) {
            return null;
        }
        List<String> N02 = s.N0(str, new char[]{';'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(s.u(N02, 10));
        for (String n12 : N02) {
            arrayList.add(s.n1(n12).toString());
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (r.R((String) obj, "boundary=", false, 2, (Object) null)) {
                break;
            }
        }
        String str3 = (String) obj;
        if (str3 == null || (N0 = s.N0(str3, new char[]{'='}, false, 0, 6, (Object) null)) == null || (str2 = (String) z.k0(N0, 1)) == null) {
            return null;
        }
        return s.o1(str2, '\"', '\'');
    }

    public static final boolean c(@NotNull j jVar) {
        String a10 = c5.f.a(jVar.b(), "Content-Type");
        return a10 != null && r.P(a10, "multipart/", true);
    }

    @NotNull
    public static final on.f<okio.g> d(@NotNull j jVar) {
        m0 m0Var = new m0();
        return on.h.F(on.h.z(new a(m0Var, jVar, (d<? super a>) null)), new b(m0Var, (d<? super b>) null));
    }
}
