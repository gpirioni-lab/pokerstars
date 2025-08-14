package kotlin.reflect;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import kotlin.sequences.Sequence;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class v {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39187a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                kotlin.reflect.r[] r0 = kotlin.reflect.r.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.r r1 = kotlin.reflect.r.IN     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                kotlin.reflect.r r1 = kotlin.reflect.r.INVARIANT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                kotlin.reflect.r r1 = kotlin.reflect.r.OUT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f39187a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.v.a.<clinit>():void");
        }
    }

    /* synthetic */ class b extends p implements Function1<Class<?>, Class<?>> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f39188a = new b();

        b() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        /* renamed from: j */
        public final Class<?> invoke(@NotNull Class<?> cls) {
            return cls.getComponentType();
        }
    }

    /* access modifiers changed from: private */
    public static final Type c(p pVar, boolean z10) {
        Class cls;
        int i10;
        e c10 = pVar.c();
        if (c10 instanceof q) {
            return new u((q) c10);
        }
        if (c10 instanceof d) {
            d dVar = (d) c10;
            if (z10) {
                cls = bl.a.c(dVar);
            } else {
                cls = bl.a.b(dVar);
            }
            List<KTypeProjection> e10 = pVar.e();
            if (e10.isEmpty()) {
                return cls;
            }
            if (!cls.isArray()) {
                return e(cls, e10);
            }
            if (cls.getComponentType().isPrimitive()) {
                return cls;
            }
            KTypeProjection kTypeProjection = (KTypeProjection) z.J0(e10);
            if (kTypeProjection != null) {
                r a10 = kTypeProjection.a();
                p b10 = kTypeProjection.b();
                if (a10 == null) {
                    i10 = -1;
                } else {
                    i10 = a.f39187a[a10.ordinal()];
                }
                if (i10 == -1 || i10 == 1) {
                    return cls;
                }
                if (i10 == 2 || i10 == 3) {
                    Type d10 = d(b10, false, 1, (Object) null);
                    if (d10 instanceof Class) {
                        return cls;
                    }
                    return new a(d10);
                }
                throw new r();
            }
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + pVar);
        }
        throw new UnsupportedOperationException("Unsupported type classifier: " + pVar);
    }

    static /* synthetic */ Type d(p pVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return c(pVar, z10);
    }

    private static final Type e(Class<?> cls, List<KTypeProjection> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(s.u(list, 10));
            for (KTypeProjection g10 : list) {
                arrayList.add(g(g10));
            }
            return new t(cls, (Type) null, arrayList);
        } else if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(s.u(list, 10));
            for (KTypeProjection g11 : list) {
                arrayList2.add(g(g11));
            }
            return new t(cls, declaringClass, arrayList2);
        } else {
            int length = cls.getTypeParameters().length;
            Type e10 = e(declaringClass, list.subList(length, list.size()));
            List<KTypeProjection> subList = list.subList(0, length);
            ArrayList arrayList3 = new ArrayList(s.u(subList, 10));
            for (KTypeProjection g12 : subList) {
                arrayList3.add(g(g12));
            }
            return new t(cls, e10, arrayList3);
        }
    }

    @NotNull
    public static final Type f(@NotNull p pVar) {
        Type f10;
        if (!(pVar instanceof s) || (f10 = ((s) pVar).f()) == null) {
            return d(pVar, false, 1, (Object) null);
        }
        return f10;
    }

    private static final Type g(KTypeProjection kTypeProjection) {
        r d10 = kTypeProjection.d();
        if (d10 == null) {
            return w.f39189c.a();
        }
        p c10 = kTypeProjection.c();
        int i10 = a.f39187a[d10.ordinal()];
        if (i10 == 1) {
            return new w((Type) null, c(c10, true));
        }
        if (i10 == 2) {
            return c(c10, true);
        }
        if (i10 == 3) {
            return new w(c(c10, true), (Type) null);
        }
        throw new r();
    }

    /* access modifiers changed from: private */
    public static final String h(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        Sequence i10 = o.i(type, b.f39188a);
        return ((Class) q.z(i10)).getName() + r.H(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, q.n(i10));
    }
}
