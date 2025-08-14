package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.j;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

public abstract class i extends a implements Serializable {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42706a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                kotlin.reflect.jvm.internal.impl.protobuf.z$c[] r0 = kotlin.reflect.jvm.internal.impl.protobuf.z.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42706a = r0
                kotlin.reflect.jvm.internal.impl.protobuf.z$c r1 = kotlin.reflect.jvm.internal.impl.protobuf.z.c.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42706a     // Catch:{ NoSuchFieldError -> 0x001d }
                kotlin.reflect.jvm.internal.impl.protobuf.z$c r1 = kotlin.reflect.jvm.internal.impl.protobuf.z.c.ENUM     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.i.a.<clinit>():void");
        }
    }

    public static abstract class b<MessageType extends i, BuilderType extends b> extends a.C0781a<BuilderType> {

        /* renamed from: a  reason: collision with root package name */
        private d f42707a = d.f42670a;

        protected b() {
        }

        /* renamed from: e */
        public BuilderType clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public final d f() {
            return this.f42707a;
        }

        public abstract BuilderType h(MessageType messagetype);

        public final BuilderType i(d dVar) {
            this.f42707a = dVar;
            return this;
        }
    }

    public static abstract class c<MessageType extends d<MessageType>, BuilderType extends c<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements r {

        /* renamed from: b  reason: collision with root package name */
        private h<e> f42708b = h.g();

        /* renamed from: c  reason: collision with root package name */
        private boolean f42709c;

        protected c() {
        }

        /* access modifiers changed from: private */
        public h<e> k() {
            this.f42708b.q();
            this.f42709c = false;
            return this.f42708b;
        }

        private void l() {
            if (!this.f42709c) {
                this.f42708b = this.f42708b.clone();
                this.f42709c = true;
            }
        }

        /* access modifiers changed from: protected */
        public final void m(MessageType messagetype) {
            l();
            this.f42708b.r(messagetype.f42710b);
        }
    }

    static final class e implements h.b<e> {

        /* renamed from: a  reason: collision with root package name */
        final j.b<?> f42715a;

        /* renamed from: b  reason: collision with root package name */
        final int f42716b;

        /* renamed from: c  reason: collision with root package name */
        final z.b f42717c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f42718d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f42719e;

        e(j.b<?> bVar, int i10, z.b bVar2, boolean z10, boolean z11) {
            this.f42715a = bVar;
            this.f42716b = i10;
            this.f42717c = bVar2;
            this.f42718d = z10;
            this.f42719e = z11;
        }

        /* renamed from: a */
        public int compareTo(e eVar) {
            return this.f42716b - eVar.f42716b;
        }

        public j.b<?> c() {
            return this.f42715a;
        }

        public z.c getLiteJavaType() {
            return this.f42717c.getJavaType();
        }

        public z.b getLiteType() {
            return this.f42717c;
        }

        public int getNumber() {
            return this.f42716b;
        }

        public q.a i(q.a aVar, q qVar) {
            return ((b) aVar).h((i) qVar);
        }

        public boolean isPacked() {
            return this.f42719e;
        }

        public boolean isRepeated() {
            return this.f42718d;
        }
    }

    public static class f<ContainingType extends q, Type> {

        /* renamed from: a  reason: collision with root package name */
        final ContainingType f42720a;

        /* renamed from: b  reason: collision with root package name */
        final Type f42721b;

        /* renamed from: c  reason: collision with root package name */
        final q f42722c;

        /* renamed from: d  reason: collision with root package name */
        final e f42723d;

        /* renamed from: e  reason: collision with root package name */
        final Class f42724e;

        /* renamed from: f  reason: collision with root package name */
        final Method f42725f;

        f(ContainingType containingtype, Type type, q qVar, e eVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            } else if (eVar.getLiteType() == z.b.MESSAGE && qVar == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            } else {
                this.f42720a = containingtype;
                this.f42721b = type;
                this.f42722c = qVar;
                this.f42723d = eVar;
                this.f42724e = cls;
                if (j.a.class.isAssignableFrom(cls)) {
                    this.f42725f = i.e(cls, "valueOf", Integer.TYPE);
                    return;
                }
                this.f42725f = null;
            }
        }

        /* access modifiers changed from: package-private */
        public Object a(Object obj) {
            if (!this.f42723d.isRepeated()) {
                return e(obj);
            }
            if (this.f42723d.getLiteJavaType() != z.c.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            for (Object e10 : (List) obj) {
                arrayList.add(e(e10));
            }
            return arrayList;
        }

        public ContainingType b() {
            return this.f42720a;
        }

        public q c() {
            return this.f42722c;
        }

        public int d() {
            return this.f42723d.getNumber();
        }

        /* access modifiers changed from: package-private */
        public Object e(Object obj) {
            if (this.f42723d.getLiteJavaType() != z.c.ENUM) {
                return obj;
            }
            return i.f(this.f42725f, (Object) null, (Integer) obj);
        }

        /* access modifiers changed from: package-private */
        public Object f(Object obj) {
            if (this.f42723d.getLiteJavaType() == z.c.ENUM) {
                return Integer.valueOf(((j.a) obj).getNumber());
            }
            return obj;
        }
    }

    protected i() {
    }

    static Method e(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            String name = cls.getName();
            String valueOf = String.valueOf(str);
            StringBuilder sb2 = new StringBuilder(name.length() + 45 + valueOf.length());
            sb2.append("Generated message class \"");
            sb2.append(name);
            sb2.append("\" missing method \"");
            sb2.append(valueOf);
            sb2.append("\".");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    static Object f(Method method, Object obj, Object... objArr) {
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

    public static <ContainingType extends q, Type> f<ContainingType, Type> i(ContainingType containingtype, q qVar, j.b<?> bVar, int i10, z.b bVar2, boolean z10, Class cls) {
        return new f(containingtype, Collections.emptyList(), qVar, new e(bVar, i10, bVar2, true, z10), cls);
    }

    public static <ContainingType extends q, Type> f<ContainingType, Type> j(ContainingType containingtype, Type type, q qVar, j.b<?> bVar, int i10, z.b bVar2, Class cls) {
        return new f(containingtype, type, qVar, new e(bVar, i10, bVar2, false, false), cls);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <MessageType extends kotlin.reflect.jvm.internal.impl.protobuf.q> boolean l(kotlin.reflect.jvm.internal.impl.protobuf.h<kotlin.reflect.jvm.internal.impl.protobuf.i.e> r5, MessageType r6, kotlin.reflect.jvm.internal.impl.protobuf.e r7, kotlin.reflect.jvm.internal.impl.protobuf.f r8, kotlin.reflect.jvm.internal.impl.protobuf.g r9, int r10) throws java.io.IOException {
        /*
            int r0 = kotlin.reflect.jvm.internal.impl.protobuf.z.b(r10)
            int r1 = kotlin.reflect.jvm.internal.impl.protobuf.z.a(r10)
            kotlin.reflect.jvm.internal.impl.protobuf.i$f r6 = r9.b(r6, r1)
            r1 = 0
            r2 = 1
            if (r6 != 0) goto L_0x0013
        L_0x0010:
            r0 = 1
        L_0x0011:
            r3 = 0
            goto L_0x003d
        L_0x0013:
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r3 = r6.f42723d
            kotlin.reflect.jvm.internal.impl.protobuf.z$b r3 = r3.getLiteType()
            int r3 = kotlin.reflect.jvm.internal.impl.protobuf.h.l(r3, r1)
            if (r0 != r3) goto L_0x0021
            r0 = 0
            goto L_0x0011
        L_0x0021:
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r3 = r6.f42723d
            boolean r4 = r3.f42718d
            if (r4 == 0) goto L_0x0010
            kotlin.reflect.jvm.internal.impl.protobuf.z$b r3 = r3.f42717c
            boolean r3 = r3.isPackable()
            if (r3 == 0) goto L_0x0010
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r3 = r6.f42723d
            kotlin.reflect.jvm.internal.impl.protobuf.z$b r3 = r3.getLiteType()
            int r3 = kotlin.reflect.jvm.internal.impl.protobuf.h.l(r3, r2)
            if (r0 != r3) goto L_0x0010
            r0 = 0
            r3 = 1
        L_0x003d:
            if (r0 == 0) goto L_0x0044
            boolean r5 = r7.P(r10, r8)
            return r5
        L_0x0044:
            if (r3 == 0) goto L_0x0094
            int r8 = r7.A()
            int r8 = r7.j(r8)
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r9 = r6.f42723d
            kotlin.reflect.jvm.internal.impl.protobuf.z$b r9 = r9.getLiteType()
            kotlin.reflect.jvm.internal.impl.protobuf.z$b r10 = kotlin.reflect.jvm.internal.impl.protobuf.z.b.ENUM
            if (r9 != r10) goto L_0x0079
        L_0x0058:
            int r9 = r7.e()
            if (r9 <= 0) goto L_0x008f
            int r9 = r7.n()
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r10 = r6.f42723d
            kotlin.reflect.jvm.internal.impl.protobuf.j$b r10 = r10.c()
            kotlin.reflect.jvm.internal.impl.protobuf.j$a r9 = r10.findValueByNumber(r9)
            if (r9 != 0) goto L_0x006f
            return r2
        L_0x006f:
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r10 = r6.f42723d
            java.lang.Object r9 = r6.f(r9)
            r5.a(r10, r9)
            goto L_0x0058
        L_0x0079:
            int r9 = r7.e()
            if (r9 <= 0) goto L_0x008f
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r9 = r6.f42723d
            kotlin.reflect.jvm.internal.impl.protobuf.z$b r9 = r9.getLiteType()
            java.lang.Object r9 = kotlin.reflect.jvm.internal.impl.protobuf.h.u(r7, r9, r1)
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r10 = r6.f42723d
            r5.a(r10, r9)
            goto L_0x0079
        L_0x008f:
            r7.i(r8)
            goto L_0x0120
        L_0x0094:
            int[] r0 = kotlin.reflect.jvm.internal.impl.protobuf.i.a.f42706a
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r3 = r6.f42723d
            kotlin.reflect.jvm.internal.impl.protobuf.z$c r3 = r3.getLiteJavaType()
            int r3 = r3.ordinal()
            r0 = r0[r3]
            if (r0 == r2) goto L_0x00cb
            r9 = 2
            if (r0 == r9) goto L_0x00b2
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r8 = r6.f42723d
            kotlin.reflect.jvm.internal.impl.protobuf.z$b r8 = r8.getLiteType()
            java.lang.Object r7 = kotlin.reflect.jvm.internal.impl.protobuf.h.u(r7, r8, r1)
            goto L_0x0105
        L_0x00b2:
            int r7 = r7.n()
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r9 = r6.f42723d
            kotlin.reflect.jvm.internal.impl.protobuf.j$b r9 = r9.c()
            kotlin.reflect.jvm.internal.impl.protobuf.j$a r9 = r9.findValueByNumber(r7)
            if (r9 != 0) goto L_0x00c9
            r8.o0(r10)
            r8.y0(r7)
            return r2
        L_0x00c9:
            r7 = r9
            goto L_0x0105
        L_0x00cb:
            r8 = 0
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r10 = r6.f42723d
            boolean r10 = r10.isRepeated()
            if (r10 != 0) goto L_0x00e2
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r10 = r6.f42723d
            java.lang.Object r10 = r5.h(r10)
            kotlin.reflect.jvm.internal.impl.protobuf.q r10 = (kotlin.reflect.jvm.internal.impl.protobuf.q) r10
            if (r10 == 0) goto L_0x00e2
            kotlin.reflect.jvm.internal.impl.protobuf.q$a r8 = r10.toBuilder()
        L_0x00e2:
            if (r8 != 0) goto L_0x00ec
            kotlin.reflect.jvm.internal.impl.protobuf.q r8 = r6.c()
            kotlin.reflect.jvm.internal.impl.protobuf.q$a r8 = r8.newBuilderForType()
        L_0x00ec:
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r10 = r6.f42723d
            kotlin.reflect.jvm.internal.impl.protobuf.z$b r10 = r10.getLiteType()
            kotlin.reflect.jvm.internal.impl.protobuf.z$b r0 = kotlin.reflect.jvm.internal.impl.protobuf.z.b.GROUP
            if (r10 != r0) goto L_0x00fe
            int r10 = r6.d()
            r7.r(r10, r8, r9)
            goto L_0x0101
        L_0x00fe:
            r7.v(r8, r9)
        L_0x0101:
            kotlin.reflect.jvm.internal.impl.protobuf.q r7 = r8.build()
        L_0x0105:
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r8 = r6.f42723d
            boolean r8 = r8.isRepeated()
            if (r8 == 0) goto L_0x0117
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r8 = r6.f42723d
            java.lang.Object r6 = r6.f(r7)
            r5.a(r8, r6)
            goto L_0x0120
        L_0x0117:
            kotlin.reflect.jvm.internal.impl.protobuf.i$e r8 = r6.f42723d
            java.lang.Object r6 = r6.f(r7)
            r5.v(r8, r6)
        L_0x0120:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.i.l(kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.q, kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f, kotlin.reflect.jvm.internal.impl.protobuf.g, int):boolean");
    }

    public s<? extends q> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    /* access modifiers changed from: protected */
    public void h() {
    }

    /* access modifiers changed from: protected */
    public boolean k(e eVar, f fVar, g gVar, int i10) throws IOException {
        return eVar.P(i10, fVar);
    }

    public static abstract class d<MessageType extends d<MessageType>> extends i implements r {
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final h<e> f42710b;

        protected class a {

            /* renamed from: a  reason: collision with root package name */
            private final Iterator<Map.Entry<e, Object>> f42711a;

            /* renamed from: b  reason: collision with root package name */
            private Map.Entry<e, Object> f42712b;

            /* renamed from: c  reason: collision with root package name */
            private final boolean f42713c;

            /* synthetic */ a(d dVar, boolean z10, a aVar) {
                this(z10);
            }

            public void a(int i10, f fVar) throws IOException {
                while (true) {
                    Map.Entry<e, Object> entry = this.f42712b;
                    if (entry != null && entry.getKey().getNumber() < i10) {
                        e key = this.f42712b.getKey();
                        if (!this.f42713c || key.getLiteJavaType() != z.c.MESSAGE || key.isRepeated()) {
                            h.z(key, this.f42712b.getValue(), fVar);
                        } else {
                            fVar.f0(key.getNumber(), (q) this.f42712b.getValue());
                        }
                        if (this.f42711a.hasNext()) {
                            this.f42712b = this.f42711a.next();
                        } else {
                            this.f42712b = null;
                        }
                    } else {
                        return;
                    }
                }
            }

            private a(boolean z10) {
                Iterator<Map.Entry<e, Object>> p10 = d.this.f42710b.p();
                this.f42711a = p10;
                if (p10.hasNext()) {
                    this.f42712b = p10.next();
                }
                this.f42713c = z10;
            }
        }

        protected d() {
            this.f42710b = h.t();
        }

        private void u(f<MessageType, ?> fVar) {
            if (fVar.b() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        /* access modifiers changed from: protected */
        public void h() {
            this.f42710b.q();
        }

        /* access modifiers changed from: protected */
        public boolean k(e eVar, f fVar, g gVar, int i10) throws IOException {
            return i.l(this.f42710b, getDefaultInstanceForType(), eVar, fVar, gVar, i10);
        }

        /* access modifiers changed from: protected */
        public boolean n() {
            return this.f42710b.n();
        }

        /* access modifiers changed from: protected */
        public int o() {
            return this.f42710b.k();
        }

        public final <Type> Type p(f<MessageType, Type> fVar) {
            u(fVar);
            Object h10 = this.f42710b.h(fVar.f42723d);
            if (h10 == null) {
                return fVar.f42721b;
            }
            return fVar.a(h10);
        }

        public final <Type> Type q(f<MessageType, List<Type>> fVar, int i10) {
            u(fVar);
            return fVar.e(this.f42710b.i(fVar.f42723d, i10));
        }

        public final <Type> int r(f<MessageType, List<Type>> fVar) {
            u(fVar);
            return this.f42710b.j(fVar.f42723d);
        }

        public final <Type> boolean s(f<MessageType, Type> fVar) {
            u(fVar);
            return this.f42710b.m(fVar.f42723d);
        }

        /* access modifiers changed from: protected */
        public d<MessageType>.a t() {
            return new a(this, false, (a) null);
        }

        protected d(c<MessageType, ?> cVar) {
            this.f42710b = cVar.k();
        }
    }

    protected i(b bVar) {
    }
}
