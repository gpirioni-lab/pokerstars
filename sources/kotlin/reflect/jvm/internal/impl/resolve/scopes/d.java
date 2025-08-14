package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f42873c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static int f42874d = 1;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final int f42875e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static final int f42876f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final int f42877g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final int f42878h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final int f42879i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static final int f42880j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final int f42881k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public static final int f42882l;

    /* renamed from: m  reason: collision with root package name */
    private static final int f42883m;

    /* renamed from: n  reason: collision with root package name */
    private static final int f42884n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final d f42885o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final d f42886p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final d f42887q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final d f42888r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final d f42889s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final d f42890t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final d f42891u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final d f42892v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final d f42893w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public static final d f42894x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private static final List<a.C0789a> f42895y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private static final List<a.C0789a> f42896z;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<c> f42897a;

    /* renamed from: b  reason: collision with root package name */
    private final int f42898b;

    public static final class a {

        /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.d$a$a  reason: collision with other inner class name */
        private static final class C0789a {

            /* renamed from: a  reason: collision with root package name */
            private final int f42899a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final String f42900b;

            public C0789a(int i10, @NotNull String str) {
                this.f42899a = i10;
                this.f42900b = str;
            }

            public final int a() {
                return this.f42899a;
            }

            @NotNull
            public final String b() {
                return this.f42900b;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final int j() {
            int f10 = d.f42874d;
            d.f42874d = d.f42874d << 1;
            return f10;
        }

        public final int b() {
            return d.f42881k;
        }

        public final int c() {
            return d.f42882l;
        }

        public final int d() {
            return d.f42879i;
        }

        public final int e() {
            return d.f42875e;
        }

        public final int f() {
            return d.f42878h;
        }

        public final int g() {
            return d.f42876f;
        }

        public final int h() {
            return d.f42877g;
        }

        public final int i() {
            return d.f42880j;
        }
    }

    static {
        boolean z10;
        a.C0789a aVar;
        d dVar;
        a.C0789a aVar2;
        Class<d> cls = d.class;
        a aVar3 = new a((DefaultConstructorMarker) null);
        f42873c = aVar3;
        int a10 = aVar3.j();
        f42875e = a10;
        int a11 = aVar3.j();
        f42876f = a11;
        int a12 = aVar3.j();
        f42877g = a12;
        int a13 = aVar3.j();
        f42878h = a13;
        int a14 = aVar3.j();
        f42879i = a14;
        int a15 = aVar3.j();
        f42880j = a15;
        int a16 = aVar3.j() - 1;
        f42881k = a16;
        int i10 = a10 | a11 | a12;
        f42882l = i10;
        int i11 = a11 | a14 | a15;
        f42883m = i11;
        int i12 = a14 | a15;
        f42884n = i12;
        f42885o = new d(a16, (List) null, 2, (DefaultConstructorMarker) null);
        f42886p = new d(i12, (List) null, 2, (DefaultConstructorMarker) null);
        f42887q = new d(a10, (List) null, 2, (DefaultConstructorMarker) null);
        f42888r = new d(a11, (List) null, 2, (DefaultConstructorMarker) null);
        f42889s = new d(a12, (List) null, 2, (DefaultConstructorMarker) null);
        f42890t = new d(i10, (List) null, 2, (DefaultConstructorMarker) null);
        f42891u = new d(a13, (List) null, 2, (DefaultConstructorMarker) null);
        f42892v = new d(a14, (List) null, 2, (DefaultConstructorMarker) null);
        f42893w = new d(a15, (List) null, 2, (DefaultConstructorMarker) null);
        f42894x = new d(i11, (List) null, 2, (DefaultConstructorMarker) null);
        Field[] fields = cls.getFields();
        ArrayList<Field> arrayList = new ArrayList<>();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get((Object) null);
            if (obj instanceof d) {
                dVar = (d) obj;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                aVar2 = new a.C0789a(dVar.f42898b, field2.getName());
            } else {
                aVar2 = null;
            }
            if (aVar2 != null) {
                arrayList2.add(aVar2);
            }
        }
        f42895y = arrayList2;
        Field[] fields2 = cls.getFields();
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList<>();
        for (Object next : arrayList3) {
            if (Intrinsics.a(((Field) next).getType(), Integer.TYPE)) {
                arrayList4.add(next);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            int intValue = ((Integer) field4.get((Object) null)).intValue();
            if (intValue == ((-intValue) & intValue)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                aVar = new a.C0789a(intValue, field4.getName());
            } else {
                aVar = null;
            }
            if (aVar != null) {
                arrayList5.add(aVar);
            }
        }
        f42896z = arrayList5;
    }

    public d(int i10, @NotNull List<? extends c> list) {
        this.f42897a = list;
        for (c a10 : list) {
            i10 &= ~a10.a();
        }
        this.f42898b = i10;
    }

    public final boolean a(int i10) {
        return (i10 & this.f42898b) != 0;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<d> cls2 = d.class;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.a(cls2, cls)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f42897a, dVar.f42897a) && this.f42898b == dVar.f42898b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f42897a.hashCode() * 31) + this.f42898b;
    }

    @NotNull
    public final List<c> l() {
        return this.f42897a;
    }

    public final int m() {
        return this.f42898b;
    }

    public final d n(int i10) {
        int i11 = i10 & this.f42898b;
        if (i11 == 0) {
            return null;
        }
        return new d(i11, this.f42897a);
    }

    @NotNull
    public String toString() {
        T t10;
        String str;
        String str2;
        boolean z10;
        Iterator<T> it = f42895y.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((a.C0789a) t10).a() == this.f42898b) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        a.C0789a aVar = (a.C0789a) t10;
        if (aVar != null) {
            str = aVar.b();
        } else {
            str = null;
        }
        if (str == null) {
            List<a.C0789a> list = f42896z;
            ArrayList arrayList = new ArrayList();
            for (a.C0789a aVar2 : list) {
                if (a(aVar2.a())) {
                    str2 = aVar2.b();
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            str = z.r0(arrayList, " | ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        return "DescriptorKindFilter(" + str + ", " + this.f42897a + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i10, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? r.j() : list);
    }
}
