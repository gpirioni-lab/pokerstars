package ul;

import em.d0;
import em.j;
import em.w;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.r0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import pl.m1;
import pl.n1;

public final class l extends p implements h, v, em.g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f46612a;

    /* synthetic */ class a extends o implements Function1<Member, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f46613a = new a();

        a() {
            super(1);
        }

        @NotNull
        public final String getName() {
            return "isSynthetic";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(Member.class);
        }

        @NotNull
        public final String getSignature() {
            return "isSynthetic()Z";
        }

        @NotNull
        /* renamed from: j */
        public final Boolean invoke(@NotNull Member member) {
            return Boolean.valueOf(member.isSynthetic());
        }
    }

    /* synthetic */ class b extends o implements Function1<Constructor<?>, o> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f46614a = new b();

        b() {
            super(1);
        }

        @NotNull
        public final String getName() {
            return "<init>";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(o.class);
        }

        @NotNull
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Constructor;)V";
        }

        @NotNull
        /* renamed from: j */
        public final o invoke(@NotNull Constructor<?> constructor) {
            return new o(constructor);
        }
    }

    /* synthetic */ class c extends o implements Function1<Member, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public static final c f46615a = new c();

        c() {
            super(1);
        }

        @NotNull
        public final String getName() {
            return "isSynthetic";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(Member.class);
        }

        @NotNull
        public final String getSignature() {
            return "isSynthetic()Z";
        }

        @NotNull
        /* renamed from: j */
        public final Boolean invoke(@NotNull Member member) {
            return Boolean.valueOf(member.isSynthetic());
        }
    }

    /* synthetic */ class d extends o implements Function1<Field, r> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f46616a = new d();

        d() {
            super(1);
        }

        @NotNull
        public final String getName() {
            return "<init>";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(r.class);
        }

        @NotNull
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Field;)V";
        }

        @NotNull
        /* renamed from: j */
        public final r invoke(@NotNull Field field) {
            return new r(field);
        }
    }

    static final class e extends t implements Function1<Class<?>, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f46617l = new e();

        e() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(Class<?> cls) {
            return Boolean.valueOf(cls.getSimpleName().length() == 0);
        }
    }

    static final class f extends t implements Function1<Class<?>, nm.f> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f46618l = new f();

        f() {
            super(1);
        }

        /* renamed from: a */
        public final nm.f invoke(Class<?> cls) {
            String simpleName = cls.getSimpleName();
            if (!nm.f.o(simpleName)) {
                simpleName = null;
            }
            if (simpleName != null) {
                return nm.f.m(simpleName);
            }
            return null;
        }
    }

    static final class g extends t implements Function1<Method, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l f46619l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(l lVar) {
            super(1);
            this.f46619l = lVar;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(Method method) {
            boolean z10 = true;
            if (method.isSynthetic() || (this.f46619l.v() && this.f46619l.V(method))) {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* synthetic */ class h extends o implements Function1<Method, u> {

        /* renamed from: a  reason: collision with root package name */
        public static final h f46620a = new h();

        h() {
            super(1);
        }

        @NotNull
        public final String getName() {
            return "<init>";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(u.class);
        }

        @NotNull
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Method;)V";
        }

        @NotNull
        /* renamed from: j */
        public final u invoke(@NotNull Method method) {
            return new u(method);
        }
    }

    public l(@NotNull Class<?> cls) {
        this.f46612a = cls;
    }

    /* access modifiers changed from: private */
    public final boolean V(Method method) {
        String name = method.getName();
        if (Intrinsics.a(name, "values")) {
            if (method.getParameterTypes().length == 0) {
                return true;
            }
        } else if (Intrinsics.a(name, "valueOf")) {
            return Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
        }
        return false;
    }

    @NotNull
    public Collection<j> B() {
        Class[] c10 = b.f46580a.c(this.f46612a);
        if (c10 == null) {
            return r.j();
        }
        ArrayList arrayList = new ArrayList(c10.length);
        for (Class nVar : c10) {
            arrayList.add(new n(nVar));
        }
        return arrayList;
    }

    public boolean C() {
        return false;
    }

    public boolean I() {
        return this.f46612a.isInterface();
    }

    public d0 J() {
        return null;
    }

    @NotNull
    /* renamed from: P */
    public List<o> j() {
        return q.I(q.B(q.s(m.u(this.f46612a.getDeclaredConstructors()), a.f46613a), b.f46614a));
    }

    @NotNull
    /* renamed from: Q */
    public Class<?> getElement() {
        return this.f46612a;
    }

    @NotNull
    /* renamed from: R */
    public List<r> getFields() {
        return q.I(q.B(q.s(m.u(this.f46612a.getDeclaredFields()), c.f46615a), d.f46616a));
    }

    @NotNull
    /* renamed from: S */
    public List<nm.f> z() {
        return q.I(q.C(q.s(m.u(this.f46612a.getDeclaredClasses()), e.f46617l), f.f46618l));
    }

    @NotNull
    /* renamed from: T */
    public List<u> A() {
        return q.I(q.B(q.r(m.u(this.f46612a.getDeclaredMethods()), new g(this)), h.f46620a));
    }

    /* renamed from: U */
    public l l() {
        Class<?> declaringClass = this.f46612a.getDeclaringClass();
        if (declaringClass != null) {
            return new l(declaringClass);
        }
        return null;
    }

    public boolean d() {
        return Modifier.isStatic(getModifiers());
    }

    public boolean equals(Object obj) {
        return (obj instanceof l) && Intrinsics.a(this.f46612a, ((l) obj).f46612a);
    }

    @NotNull
    public nm.c f() {
        return d.a(this.f46612a).b();
    }

    public int getModifiers() {
        return this.f46612a.getModifiers();
    }

    @NotNull
    public nm.f getName() {
        return nm.f.m(this.f46612a.getSimpleName());
    }

    @NotNull
    public List<a0> getTypeParameters() {
        TypeVariable[] typeParameters = this.f46612a.getTypeParameters();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable a0Var : typeParameters) {
            arrayList.add(new a0(a0Var));
        }
        return arrayList;
    }

    @NotNull
    public n1 getVisibility() {
        int modifiers = getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return m1.h.f45523c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return m1.e.f45520c;
        }
        if (!Modifier.isProtected(modifiers)) {
            return sl.a.f46419c;
        }
        if (Modifier.isStatic(modifiers)) {
            return sl.c.f46421c;
        }
        return sl.b.f46420c;
    }

    public int hashCode() {
        return this.f46612a.hashCode();
    }

    @NotNull
    public Collection<j> i() {
        Type type = Object.class;
        if (Intrinsics.a(this.f46612a, type)) {
            return r.j();
        }
        r0 r0Var = new r0(2);
        Type genericSuperclass = this.f46612a.getGenericSuperclass();
        if (genericSuperclass != null) {
            type = genericSuperclass;
        }
        r0Var.a(type);
        r0Var.b(this.f46612a.getGenericInterfaces());
        List<Type> m10 = r.m(r0Var.d(new Type[r0Var.c()]));
        ArrayList arrayList = new ArrayList(s.u(m10, 10));
        for (Type nVar : m10) {
            arrayList.add(new n(nVar));
        }
        return arrayList;
    }

    public boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    public boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    @NotNull
    public Collection<w> m() {
        Object[] d10 = b.f46580a.d(this.f46612a);
        if (d10 == null) {
            d10 = new Object[0];
        }
        ArrayList arrayList = new ArrayList(d10.length);
        for (Object yVar : d10) {
            arrayList.add(new y(yVar));
        }
        return arrayList;
    }

    public boolean o() {
        return this.f46612a.isAnnotation();
    }

    public boolean q() {
        Boolean e10 = b.f46580a.e(this.f46612a);
        if (e10 != null) {
            return e10.booleanValue();
        }
        return false;
    }

    public boolean r() {
        return false;
    }

    @NotNull
    public String toString() {
        return l.class.getName() + ": " + this.f46612a;
    }

    public boolean v() {
        return this.f46612a.isEnum();
    }

    public boolean x() {
        Boolean f10 = b.f46580a.f(this.f46612a);
        if (f10 != null) {
            return f10.booleanValue();
        }
        return false;
    }

    public e a(nm.c cVar) {
        Annotation[] declaredAnnotations;
        AnnotatedElement element = getElement();
        if (element == null || (declaredAnnotations = element.getDeclaredAnnotations()) == null) {
            return null;
        }
        return i.a(declaredAnnotations, cVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r0 = ul.i.b((r0 = r0.getDeclaredAnnotations()));
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<ul.e> getAnnotations() {
        /*
            r1 = this;
            java.lang.reflect.AnnotatedElement r0 = r1.getElement()
            if (r0 == 0) goto L_0x0012
            java.lang.annotation.Annotation[] r0 = r0.getDeclaredAnnotations()
            if (r0 == 0) goto L_0x0012
            java.util.List r0 = ul.i.b(r0)
            if (r0 != 0) goto L_0x0016
        L_0x0012:
            java.util.List r0 = kotlin.collections.r.j()
        L_0x0016:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ul.l.getAnnotations():java.util.List");
    }
}
