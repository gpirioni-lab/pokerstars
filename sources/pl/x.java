package pl;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.t;
import kotlin.reflect.f;
import org.jetbrains.annotations.NotNull;
import wl.d;

public final class x {

    /* synthetic */ class a extends o implements Function1<nm.b, nm.b> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f45552a = new a();

        a() {
            super(1);
        }

        @NotNull
        public final String getName() {
            return "getOuterClassId";
        }

        @NotNull
        public final f getOwner() {
            return n0.b(nm.b.class);
        }

        @NotNull
        public final String getSignature() {
            return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
        }

        /* renamed from: j */
        public final nm.b invoke(@NotNull nm.b bVar) {
            return bVar.g();
        }
    }

    static final class b extends t implements Function1<nm.b, Integer> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f45553l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Integer invoke(@NotNull nm.b bVar) {
            return 0;
        }
    }

    public static final e a(@NotNull h0 h0Var, @NotNull nm.b bVar) {
        h b10 = b(h0Var, bVar);
        if (b10 instanceof e) {
            return (e) b10;
        }
        return null;
    }

    public static final h b(@NotNull h0 h0Var, @NotNull nm.b bVar) {
        h hVar;
        h0 a10 = pm.o.a(h0Var);
        if (a10 == null) {
            q0 A = h0Var.A(bVar.h());
            List<nm.f> f10 = bVar.i().f();
            hVar = A.m().e((nm.f) z.h0(f10), d.FROM_DESERIALIZATION);
            if (hVar == null) {
                return null;
            }
            for (nm.f next : f10.subList(1, f10.size())) {
                if (!(hVar instanceof e)) {
                    return null;
                }
                h e10 = ((e) hVar).R().e(next, d.FROM_DESERIALIZATION);
                if (e10 instanceof e) {
                    hVar = (e) e10;
                    continue;
                } else {
                    hVar = null;
                    continue;
                }
                if (hVar == null) {
                    return null;
                }
            }
        } else {
            q0 A2 = a10.A(bVar.h());
            List<nm.f> f11 = bVar.i().f();
            h e11 = A2.m().e((nm.f) z.h0(f11), d.FROM_DESERIALIZATION);
            if (e11 != null) {
                Iterator<nm.f> it = f11.subList(1, f11.size()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    nm.f next2 = it.next();
                    if (e11 instanceof e) {
                        h e12 = ((e) e11).R().e(next2, d.FROM_DESERIALIZATION);
                        if (e12 instanceof e) {
                            e11 = (e) e12;
                            continue;
                        } else {
                            e11 = null;
                            continue;
                        }
                        if (e11 == null) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            e11 = null;
            if (e11 != null) {
                return e11;
            }
            q0 A3 = h0Var.A(bVar.h());
            List<nm.f> f12 = bVar.i().f();
            h e13 = A3.m().e((nm.f) z.h0(f12), d.FROM_DESERIALIZATION);
            if (e13 == null) {
                return null;
            }
            for (nm.f next3 : f12.subList(1, f12.size())) {
                if (!(hVar instanceof e)) {
                    return null;
                }
                h e14 = ((e) hVar).R().e(next3, d.FROM_DESERIALIZATION);
                if (e14 instanceof e) {
                    e13 = (e) e14;
                    continue;
                } else {
                    e13 = null;
                    continue;
                }
                if (e13 == null) {
                    return null;
                }
            }
        }
        return hVar;
    }

    @NotNull
    public static final e c(@NotNull h0 h0Var, @NotNull nm.b bVar, @NotNull k0 k0Var) {
        e a10 = a(h0Var, bVar);
        if (a10 != null) {
            return a10;
        }
        return k0Var.d(bVar, q.I(q.B(o.i(bVar, a.f45552a), b.f45553l)));
    }

    public static final e1 d(@NotNull h0 h0Var, @NotNull nm.b bVar) {
        h b10 = b(h0Var, bVar);
        if (b10 instanceof e1) {
            return (e1) b10;
        }
        return null;
    }
}
