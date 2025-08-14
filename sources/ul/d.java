package ul;

import cl.c;
import cl.e;
import cl.f;
import cl.h;
import cl.i;
import cl.j;
import cl.k;
import cl.l;
import cl.m;
import cl.n;
import cl.o;
import cl.p;
import cl.q;
import cl.r;
import cl.s;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.sequences.Sequence;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;
import sk.g;
import sk.y;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final List<kotlin.reflect.d<? extends Object>> f46597a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Class<? extends Object>, Class<? extends Object>> f46598b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Map<Class<? extends Object>, Class<? extends Object>> f46599c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Map<Class<? extends g<?>>, Integer> f46600d;

    static final class a extends t implements Function1<ParameterizedType, ParameterizedType> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f46601l = new a();

        a() {
            super(1);
        }

        /* renamed from: a */
        public final ParameterizedType invoke(@NotNull ParameterizedType parameterizedType) {
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType instanceof ParameterizedType) {
                return (ParameterizedType) ownerType;
            }
            return null;
        }
    }

    static final class b extends t implements Function1<ParameterizedType, Sequence<? extends Type>> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f46602l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Sequence<Type> invoke(@NotNull ParameterizedType parameterizedType) {
            return m.u(parameterizedType.getActualTypeArguments());
        }
    }

    static {
        int i10 = 0;
        List<kotlin.reflect.d<? extends Object>> m10 = r.m(n0.b(Boolean.TYPE), n0.b(Byte.TYPE), n0.b(Character.TYPE), n0.b(Double.TYPE), n0.b(Float.TYPE), n0.b(Integer.TYPE), n0.b(Long.TYPE), n0.b(Short.TYPE));
        f46597a = m10;
        ArrayList arrayList = new ArrayList(s.u(m10, 10));
        for (kotlin.reflect.d dVar : m10) {
            arrayList.add(y.a(bl.a.c(dVar), bl.a.d(dVar)));
        }
        f46598b = n0.t(arrayList);
        List<kotlin.reflect.d<? extends Object>> list = f46597a;
        ArrayList arrayList2 = new ArrayList(s.u(list, 10));
        for (kotlin.reflect.d dVar2 : list) {
            arrayList2.add(y.a(bl.a.d(dVar2), bl.a.c(dVar2)));
        }
        f46599c = n0.t(arrayList2);
        List m11 = r.m(Function0.class, Function1.class, Function2.class, n.class, o.class, p.class, q.class, r.class, s.class, cl.t.class, cl.a.class, cl.b.class, c.class, cl.d.class, e.class, f.class, cl.g.class, h.class, i.class, j.class, k.class, l.class, m.class);
        ArrayList arrayList3 = new ArrayList(s.u(m11, 10));
        for (Object next : m11) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            arrayList3.add(y.a((Class) next, Integer.valueOf(i10)));
            i10 = i11;
        }
        f46600d = n0.t(arrayList3);
    }

    @NotNull
    public static final nm.b a(@NotNull Class<?> cls) {
        boolean z10;
        nm.b a10;
        nm.b d10;
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        } else if (!cls.isArray()) {
            if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
                if (cls.getSimpleName().length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    Class<?> declaringClass = cls.getDeclaringClass();
                    if (declaringClass == null || (a10 = a(declaringClass)) == null || (d10 = a10.d(nm.f.m(cls.getSimpleName()))) == null) {
                        return nm.b.m(new nm.c(cls.getName()));
                    }
                    return d10;
                }
            }
            nm.c cVar = new nm.c(cls.getName());
            return new nm.b(cVar.e(), nm.c.k(cVar.g()), true);
        } else {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
    }

    @NotNull
    public static final String b(@NotNull Class<?> cls) {
        if (cls.isPrimitive()) {
            String name = cls.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return "D";
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return "I";
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return "B";
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return "C";
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return "J";
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return "V";
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return "Z";
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return mpsrvConstants.PYRGenderFemale;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return "S";
                    }
                    break;
            }
            throw new IllegalArgumentException("Unsupported primitive type: " + cls);
        } else if (cls.isArray()) {
            return r.K(cls.getName(), '.', '/', false, 4, (Object) null);
        } else {
            return Matrix.MATRIX_TYPE_RANDOM_LT + r.K(cls.getName(), '.', '/', false, 4, (Object) null) + ';';
        }
    }

    @NotNull
    public static final List<Type> c(@NotNull Type type) {
        if (!(type instanceof ParameterizedType)) {
            return r.j();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() == null) {
            return m.r0(parameterizedType.getActualTypeArguments());
        }
        return q.I(q.v(o.i(type, a.f46601l), b.f46602l));
    }

    public static final Class<?> d(@NotNull Class<?> cls) {
        return f46598b.get(cls);
    }

    @NotNull
    public static final ClassLoader e(@NotNull Class<?> cls) {
        ClassLoader classLoader = cls.getClassLoader();
        return classLoader == null ? ClassLoader.getSystemClassLoader() : classLoader;
    }

    public static final Class<?> f(@NotNull Class<?> cls) {
        return f46599c.get(cls);
    }

    public static final boolean g(@NotNull Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
