package kl;

import com.urbanairship.json.matchers.ExactValueMatcher;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import kotlin.reflect.jvm.internal.x;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class c {

    static final class a extends t implements Function0<Integer> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Map<String, Object> f42451l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Map<String, ? extends Object> map) {
            super(0);
            this.f42451l = map;
        }

        @NotNull
        public final Integer invoke() {
            int i10;
            int i11 = 0;
            for (Map.Entry entry : this.f42451l.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof boolean[]) {
                    i10 = Arrays.hashCode((boolean[]) value);
                } else if (value instanceof char[]) {
                    i10 = Arrays.hashCode((char[]) value);
                } else if (value instanceof byte[]) {
                    i10 = Arrays.hashCode((byte[]) value);
                } else if (value instanceof short[]) {
                    i10 = Arrays.hashCode((short[]) value);
                } else if (value instanceof int[]) {
                    i10 = Arrays.hashCode((int[]) value);
                } else if (value instanceof float[]) {
                    i10 = Arrays.hashCode((float[]) value);
                } else if (value instanceof long[]) {
                    i10 = Arrays.hashCode((long[]) value);
                } else if (value instanceof double[]) {
                    i10 = Arrays.hashCode((double[]) value);
                } else if (value instanceof Object[]) {
                    i10 = Arrays.hashCode((Object[]) value);
                } else {
                    i10 = value.hashCode();
                }
                i11 += i10 ^ (str.hashCode() * 127);
            }
            return Integer.valueOf(i11);
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Class<T> f42452l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Map<String, Object> f42453m;

        static final class a extends t implements Function1<Map.Entry<? extends String, ? extends Object>, CharSequence> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f42454l = new a();

            a() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final CharSequence invoke(@NotNull Map.Entry<String, ? extends Object> entry) {
                String str;
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof boolean[]) {
                    str = Arrays.toString((boolean[]) value);
                } else if (value instanceof char[]) {
                    str = Arrays.toString((char[]) value);
                } else if (value instanceof byte[]) {
                    str = Arrays.toString((byte[]) value);
                } else if (value instanceof short[]) {
                    str = Arrays.toString((short[]) value);
                } else if (value instanceof int[]) {
                    str = Arrays.toString((int[]) value);
                } else if (value instanceof float[]) {
                    str = Arrays.toString((float[]) value);
                } else if (value instanceof long[]) {
                    str = Arrays.toString((long[]) value);
                } else if (value instanceof double[]) {
                    str = Arrays.toString((double[]) value);
                } else if (value instanceof Object[]) {
                    str = Arrays.toString((Object[]) value);
                } else {
                    str = value.toString();
                }
                return key + '=' + str;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Class<T> cls, Map<String, ? extends Object> map) {
            super(0);
            this.f42452l = cls;
            this.f42453m = map;
        }

        @NotNull
        public final String invoke() {
            Class<T> cls = this.f42452l;
            Map<String, Object> map = this.f42453m;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('@');
            sb2.append(cls.getCanonicalName());
            Appendable unused = z.p0(map.entrySet(), sb2, ", ", "(", ")", 0, (CharSequence) null, a.f42454l, 48, (Object) null);
            return sb2.toString();
        }
    }

    @NotNull
    public static final <T> T d(@NotNull Class<T> cls, @NotNull Map<String, ? extends Object> map, @NotNull List<Method> list) {
        m a10 = o.a(new a(map));
        m a11 = o.a(new b(cls, map));
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new b(cls, map, a11, a10, list));
    }

    public static /* synthetic */ Object e(Class cls, Map map, List list, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            Set<String> keySet = map.keySet();
            ArrayList arrayList = new ArrayList(s.u(keySet, 10));
            for (String declaredMethod : keySet) {
                arrayList.add(cls.getDeclaredMethod(declaredMethod, new Class[0]));
            }
            list = arrayList;
        }
        return d(cls, map, list);
    }

    private static final <T> boolean f(Class<T> cls, List<Method> list, Map<String, ? extends Object> map, Object obj) {
        Annotation annotation;
        boolean z10;
        boolean z11;
        d a10;
        Class cls2 = null;
        if (obj instanceof Annotation) {
            annotation = (Annotation) obj;
        } else {
            annotation = null;
        }
        if (!(annotation == null || (a10 = bl.a.a(annotation)) == null)) {
            cls2 = bl.a.b(a10);
        }
        if (Intrinsics.a(cls2, cls)) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Method method = (Method) it.next();
                    Object obj2 = map.get(method.getName());
                    Object invoke = method.invoke(obj, new Object[0]);
                    if (obj2 instanceof boolean[]) {
                        z11 = Arrays.equals((boolean[]) obj2, (boolean[]) invoke);
                        continue;
                    } else if (obj2 instanceof char[]) {
                        z11 = Arrays.equals((char[]) obj2, (char[]) invoke);
                        continue;
                    } else if (obj2 instanceof byte[]) {
                        z11 = Arrays.equals((byte[]) obj2, (byte[]) invoke);
                        continue;
                    } else if (obj2 instanceof short[]) {
                        z11 = Arrays.equals((short[]) obj2, (short[]) invoke);
                        continue;
                    } else if (obj2 instanceof int[]) {
                        z11 = Arrays.equals((int[]) obj2, (int[]) invoke);
                        continue;
                    } else if (obj2 instanceof float[]) {
                        z11 = Arrays.equals((float[]) obj2, (float[]) invoke);
                        continue;
                    } else if (obj2 instanceof long[]) {
                        z11 = Arrays.equals((long[]) obj2, (long[]) invoke);
                        continue;
                    } else if (obj2 instanceof double[]) {
                        z11 = Arrays.equals((double[]) obj2, (double[]) invoke);
                        continue;
                    } else if (obj2 instanceof Object[]) {
                        z11 = Arrays.equals((Object[]) obj2, (Object[]) invoke);
                        continue;
                    } else {
                        z11 = Intrinsics.a(obj2, invoke);
                        continue;
                    }
                    if (!z11) {
                        z10 = false;
                        break;
                    }
                }
            }
            z10 = true;
            if (z10) {
                return true;
            }
        }
        return false;
    }

    private static final int g(m<Integer> mVar) {
        return mVar.getValue().intValue();
    }

    private static final String h(m<String> mVar) {
        return mVar.getValue();
    }

    /* access modifiers changed from: private */
    public static final Object i(Class cls, Map map, m mVar, m mVar2, List list, Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        if (name != null) {
            int hashCode = name.hashCode();
            if (hashCode != -1776922004) {
                if (hashCode != 147696667) {
                    if (hashCode == 1444986633 && name.equals("annotationType")) {
                        return cls;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(g(mVar2));
                }
            } else if (name.equals("toString")) {
                return h(mVar);
            }
        }
        if (Intrinsics.a(name, ExactValueMatcher.EQUALS_VALUE_KEY)) {
            boolean z10 = true;
            if (objArr == null || objArr.length != 1) {
                z10 = false;
            }
            if (z10) {
                return Boolean.valueOf(f(cls, list, map, m.g0(objArr)));
            }
        }
        if (map.containsKey(name)) {
            return map.get(name);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Method is not supported: ");
        sb2.append(method);
        sb2.append(" (args: ");
        if (objArr == null) {
            objArr = new Object[0];
        }
        sb2.append(m.r0(objArr));
        sb2.append(')');
        throw new x(sb2.toString());
    }

    /* access modifiers changed from: private */
    public static final Void j(int i10, String str, Class<?> cls) {
        d<?> dVar;
        String str2;
        if (Intrinsics.a(cls, Class.class)) {
            dVar = n0.b(d.class);
        } else if (!cls.isArray() || !Intrinsics.a(cls.getComponentType(), Class.class)) {
            dVar = bl.a.e(cls);
        } else {
            dVar = n0.b(d[].class);
        }
        if (Intrinsics.a(dVar.l(), n0.b(Object[].class).l())) {
            str2 = dVar.l() + '<' + bl.a.e(bl.a.b(dVar).getComponentType()).l() + '>';
        } else {
            str2 = dVar.l();
        }
        throw new IllegalArgumentException("Argument #" + i10 + ' ' + str + " is not of the required type " + str2);
    }

    /* access modifiers changed from: private */
    public static final Object k(Object obj, Class<?> cls) {
        if (obj instanceof Class) {
            return null;
        }
        if (obj instanceof d) {
            obj = bl.a.b((d) obj);
        } else if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Class[]) {
                return null;
            }
            if (objArr instanceof d[]) {
                d[] dVarArr = (d[]) obj;
                ArrayList arrayList = new ArrayList(dVarArr.length);
                for (d b10 : dVarArr) {
                    arrayList.add(bl.a.b(b10));
                }
                obj = arrayList.toArray(new Class[0]);
            } else {
                obj = objArr;
            }
        }
        if (cls.isInstance(obj)) {
            return obj;
        }
        return null;
    }
}
