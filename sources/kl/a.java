package kl;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kl.e;
import org.jetbrains.annotations.NotNull;
import ul.d;

public final class a implements e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f42439a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f42440b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final C0773a f42441c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<Method> f42442d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final List<Type> f42443e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<Class<?>> f42444f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final List<Object> f42445g;

    /* renamed from: kl.a$a  reason: collision with other inner class name */
    public enum C0773a {
        CALL_BY_NAME,
        POSITIONAL_CALL
    }

    public enum b {
        JAVA,
        KOTLIN
    }

    public a(@NotNull Class<?> cls, @NotNull List<String> list, @NotNull C0773a aVar, @NotNull b bVar, @NotNull List<Method> list2) {
        this.f42439a = cls;
        this.f42440b = list;
        this.f42441c = aVar;
        this.f42442d = list2;
        ArrayList arrayList = new ArrayList(s.u(list2, 10));
        for (Method genericReturnType : list2) {
            arrayList.add(genericReturnType.getGenericReturnType());
        }
        this.f42443e = arrayList;
        List<Method> list3 = this.f42442d;
        ArrayList arrayList2 = new ArrayList(s.u(list3, 10));
        for (Method returnType : list3) {
            Class<?> returnType2 = returnType.getReturnType();
            Class<?> f10 = d.f(returnType2);
            if (f10 != null) {
                returnType2 = f10;
            }
            arrayList2.add(returnType2);
        }
        this.f42444f = arrayList2;
        List<Method> list4 = this.f42442d;
        ArrayList arrayList3 = new ArrayList(s.u(list4, 10));
        for (Method defaultValue : list4) {
            arrayList3.add(defaultValue.getDefaultValue());
        }
        this.f42445g = arrayList3;
        if (this.f42441c == C0773a.POSITIONAL_CALL && bVar == b.JAVA && (!z.z0(this.f42440b, "value").isEmpty())) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    public /* bridge */ /* synthetic */ Member a() {
        return (Member) d();
    }

    @NotNull
    public List<Type> b() {
        return this.f42443e;
    }

    public void c(@NotNull Object[] objArr) {
        e.a.a(this, objArr);
    }

    public Object call(@NotNull Object[] objArr) {
        Object obj;
        c(objArr);
        ArrayList arrayList = new ArrayList(objArr.length);
        int length = objArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            Object obj2 = objArr[i10];
            int i12 = i11 + 1;
            if (obj2 == null && this.f42441c == C0773a.CALL_BY_NAME) {
                obj = this.f42445g.get(i11);
            } else {
                obj = c.k(obj2, this.f42444f.get(i11));
            }
            if (obj != null) {
                arrayList.add(obj);
                i10++;
                i11 = i12;
            } else {
                Void unused = c.j(i11, this.f42440b.get(i11), this.f42444f.get(i11));
                throw null;
            }
        }
        return c.d(this.f42439a, n0.t(z.a1(this.f42440b, arrayList)), this.f42442d);
    }

    public Void d() {
        return null;
    }

    @NotNull
    public Type getReturnType() {
        return this.f42439a;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.Class r7, java.util.List r8, kl.a.C0773a r9, kl.a.b r10, java.util.List r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r6 = this;
            r12 = r12 & 16
            if (r12 == 0) goto L_0x002a
            java.util.ArrayList r11 = new java.util.ArrayList
            r12 = 10
            int r12 = kotlin.collections.s.u(r8, r12)
            r11.<init>(r12)
            java.util.Iterator r12 = r8.iterator()
        L_0x0013:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L_0x002a
            java.lang.Object r13 = r12.next()
            java.lang.String r13 = (java.lang.String) r13
            r0 = 0
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.reflect.Method r13 = r7.getDeclaredMethod(r13, r0)
            r11.add(r13)
            goto L_0x0013
        L_0x002a:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kl.a.<init>(java.lang.Class, java.util.List, kl.a$a, kl.a$b, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
