package kotlinx.serialization.internal;

import bl.a;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import sk.i;
import wn.c;
import wn.e;
import wn.f;
import wn.j;
import wn.k;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\u001a$\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000\u001aM\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0005*\u0004\u0018\u00018\u0000*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0010\u0010\r\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u0002H\u0000\u001a\u0010\u0010\u000f\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u000eH\u0000\u001aO\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\u0010\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00030\t\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0003H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aO\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\"\u0010\u0010\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00030\t\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001c\u0010\u0016\u001a\u00020\u0015\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002\u001a\u001c\u0010\u0017\u001a\u00020\u0015\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002\u001a$\u0010\u0018\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002\u001aQ\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u000e2\"\u0010\u0010\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00030\t\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u0014\u001a\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0000*\u0006\u0012\u0002\b\u00030\u000eH\u0002\u001a\"\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002\u001a$\u0010\u001d\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002\u001a\u0018\u0010\u001f\u001a\u00020\u0015*\u00020\u00002\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000\u001a\u0016\u0010!\u001a\u00020\u00152\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0000¨\u0006\""}, d2 = {"", "T", "Lkotlin/reflect/d;", "Lwn/c;", "b", "E", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "eClass", "", "o", "(Ljava/util/ArrayList;Lkotlin/reflect/d;)[Ljava/lang/Object;", "", "m", "Ljava/lang/Class;", "n", "args", "d", "(Lkotlin/reflect/d;[Lwn/c;)Lwn/c;", "c", "(Ljava/lang/Class;[Lwn/c;)Lwn/c;", "", "j", "k", "g", "jClass", "h", "a", "e", "f", "kclass", "i", "rootClass", "l", "kotlinx-serialization-core"}, k = 2, mv = {1, 7, 1})
public final class n1 {
    private static final Object a(Class<?> cls) {
        try {
            Field declaredField = cls.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            return declaredField.get((Object) null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <T> c<T> b(@NotNull d<T> dVar) {
        return d(dVar, new c[0]);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0054, code lost:
        if (r3 == false) goto L_0x0056;
     */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0074 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0075  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> wn.c<T> c(@org.jetbrains.annotations.NotNull java.lang.Class<T> r8, @org.jetbrains.annotations.NotNull wn.c<java.lang.Object>... r9) {
        /*
            boolean r0 = r8.isEnum()
            if (r0 == 0) goto L_0x0011
            boolean r0 = j(r8)
            if (r0 == 0) goto L_0x0011
            wn.c r8 = e(r8)
            return r8
        L_0x0011:
            boolean r0 = r8.isInterface()
            if (r0 == 0) goto L_0x001e
            wn.c r0 = g(r8)
            if (r0 == 0) goto L_0x001e
            return r0
        L_0x001e:
            int r0 = r9.length
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r0)
            wn.c[] r9 = (wn.c[]) r9
            wn.c r9 = h(r8, r9)
            if (r9 == 0) goto L_0x002c
            return r9
        L_0x002c:
            wn.c r9 = f(r8)
            if (r9 == 0) goto L_0x0033
            return r9
        L_0x0033:
            r9 = 0
            java.lang.Class[] r0 = r8.getDeclaredClasses()     // Catch:{ NoSuchFieldException -> 0x0070 }
            int r1 = r0.length     // Catch:{ NoSuchFieldException -> 0x0070 }
            r2 = 0
            r4 = r9
            r3 = 0
        L_0x003c:
            if (r2 >= r1) goto L_0x0054
            r5 = r0[r2]     // Catch:{ NoSuchFieldException -> 0x0070 }
            java.lang.String r6 = r5.getSimpleName()     // Catch:{ NoSuchFieldException -> 0x0070 }
            java.lang.String r7 = "$serializer"
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r7)     // Catch:{ NoSuchFieldException -> 0x0070 }
            if (r6 == 0) goto L_0x0051
            if (r3 == 0) goto L_0x004f
            goto L_0x0056
        L_0x004f:
            r3 = 1
            r4 = r5
        L_0x0051:
            int r2 = r2 + 1
            goto L_0x003c
        L_0x0054:
            if (r3 != 0) goto L_0x0057
        L_0x0056:
            r4 = r9
        L_0x0057:
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ NoSuchFieldException -> 0x0070 }
            if (r4 == 0) goto L_0x0068
            java.lang.String r0 = "INSTANCE"
            java.lang.reflect.Field r0 = r4.getField(r0)     // Catch:{ NoSuchFieldException -> 0x0070 }
            if (r0 == 0) goto L_0x0068
            java.lang.Object r0 = r0.get(r9)     // Catch:{ NoSuchFieldException -> 0x0070 }
            goto L_0x0069
        L_0x0068:
            r0 = r9
        L_0x0069:
            boolean r1 = r0 instanceof wn.c     // Catch:{ NoSuchFieldException -> 0x0070 }
            if (r1 == 0) goto L_0x0071
            wn.c r0 = (wn.c) r0     // Catch:{ NoSuchFieldException -> 0x0070 }
            goto L_0x0072
        L_0x0070:
        L_0x0071:
            r0 = r9
        L_0x0072:
            if (r0 == 0) goto L_0x0075
            return r0
        L_0x0075:
            boolean r0 = k(r8)
            if (r0 == 0) goto L_0x0084
            wn.f r9 = new wn.f
            kotlin.reflect.d r8 = bl.a.e(r8)
            r9.<init>(r8)
        L_0x0084:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.internal.n1.c(java.lang.Class, wn.c[]):wn.c");
    }

    public static final <T> c<T> d(@NotNull d<T> dVar, @NotNull c<Object>... cVarArr) {
        return c(a.b(dVar), (c[]) Arrays.copyOf(cVarArr, cVarArr.length));
    }

    private static final <T> c<T> e(Class<T> cls) {
        return new e0(cls.getCanonicalName(), (Enum[]) cls.getEnumConstants());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003c, code lost:
        if (r5 == false) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0085, code lost:
        if (r5 == false) goto L_0x0087;
     */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0082 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final <T> wn.c<T> f(java.lang.Class<T> r11) {
        /*
            java.lang.reflect.Field[] r0 = r11.getDeclaredFields()
            int r1 = r0.length
            r2 = 0
            r3 = 0
            r6 = r3
            r4 = 0
            r5 = 0
        L_0x000a:
            r7 = 1
            if (r4 >= r1) goto L_0x003c
            r8 = r0[r4]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "INSTANCE"
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
            if (r9 == 0) goto L_0x0031
            java.lang.Class r9 = r8.getType()
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r11)
            if (r9 == 0) goto L_0x0031
            int r9 = r8.getModifiers()
            boolean r9 = java.lang.reflect.Modifier.isStatic(r9)
            if (r9 == 0) goto L_0x0031
            r9 = 1
            goto L_0x0032
        L_0x0031:
            r9 = 0
        L_0x0032:
            if (r9 == 0) goto L_0x0039
            if (r5 == 0) goto L_0x0037
            goto L_0x003e
        L_0x0037:
            r6 = r8
            r5 = 1
        L_0x0039:
            int r4 = r4 + 1
            goto L_0x000a
        L_0x003c:
            if (r5 != 0) goto L_0x003f
        L_0x003e:
            r6 = r3
        L_0x003f:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            if (r6 != 0) goto L_0x0044
            return r3
        L_0x0044:
            java.lang.Object r0 = r6.get(r3)
            java.lang.reflect.Method[] r11 = r11.getMethods()
            int r1 = r11.length
            r6 = r3
            r4 = 0
            r5 = 0
        L_0x0050:
            if (r4 >= r1) goto L_0x0085
            r8 = r11[r4]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "serializer"
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
            if (r9 == 0) goto L_0x007a
            java.lang.Class[] r9 = r8.getParameterTypes()
            int r9 = r9.length
            if (r9 != 0) goto L_0x0069
            r9 = 1
            goto L_0x006a
        L_0x0069:
            r9 = 0
        L_0x006a:
            if (r9 == 0) goto L_0x007a
            java.lang.Class r9 = r8.getReturnType()
            java.lang.Class<wn.c> r10 = wn.c.class
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
            if (r9 == 0) goto L_0x007a
            r9 = 1
            goto L_0x007b
        L_0x007a:
            r9 = 0
        L_0x007b:
            if (r9 == 0) goto L_0x0082
            if (r5 == 0) goto L_0x0080
            goto L_0x0087
        L_0x0080:
            r6 = r8
            r5 = 1
        L_0x0082:
            int r4 = r4 + 1
            goto L_0x0050
        L_0x0085:
            if (r5 != 0) goto L_0x0088
        L_0x0087:
            r6 = r3
        L_0x0088:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6
            if (r6 != 0) goto L_0x008d
            return r3
        L_0x008d:
            java.lang.Object[] r11 = new java.lang.Object[r2]
            java.lang.Object r11 = r6.invoke(r0, r11)
            boolean r0 = r11 instanceof wn.c
            if (r0 == 0) goto L_0x009a
            r3 = r11
            wn.c r3 = (wn.c) r3
        L_0x009a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.internal.n1.f(java.lang.Class):wn.c");
    }

    private static final <T> c<T> g(Class<T> cls) {
        j jVar = (j) cls.getAnnotation(j.class);
        if (jVar == null || Intrinsics.a(n0.b(jVar.with()), n0.b(f.class))) {
            return new f(a.e(cls));
        }
        return null;
    }

    private static final <T> c<T> h(Class<?> cls, c<Object>... cVarArr) {
        boolean z10;
        Class[] clsArr;
        Object a10 = a(cls);
        if (a10 == null) {
            return null;
        }
        try {
            if (cVarArr.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                clsArr = new Class[0];
            } else {
                int length = cVarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i10 = 0; i10 < length; i10++) {
                    clsArr2[i10] = c.class;
                }
                clsArr = clsArr2;
            }
            Object invoke = a10.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(a10, Arrays.copyOf(cVarArr, cVarArr.length));
            if (invoke instanceof c) {
                return (c) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause != null) {
                String message = cause.getMessage();
                if (message == null) {
                    message = e10.getMessage();
                }
                throw new InvocationTargetException(cause, message);
            }
            throw e10;
        }
    }

    public static final boolean i(@NotNull Object obj, @NotNull d<?> dVar) {
        return a.c(dVar).isInstance(obj);
    }

    private static final <T> boolean j(Class<T> cls) {
        if (cls.getAnnotation(j.class) == null && cls.getAnnotation(e.class) == null) {
            return true;
        }
        return false;
    }

    private static final <T> boolean k(Class<T> cls) {
        if (cls.getAnnotation(e.class) != null) {
            return true;
        }
        j jVar = (j) cls.getAnnotation(j.class);
        if (jVar == null || !Intrinsics.a(n0.b(jVar.with()), n0.b(f.class))) {
            return false;
        }
        return true;
    }

    public static final boolean l(@NotNull d<Object> dVar) {
        return a.b(dVar).isArray();
    }

    @NotNull
    public static final Void m(@NotNull d<?> dVar) {
        o1.d(dVar);
        throw new i();
    }

    @NotNull
    public static final Void n(@NotNull Class<?> cls) {
        throw new k("Serializer for class '" + cls.getSimpleName() + "' is not found.\nMark the class as @Serializable or provide the serializer explicitly.");
    }

    @NotNull
    public static final <T, E extends T> E[] o(@NotNull ArrayList<E> arrayList, @NotNull d<T> dVar) {
        return arrayList.toArray((Object[]) Array.newInstance(a.b(dVar), arrayList.size()));
    }
}
