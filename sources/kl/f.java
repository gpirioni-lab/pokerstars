package kl;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kl.e;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.r0;
import org.jetbrains.annotations.NotNull;

public abstract class f<M extends Member> implements e<M> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final d f42455e = new d((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final M f42456a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Type f42457b;

    /* renamed from: c  reason: collision with root package name */
    private final Class<?> f42458c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<Type> f42459d;

    public static final class a extends f<Constructor<?>> implements d {

        /* renamed from: f  reason: collision with root package name */
        private final Object f42460f;

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.reflect.Type[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.reflect.Type[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: java.lang.reflect.Type[]} */
        /* JADX WARNING: Illegal instructions before constructor call */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(@org.jetbrains.annotations.NotNull java.lang.reflect.Constructor<?> r7, java.lang.Object r8) {
            /*
                r6 = this;
                java.lang.Class r2 = r7.getDeclaringClass()
                java.lang.reflect.Type[] r0 = r7.getGenericParameterTypes()
                int r1 = r0.length
                r3 = 2
                if (r1 > r3) goto L_0x0010
                r0 = 0
                java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r0]
                goto L_0x0017
            L_0x0010:
                int r1 = r0.length
                r3 = 1
                int r1 = r1 - r3
                java.lang.Object[] r0 = kotlin.collections.l.j(r0, r3, r1)
            L_0x0017:
                r4 = r0
                java.lang.reflect.Type[] r4 = (java.lang.reflect.Type[]) r4
                r5 = 0
                r3 = 0
                r0 = r6
                r1 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                r6.f42460f = r8
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kl.f.a.<init>(java.lang.reflect.Constructor, java.lang.Object):void");
        }

        public Object call(@NotNull Object[] objArr) {
            c(objArr);
            r0 r0Var = new r0(3);
            r0Var.a(this.f42460f);
            r0Var.b(objArr);
            r0Var.a((Object) null);
            return ((Constructor) a()).newInstance(r0Var.d(new Object[r0Var.c()]));
        }
    }

    public static final class b extends f<Constructor<?>> {
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.reflect.Type[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.reflect.Type[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.reflect.Type[]} */
        /* JADX WARNING: Illegal instructions before constructor call */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public b(@org.jetbrains.annotations.NotNull java.lang.reflect.Constructor<?> r7) {
            /*
                r6 = this;
                java.lang.Class r2 = r7.getDeclaringClass()
                java.lang.reflect.Type[] r0 = r7.getGenericParameterTypes()
                int r1 = r0.length
                r3 = 0
                r4 = 1
                if (r1 > r4) goto L_0x0010
                java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r3]
                goto L_0x0016
            L_0x0010:
                int r1 = r0.length
                int r1 = r1 - r4
                java.lang.Object[] r0 = kotlin.collections.l.j(r0, r3, r1)
            L_0x0016:
                r4 = r0
                java.lang.reflect.Type[] r4 = (java.lang.reflect.Type[]) r4
                r5 = 0
                r3 = 0
                r0 = r6
                r1 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kl.f.b.<init>(java.lang.reflect.Constructor):void");
        }

        public Object call(@NotNull Object[] objArr) {
            c(objArr);
            r0 r0Var = new r0(2);
            r0Var.b(objArr);
            r0Var.a((Object) null);
            return ((Constructor) a()).newInstance(r0Var.d(new Object[r0Var.c()]));
        }
    }

    public static final class c extends f<Constructor<?>> implements d {

        /* renamed from: f  reason: collision with root package name */
        private final Object f42461f;

        public c(@NotNull Constructor<?> constructor, Object obj) {
            super(constructor, constructor.getDeclaringClass(), (Class) null, constructor.getGenericParameterTypes(), (DefaultConstructorMarker) null);
            this.f42461f = obj;
        }

        public Object call(@NotNull Object[] objArr) {
            c(objArr);
            r0 r0Var = new r0(2);
            r0Var.a(this.f42461f);
            r0Var.b(objArr);
            return ((Constructor) a()).newInstance(r0Var.d(new Object[r0Var.c()]));
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class e extends f<Constructor<?>> {
        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public e(@org.jetbrains.annotations.NotNull java.lang.reflect.Constructor<?> r7) {
            /*
                r6 = this;
                java.lang.Class r2 = r7.getDeclaringClass()
                java.lang.Class r0 = r7.getDeclaringClass()
                java.lang.Class r1 = r0.getDeclaringClass()
                if (r1 == 0) goto L_0x001a
                int r0 = r0.getModifiers()
                boolean r0 = java.lang.reflect.Modifier.isStatic(r0)
                if (r0 != 0) goto L_0x001a
                r3 = r1
                goto L_0x001c
            L_0x001a:
                r0 = 0
                r3 = r0
            L_0x001c:
                java.lang.reflect.Type[] r4 = r7.getGenericParameterTypes()
                r5 = 0
                r0 = r6
                r1 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kl.f.e.<init>(java.lang.reflect.Constructor):void");
        }

        public Object call(@NotNull Object[] objArr) {
            c(objArr);
            return ((Constructor) a()).newInstance(Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* renamed from: kl.f$f  reason: collision with other inner class name */
    public static abstract class C0774f extends f<Field> {

        /* renamed from: kl.f$f$a */
        public static final class a extends C0774f implements d {

            /* renamed from: f  reason: collision with root package name */
            private final Object f42462f;

            public a(@NotNull Field field, Object obj) {
                super(field, false, (DefaultConstructorMarker) null);
                this.f42462f = obj;
            }

            public Object call(@NotNull Object[] objArr) {
                c(objArr);
                return ((Field) a()).get(this.f42462f);
            }
        }

        /* renamed from: kl.f$f$b */
        public static final class b extends C0774f implements d {
            public b(@NotNull Field field) {
                super(field, false, (DefaultConstructorMarker) null);
            }
        }

        /* renamed from: kl.f$f$c */
        public static final class c extends C0774f {
            public c(@NotNull Field field) {
                super(field, true, (DefaultConstructorMarker) null);
            }
        }

        /* renamed from: kl.f$f$d */
        public static final class d extends C0774f {
            public d(@NotNull Field field) {
                super(field, true, (DefaultConstructorMarker) null);
            }

            public void c(@NotNull Object[] objArr) {
                f.super.c(objArr);
                d(m.F(objArr));
            }
        }

        /* renamed from: kl.f$f$e */
        public static final class e extends C0774f {
            public e(@NotNull Field field) {
                super(field, false, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        private C0774f(Field field, boolean z10) {
            super(field, field.getGenericType(), z10 ? field.getDeclaringClass() : null, new Type[0], (DefaultConstructorMarker) null);
        }

        public /* synthetic */ C0774f(Field field, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z10);
        }

        public Object call(@NotNull Object[] objArr) {
            Object obj;
            c(objArr);
            Field field = (Field) a();
            if (e() != null) {
                obj = m.E(objArr);
            } else {
                obj = null;
            }
            return field.get(obj);
        }
    }

    public static abstract class g extends f<Field> {

        /* renamed from: f  reason: collision with root package name */
        private final boolean f42463f;

        public static final class a extends g implements d {

            /* renamed from: g  reason: collision with root package name */
            private final Object f42464g;

            public a(@NotNull Field field, boolean z10, Object obj) {
                super(field, z10, false, (DefaultConstructorMarker) null);
                this.f42464g = obj;
            }

            @NotNull
            public Object call(@NotNull Object[] objArr) {
                c(objArr);
                ((Field) a()).set(this.f42464g, m.E(objArr));
                return Unit.f39065a;
            }
        }

        public static final class b extends g implements d {
            public b(@NotNull Field field, boolean z10) {
                super(field, z10, false, (DefaultConstructorMarker) null);
            }

            @NotNull
            public Object call(@NotNull Object[] objArr) {
                c(objArr);
                ((Field) a()).set((Object) null, m.a0(objArr));
                return Unit.f39065a;
            }
        }

        public static final class c extends g {
            public c(@NotNull Field field, boolean z10) {
                super(field, z10, true, (DefaultConstructorMarker) null);
            }
        }

        public static final class d extends g {
            public d(@NotNull Field field, boolean z10) {
                super(field, z10, true, (DefaultConstructorMarker) null);
            }

            public void c(@NotNull Object[] objArr) {
                super.c(objArr);
                d(m.F(objArr));
            }
        }

        public static final class e extends g {
            public e(@NotNull Field field, boolean z10) {
                super(field, z10, false, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        private g(Field field, boolean z10, boolean z11) {
            super(field, Void.TYPE, z11 ? field.getDeclaringClass() : null, new Type[]{field.getGenericType()}, (DefaultConstructorMarker) null);
            this.f42463f = z10;
        }

        public /* synthetic */ g(Field field, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z10, z11);
        }

        public void c(@NotNull Object[] objArr) {
            f.super.c(objArr);
            if (this.f42463f && m.a0(objArr) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }

        public Object call(@NotNull Object[] objArr) {
            Object obj;
            c(objArr);
            Field field = (Field) a();
            if (e() != null) {
                obj = m.E(objArr);
            } else {
                obj = null;
            }
            field.set(obj, m.a0(objArr));
            return Unit.f39065a;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0025, code lost:
        if (r1 == null) goto L_0x0027;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private f(M r1, java.lang.reflect.Type r2, java.lang.Class<?> r3, java.lang.reflect.Type[] r4) {
        /*
            r0 = this;
            r0.<init>()
            r0.f42456a = r1
            r0.f42457b = r2
            r0.f42458c = r3
            if (r3 == 0) goto L_0x0027
            kotlin.jvm.internal.r0 r1 = new kotlin.jvm.internal.r0
            r2 = 2
            r1.<init>(r2)
            r1.a(r3)
            r1.b(r4)
            int r2 = r1.c()
            java.lang.reflect.Type[] r2 = new java.lang.reflect.Type[r2]
            java.lang.Object[] r1 = r1.d(r2)
            java.util.List r1 = kotlin.collections.r.m(r1)
            if (r1 != 0) goto L_0x002b
        L_0x0027:
            java.util.List r1 = kotlin.collections.m.r0(r4)
        L_0x002b:
            r0.f42459d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kl.f.<init>(java.lang.reflect.Member, java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type[]):void");
    }

    public /* synthetic */ f(Member member, Type type, Class cls, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(member, type, cls, typeArr);
    }

    @NotNull
    public final M a() {
        return this.f42456a;
    }

    @NotNull
    public List<Type> b() {
        return this.f42459d;
    }

    public void c(@NotNull Object[] objArr) {
        e.a.a(this, objArr);
    }

    /* access modifiers changed from: protected */
    public final void d(Object obj) {
        if (obj == null || !this.f42456a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    public final Class<?> e() {
        return this.f42458c;
    }

    @NotNull
    public final Type getReturnType() {
        return this.f42457b;
    }

    public static abstract class h extends f<Method> {

        /* renamed from: f  reason: collision with root package name */
        private final boolean f42465f;

        public static final class a extends h implements d {

            /* renamed from: g  reason: collision with root package name */
            private final Object f42466g;

            public a(@NotNull Method method, Object obj) {
                super(method, false, (Type[]) null, 4, (DefaultConstructorMarker) null);
                this.f42466g = obj;
            }

            public Object call(@NotNull Object[] objArr) {
                c(objArr);
                return f(this.f42466g, objArr);
            }
        }

        public static final class b extends h implements d {
            public b(@NotNull Method method) {
                super(method, false, (Type[]) null, 4, (DefaultConstructorMarker) null);
            }

            public Object call(@NotNull Object[] objArr) {
                c(objArr);
                return f((Object) null, objArr);
            }
        }

        public static final class c extends h implements d {

            /* renamed from: g  reason: collision with root package name */
            private final Object f42467g;

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public c(@org.jetbrains.annotations.NotNull java.lang.reflect.Method r5, java.lang.Object r6) {
                /*
                    r4 = this;
                    java.lang.reflect.Type[] r0 = r5.getGenericParameterTypes()
                    int r1 = r0.length
                    r2 = 1
                    r3 = 0
                    if (r1 > r2) goto L_0x000c
                    java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r3]
                    goto L_0x0011
                L_0x000c:
                    int r1 = r0.length
                    java.lang.Object[] r0 = kotlin.collections.l.j(r0, r2, r1)
                L_0x0011:
                    java.lang.reflect.Type[] r0 = (java.lang.reflect.Type[]) r0
                    r1 = 0
                    r4.<init>(r5, r3, r0, r1)
                    r4.f42467g = r6
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: kl.f.h.c.<init>(java.lang.reflect.Method, java.lang.Object):void");
            }

            public Object call(@NotNull Object[] objArr) {
                c(objArr);
                r0 r0Var = new r0(2);
                r0Var.a(this.f42467g);
                r0Var.b(objArr);
                return f((Object) null, r0Var.d(new Object[r0Var.c()]));
            }
        }

        public static final class d extends h {
            public d(@NotNull Method method) {
                super(method, false, (Type[]) null, 6, (DefaultConstructorMarker) null);
            }

            public Object call(@NotNull Object[] objArr) {
                Object[] objArr2;
                c(objArr);
                Object obj = objArr[0];
                if (objArr.length <= 1) {
                    objArr2 = new Object[0];
                } else {
                    objArr2 = l.j(objArr, 1, objArr.length);
                }
                return f(obj, objArr2);
            }
        }

        public static final class e extends h {
            public e(@NotNull Method method) {
                super(method, true, (Type[]) null, 4, (DefaultConstructorMarker) null);
            }

            public Object call(@NotNull Object[] objArr) {
                Object[] objArr2;
                c(objArr);
                d(m.F(objArr));
                if (objArr.length <= 1) {
                    objArr2 = new Object[0];
                } else {
                    objArr2 = l.j(objArr, 1, objArr.length);
                }
                return f((Object) null, objArr2);
            }
        }

        /* renamed from: kl.f$h$f  reason: collision with other inner class name */
        public static final class C0775f extends h {
            public C0775f(@NotNull Method method) {
                super(method, false, (Type[]) null, 6, (DefaultConstructorMarker) null);
            }

            public Object call(@NotNull Object[] objArr) {
                c(objArr);
                return f((Object) null, objArr);
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, (i10 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z10, (i10 & 4) != 0 ? method.getGenericParameterTypes() : typeArr, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, z10, typeArr);
        }

        /* access modifiers changed from: protected */
        public final Object f(Object obj, @NotNull Object[] objArr) {
            Object invoke = ((Method) a()).invoke(obj, Arrays.copyOf(objArr, objArr.length));
            if (this.f42465f) {
                return Unit.f39065a;
            }
            return invoke;
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        private h(Method method, boolean z10, Type[] typeArr) {
            super(method, method.getGenericReturnType(), z10 ? method.getDeclaringClass() : null, typeArr, (DefaultConstructorMarker) null);
            this.f42465f = Intrinsics.a(getReturnType(), Void.TYPE);
        }
    }
}
