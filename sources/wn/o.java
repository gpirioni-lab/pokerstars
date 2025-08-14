package wn;

import bl.a;
import bo.d;
import bo.f;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.internal.n1;
import kotlinx.serialization.internal.w1;
import org.jetbrains.annotations.NotNull;
import sk.i;
import sk.x;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u001a\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u001a\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u001a-\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00052\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001aI\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\b\b\u0000\u0010\u000f*\u00020\u0003*\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\f*\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ljava/lang/reflect/Type;", "type", "Lwn/c;", "", "e", "Lbo/d;", "d", "h", "", "failOnMissingTypeArgSerializer", "f", "(Lbo/d;Ljava/lang/reflect/Type;Z)Lwn/c;", "Ljava/lang/Class;", "i", "(Lbo/d;Ljava/lang/Class;Z)Lwn/c;", "T", "jClass", "", "typeArgumentsSerializers", "c", "(Lbo/d;Ljava/lang/Class;Ljava/util/List;)Lwn/c;", "Ljava/lang/reflect/GenericArrayType;", "a", "(Lbo/d;Ljava/lang/reflect/GenericArrayType;Z)Lwn/c;", "b", "(Ljava/lang/reflect/Type;)Ljava/lang/Class;", "kotlinx-serialization-core"}, k = 5, mv = {1, 7, 1}, xs = "kotlinx/serialization/SerializersKt")
final /* synthetic */ class o {
    private static final c<Object> a(d dVar, GenericArrayType genericArrayType, boolean z10) {
        c<Object> cVar;
        kotlin.reflect.d dVar2;
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (genericComponentType instanceof WildcardType) {
            genericComponentType = (Type) m.E(((WildcardType) genericComponentType).getUpperBounds());
        }
        if (z10) {
            cVar = n.b(dVar, genericComponentType);
        } else {
            cVar = n.e(dVar, genericComponentType);
            if (cVar == null) {
                return null;
            }
        }
        if (genericComponentType instanceof ParameterizedType) {
            dVar2 = a.e((Class) ((ParameterizedType) genericComponentType).getRawType());
        } else if (genericComponentType instanceof kotlin.reflect.d) {
            dVar2 = (kotlin.reflect.d) genericComponentType;
        } else {
            throw new IllegalStateException("unsupported type in GenericArray: " + n0.b(genericComponentType.getClass()));
        }
        return xn.a.a(dVar2, cVar);
    }

    private static final Class<?> b(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return b(((ParameterizedType) type).getRawType());
        }
        if (type instanceof WildcardType) {
            return b((Type) m.E(((WildcardType) type).getUpperBounds()));
        }
        if (type instanceof GenericArrayType) {
            return b(((GenericArrayType) type).getGenericComponentType());
        }
        throw new IllegalArgumentException("typeToken should be an instance of Class<?>, GenericArray, ParametrizedType or WildcardType, but actual type is " + type + ' ' + n0.b(type.getClass()));
    }

    private static final <T> c<T> c(d dVar, Class<T> cls, List<? extends c<Object>> list) {
        c[] cVarArr = (c[]) list.toArray(new c[0]);
        c<T> c10 = n1.c(cls, (c[]) Arrays.copyOf(cVarArr, cVarArr.length));
        if (c10 != null) {
            return c10;
        }
        kotlin.reflect.d<T> e10 = a.e(cls);
        c<T> b10 = w1.b(e10);
        if (b10 == null) {
            return dVar.b(e10, list);
        }
        return b10;
    }

    @NotNull
    public static final c<Object> d(@NotNull d dVar, @NotNull Type type) {
        c<Object> f10 = f(dVar, type, true);
        if (f10 != null) {
            return f10;
        }
        n1.n(b(type));
        throw new i();
    }

    @NotNull
    public static final c<Object> e(@NotNull Type type) {
        return n.b(f.a(), type);
    }

    private static final c<Object> f(d dVar, Type type, boolean z10) {
        ArrayList<c> arrayList;
        if (type instanceof GenericArrayType) {
            return a(dVar, (GenericArrayType) type, z10);
        }
        if (type instanceof Class) {
            return i(dVar, (Class) type, z10);
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (z10) {
                arrayList = new ArrayList<>(actualTypeArguments.length);
                for (Type b10 : actualTypeArguments) {
                    arrayList.add(n.b(dVar, b10));
                }
            } else {
                arrayList = new ArrayList<>(actualTypeArguments.length);
                for (Type e10 : actualTypeArguments) {
                    c<Object> e11 = n.e(dVar, e10);
                    if (e11 == null) {
                        return null;
                    }
                    arrayList.add(e11);
                }
            }
            if (Set.class.isAssignableFrom(cls)) {
                return xn.a.m((c) arrayList.get(0));
            }
            if (List.class.isAssignableFrom(cls) || Collection.class.isAssignableFrom(cls)) {
                return xn.a.h((c) arrayList.get(0));
            }
            if (Map.class.isAssignableFrom(cls)) {
                return xn.a.k((c) arrayList.get(0), (c) arrayList.get(1));
            }
            if (Map.Entry.class.isAssignableFrom(cls)) {
                return xn.a.j((c) arrayList.get(0), (c) arrayList.get(1));
            }
            if (Pair.class.isAssignableFrom(cls)) {
                return xn.a.l((c) arrayList.get(0), (c) arrayList.get(1));
            }
            if (x.class.isAssignableFrom(cls)) {
                return xn.a.o((c) arrayList.get(0), (c) arrayList.get(1), (c) arrayList.get(2));
            }
            ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
            for (c add : arrayList) {
                arrayList2.add(add);
            }
            return c(dVar, cls, arrayList2);
        } else if (type instanceof WildcardType) {
            return g(dVar, (Type) m.E(((WildcardType) type).getUpperBounds()), false, 2, (Object) null);
        } else {
            throw new IllegalArgumentException("typeToken should be an instance of Class<?>, GenericArray, ParametrizedType or WildcardType, but actual type is " + type + ' ' + n0.b(type.getClass()));
        }
    }

    static /* synthetic */ c g(d dVar, Type type, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return f(dVar, type, z10);
    }

    public static final c<Object> h(@NotNull d dVar, @NotNull Type type) {
        return f(dVar, type, false);
    }

    private static final c<Object> i(d dVar, Class<?> cls, boolean z10) {
        c<Object> cVar;
        if (!cls.isArray() || cls.getComponentType().isPrimitive()) {
            return c(dVar, cls, r.j());
        }
        Class<?> componentType = cls.getComponentType();
        if (z10) {
            cVar = n.b(dVar, componentType);
        } else {
            cVar = n.e(dVar, componentType);
            if (cVar == null) {
                return null;
            }
        }
        return xn.a.a(a.e(componentType), cVar);
    }
}
