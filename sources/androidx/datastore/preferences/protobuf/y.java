package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.r0;
import androidx.datastore.preferences.protobuf.t1;
import androidx.datastore.preferences.protobuf.u;
import androidx.datastore.preferences.protobuf.y;
import androidx.datastore.preferences.protobuf.y.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class y<MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends a<MessageType, BuilderType> {
    private static Map<Object, y<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected int memoizedSerializedSize = -1;
    protected o1 unknownFields = o1.e();

    public static abstract class a<MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends a.C0063a<MessageType, BuilderType> {

        /* renamed from: a  reason: collision with root package name */
        private final MessageType f5232a;

        /* renamed from: b  reason: collision with root package name */
        protected MessageType f5233b;

        /* renamed from: c  reason: collision with root package name */
        protected boolean f5234c = false;

        protected a(MessageType messagetype) {
            this.f5232a = messagetype;
            this.f5233b = (y) messagetype.m(f.NEW_MUTABLE_INSTANCE);
        }

        private void p(MessageType messagetype, MessageType messagetype2) {
            c1.a().e(messagetype).mergeFrom(messagetype, messagetype2);
        }

        /* renamed from: i */
        public final MessageType build() {
            MessageType j10 = buildPartial();
            if (j10.isInitialized()) {
                return j10;
            }
            throw a.C0063a.h(j10);
        }

        /* renamed from: j */
        public MessageType buildPartial() {
            if (this.f5234c) {
                return this.f5233b;
            }
            this.f5233b.u();
            this.f5234c = true;
            return this.f5233b;
        }

        /* renamed from: k */
        public BuilderType clone() {
            BuilderType w10 = getDefaultInstanceForType().newBuilderForType();
            w10.o(buildPartial());
            return w10;
        }

        /* access modifiers changed from: protected */
        public void l() {
            if (this.f5234c) {
                MessageType messagetype = (y) this.f5233b.m(f.NEW_MUTABLE_INSTANCE);
                p(messagetype, this.f5233b);
                this.f5233b = messagetype;
                this.f5234c = false;
            }
        }

        /* renamed from: m */
        public MessageType getDefaultInstanceForType() {
            return this.f5232a;
        }

        /* access modifiers changed from: protected */
        /* renamed from: n */
        public BuilderType e(MessageType messagetype) {
            return o(messagetype);
        }

        public BuilderType o(MessageType messagetype) {
            l();
            p(this.f5233b, messagetype);
            return this;
        }
    }

    protected static class b<T extends y<T, ?>> extends b<T> {

        /* renamed from: b  reason: collision with root package name */
        private final T f5235b;

        public b(T t10) {
            this.f5235b = t10;
        }

        /* renamed from: g */
        public T b(i iVar, p pVar) throws b0 {
            return y.z(this.f5235b, iVar, pVar);
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends y<MessageType, BuilderType> implements s0 {
        protected u<d> extensions = u.h();

        /* access modifiers changed from: package-private */
        public u<d> C() {
            if (this.extensions.o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        public /* bridge */ /* synthetic */ r0 getDefaultInstanceForType() {
            return y.super.getDefaultInstanceForType();
        }

        public /* bridge */ /* synthetic */ r0.a newBuilderForType() {
            return y.super.newBuilderForType();
        }

        public /* bridge */ /* synthetic */ r0.a toBuilder() {
            return y.super.toBuilder();
        }
    }

    static final class d implements u.b<d> {

        /* renamed from: a  reason: collision with root package name */
        final a0.d<?> f5236a;

        /* renamed from: b  reason: collision with root package name */
        final int f5237b;

        /* renamed from: c  reason: collision with root package name */
        final t1.b f5238c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f5239d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f5240e;

        /* renamed from: a */
        public int compareTo(d dVar) {
            return this.f5237b - dVar.f5237b;
        }

        public a0.d<?> c() {
            return this.f5236a;
        }

        public t1.c getLiteJavaType() {
            return this.f5238c.getJavaType();
        }

        public t1.b getLiteType() {
            return this.f5238c;
        }

        public int getNumber() {
            return this.f5237b;
        }

        public r0.a h(r0.a aVar, r0 r0Var) {
            return ((a) aVar).o((y) r0Var);
        }

        public boolean isPacked() {
            return this.f5240e;
        }

        public boolean isRepeated() {
            return this.f5239d;
        }
    }

    public static class e<ContainingType extends r0, Type> extends n<ContainingType, Type> {

        /* renamed from: a  reason: collision with root package name */
        final r0 f5241a;

        /* renamed from: b  reason: collision with root package name */
        final d f5242b;

        public t1.b a() {
            return this.f5242b.getLiteType();
        }

        public r0 b() {
            return this.f5241a;
        }

        public int c() {
            return this.f5242b.getNumber();
        }

        public boolean d() {
            return this.f5242b.f5239d;
        }
    }

    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static <T extends y<?, ?>> void A(Class<T> cls, T t10) {
        defaultInstanceMap.put(cls, t10);
    }

    private static <T extends y<T, ?>> T k(T t10) throws b0 {
        if (t10 == null || t10.isInitialized()) {
            return t10;
        }
        throw t10.g().a().i(t10);
    }

    protected static <E> a0.i<E> p() {
        return d1.d();
    }

    static <T extends y<?, ?>> T q(Class<T> cls) {
        T t10 = (y) defaultInstanceMap.get(cls);
        if (t10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t10 = (y) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t10 == null) {
            t10 = ((y) r1.i(cls)).getDefaultInstanceForType();
            if (t10 != null) {
                defaultInstanceMap.put(cls, t10);
            } else {
                throw new IllegalStateException();
            }
        }
        return t10;
    }

    static Object s(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    protected static final <T extends y<T, ?>> boolean t(T t10, boolean z10) {
        T t11;
        byte byteValue = ((Byte) t10.m(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean isInitialized = c1.a().e(t10).isInitialized(t10);
        if (z10) {
            f fVar = f.SET_MEMOIZED_IS_INITIALIZED;
            if (isInitialized) {
                t11 = t10;
            } else {
                t11 = null;
            }
            t10.n(fVar, t11);
        }
        return isInitialized;
    }

    protected static <E> a0.i<E> v(a0.i<E> iVar) {
        int i10;
        int size = iVar.size();
        if (size == 0) {
            i10 = 10;
        } else {
            i10 = size * 2;
        }
        return iVar.mutableCopyWithCapacity(i10);
    }

    protected static Object x(r0 r0Var, String str, Object[] objArr) {
        return new e1(r0Var, str, objArr);
    }

    protected static <T extends y<T, ?>> T y(T t10, InputStream inputStream) throws b0 {
        return k(z(t10, i.f(inputStream), p.b()));
    }

    static <T extends y<T, ?>> T z(T t10, i iVar, p pVar) throws b0 {
        T t11 = (y) t10.m(f.NEW_MUTABLE_INSTANCE);
        try {
            g1 e10 = c1.a().e(t11);
            e10.a(t11, j.h(iVar), pVar);
            e10.makeImmutable(t11);
            return t11;
        } catch (IOException e11) {
            if (e11.getCause() instanceof b0) {
                throw ((b0) e11.getCause());
            }
            throw new b0(e11.getMessage()).i(t11);
        } catch (RuntimeException e12) {
            if (e12.getCause() instanceof b0) {
                throw ((b0) e12.getCause());
            }
            throw e12;
        }
    }

    /* renamed from: B */
    public final BuilderType toBuilder() {
        BuilderType buildertype = (a) m(f.NEW_BUILDER);
        buildertype.o(this);
        return buildertype;
    }

    public void a(k kVar) throws IOException {
        c1.a().e(this).b(this, l.g(kVar));
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.memoizedSerializedSize;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getDefaultInstanceForType().getClass().isInstance(obj)) {
            return false;
        }
        return c1.a().e(this).equals(this, (y) obj);
    }

    public final z0<MessageType> getParserForType() {
        return (z0) m(f.GET_PARSER);
    }

    public int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = c1.a().e(this).getSerializedSize(this);
        }
        return this.memoizedSerializedSize;
    }

    /* access modifiers changed from: package-private */
    public void h(int i10) {
        this.memoizedSerializedSize = i10;
    }

    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int hashCode = c1.a().e(this).hashCode(this);
        this.memoizedHashCode = hashCode;
        return hashCode;
    }

    public final boolean isInitialized() {
        return t(this, true);
    }

    /* access modifiers changed from: package-private */
    public Object j() throws Exception {
        return m(f.BUILD_MESSAGE_INFO);
    }

    /* access modifiers changed from: protected */
    public final <MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType l() {
        return (a) m(f.NEW_BUILDER);
    }

    /* access modifiers changed from: protected */
    public Object m(f fVar) {
        return o(fVar, (Object) null, (Object) null);
    }

    /* access modifiers changed from: protected */
    public Object n(f fVar, Object obj) {
        return o(fVar, obj, (Object) null);
    }

    /* access modifiers changed from: protected */
    public abstract Object o(f fVar, Object obj, Object obj2);

    /* renamed from: r */
    public final MessageType getDefaultInstanceForType() {
        return (y) m(f.GET_DEFAULT_INSTANCE);
    }

    public String toString() {
        return t0.e(this, super.toString());
    }

    /* access modifiers changed from: protected */
    public void u() {
        c1.a().e(this).makeImmutable(this);
    }

    /* renamed from: w */
    public final BuilderType newBuilderForType() {
        return (a) m(f.NEW_BUILDER);
    }
}
