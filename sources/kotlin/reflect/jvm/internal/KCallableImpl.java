package kotlin.reflect.jvm.internal;

import il.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import jl.b;
import kl.e;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.c;
import kotlin.reflect.jvm.internal.z;
import kotlin.reflect.k;
import kotlin.reflect.p;
import kotlin.reflect.q;
import kotlin.reflect.s;
import org.jetbrains.annotations.NotNull;
import pl.e0;

public abstract class KCallableImpl<R> implements c<R>, w {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final z.a<List<Annotation>> f42557a = z.d(new KCallableImpl$_annotations$1(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final z.a<ArrayList<k>> f42558b = z.d(new KCallableImpl$_parameters$1(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final z.a<u> f42559c = z.d(new KCallableImpl$_returnType$1(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final z.a<List<v>> f42560d = z.d(new KCallableImpl$_typeParameters$1(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final z.a<Object[]> f42561e = z.d(new KCallableImpl$_absentArguments$1(this));

    private final R r(Map<k, ? extends Object> map) {
        Object obj;
        List<k> parameters = getParameters();
        ArrayList arrayList = new ArrayList(s.u(parameters, 10));
        for (k kVar : parameters) {
            if (map.containsKey(kVar)) {
                obj = map.get(kVar);
                if (obj == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + kVar + ')');
                }
            } else if (kVar.o()) {
                obj = null;
            } else if (kVar.b()) {
                obj = t(kVar.getType());
            } else {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kVar);
            }
            arrayList.add(obj);
        }
        e<?> z10 = z();
        if (z10 != null) {
            try {
                return z10.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e10) {
                throw new a(e10);
            }
        } else {
            throw new x("This callable does not support a default call: " + A());
        }
    }

    /* access modifiers changed from: private */
    public final Object t(p pVar) {
        Class<?> b10 = bl.a.b(b.b(pVar));
        if (b10.isArray()) {
            return Array.newInstance(b10.getComponentType(), 0);
        }
        throw new x("Cannot instantiate the default empty array of type " + b10.getSimpleName() + ", because it is not an array type");
    }

    /* access modifiers changed from: private */
    public final Type v() {
        ParameterizedType parameterizedType;
        Type type;
        WildcardType wildcardType;
        Type[] lowerBounds;
        if (!isSuspend()) {
            return null;
        }
        Object v02 = z.v0(x().b());
        if (v02 instanceof ParameterizedType) {
            parameterizedType = (ParameterizedType) v02;
        } else {
            parameterizedType = null;
        }
        if (parameterizedType != null) {
            type = parameterizedType.getRawType();
        } else {
            type = null;
        }
        if (!Intrinsics.a(type, d.class)) {
            return null;
        }
        Object g02 = m.g0(parameterizedType.getActualTypeArguments());
        if (g02 instanceof WildcardType) {
            wildcardType = (WildcardType) g02;
        } else {
            wildcardType = null;
        }
        if (wildcardType == null || (lowerBounds = wildcardType.getLowerBounds()) == null) {
            return null;
        }
        return (Type) m.E(lowerBounds);
    }

    private final Object[] w() {
        return (Object[]) this.f42561e.invoke().clone();
    }

    @NotNull
    public abstract pl.b A();

    /* access modifiers changed from: protected */
    public final boolean B() {
        return Intrinsics.a(getName(), "<init>") && y().j().isAnnotation();
    }

    public abstract boolean C();

    public R call(@NotNull Object... objArr) {
        try {
            return x().call(objArr);
        } catch (IllegalAccessException e10) {
            throw new a(e10);
        }
    }

    public R callBy(@NotNull Map<k, ? extends Object> map) {
        return B() ? r(map) : s(map, (d<?>) null);
    }

    @NotNull
    public List<Annotation> getAnnotations() {
        return this.f42557a.invoke();
    }

    @NotNull
    public List<k> getParameters() {
        return this.f42558b.invoke();
    }

    @NotNull
    public p getReturnType() {
        return this.f42559c.invoke();
    }

    @NotNull
    public List<q> getTypeParameters() {
        return this.f42560d.invoke();
    }

    public s getVisibility() {
        return g0.q(A().getVisibility());
    }

    public boolean isAbstract() {
        return A().q() == e0.ABSTRACT;
    }

    public boolean isFinal() {
        return A().q() == e0.FINAL;
    }

    public boolean isOpen() {
        return A().q() == e0.OPEN;
    }

    public final R s(@NotNull Map<k, ? extends Object> map, d<?> dVar) {
        List<k> parameters = getParameters();
        boolean z10 = false;
        if (parameters.isEmpty()) {
            try {
                return x().call(isSuspend() ? new d[]{dVar} : new d[0]);
            } catch (IllegalAccessException e10) {
                throw new a(e10);
            }
        } else {
            int size = parameters.size() + (isSuspend() ? 1 : 0);
            Object[] w10 = w();
            if (isSuspend()) {
                w10[parameters.size()] = dVar;
            }
            int i10 = 0;
            for (k next : parameters) {
                if (map.containsKey(next)) {
                    w10[next.getIndex()] = map.get(next);
                } else if (next.o()) {
                    int i11 = (i10 / 32) + size;
                    w10[i11] = Integer.valueOf(((Integer) w10[i11]).intValue() | (1 << (i10 % 32)));
                    z10 = true;
                } else if (!next.b()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + next);
                }
                if (next.getKind() == k.a.VALUE) {
                    i10++;
                }
            }
            if (!z10) {
                try {
                    return x().call(Arrays.copyOf(w10, size));
                } catch (IllegalAccessException e11) {
                    throw new a(e11);
                }
            } else {
                e<?> z11 = z();
                if (z11 != null) {
                    try {
                        return z11.call(w10);
                    } catch (IllegalAccessException e12) {
                        throw new a(e12);
                    }
                } else {
                    throw new x("This callable does not support a default call: " + A());
                }
            }
        }
    }

    @NotNull
    public abstract e<?> x();

    @NotNull
    public abstract o y();

    public abstract e<?> z();
}
