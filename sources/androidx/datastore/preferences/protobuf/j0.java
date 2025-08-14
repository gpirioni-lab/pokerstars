package androidx.datastore.preferences.protobuf;

final class j0 implements h1 {

    /* renamed from: b  reason: collision with root package name */
    private static final q0 f5083b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final q0 f5084a;

    static class a implements q0 {
        a() {
        }

        public boolean isSupported(Class<?> cls) {
            return false;
        }

        public p0 messageInfoFor(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    private static class b implements q0 {

        /* renamed from: a  reason: collision with root package name */
        private q0[] f5085a;

        b(q0... q0VarArr) {
            this.f5085a = q0VarArr;
        }

        public boolean isSupported(Class<?> cls) {
            for (q0 isSupported : this.f5085a) {
                if (isSupported.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        public p0 messageInfoFor(Class<?> cls) {
            for (q0 q0Var : this.f5085a) {
                if (q0Var.isSupported(cls)) {
                    return q0Var.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public j0() {
        this(a());
    }

    private static q0 a() {
        return new b(x.a(), b());
    }

    private static q0 b() {
        try {
            return (q0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke((Object) null, new Object[0]);
        } catch (Exception unused) {
            return f5083b;
        }
    }

    private static boolean c(p0 p0Var) {
        return p0Var.getSyntax() == b1.PROTO2;
    }

    private static <T> g1<T> d(Class<T> cls, p0 p0Var) {
        if (y.class.isAssignableFrom(cls)) {
            if (c(p0Var)) {
                return u0.G(cls, p0Var, y0.b(), h0.b(), i1.M(), s.b(), o0.b());
            }
            return u0.G(cls, p0Var, y0.b(), h0.b(), i1.M(), (q<?>) null, o0.b());
        } else if (c(p0Var)) {
            return u0.G(cls, p0Var, y0.a(), h0.a(), i1.H(), s.a(), o0.a());
        } else {
            return u0.G(cls, p0Var, y0.a(), h0.a(), i1.I(), (q<?>) null, o0.a());
        }
    }

    public <T> g1<T> createSchema(Class<T> cls) {
        i1.J(cls);
        p0 messageInfoFor = this.f5084a.messageInfoFor(cls);
        if (!messageInfoFor.isMessageSetWireFormat()) {
            return d(cls, messageInfoFor);
        }
        if (y.class.isAssignableFrom(cls)) {
            return v0.e(i1.M(), s.b(), messageInfoFor.getDefaultInstance());
        }
        return v0.e(i1.H(), s.a(), messageInfoFor.getDefaultInstance());
    }

    private j0(q0 q0Var) {
        this.f5084a = (q0) a0.b(q0Var, "messageInfoFactory");
    }
}
