package com.sumsub.sentry;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import wn.r;
import yn.c;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001d2\u00020\u0001:\u0002\b\u0014B+\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f¢\u0006\u0004\b\u0016\u0010\u0017B;\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0016\u0010\u001cJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J%\u0010\b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\b\u0010\u000eJ\u0010\u0010\b\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fR\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u001c\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sentry/j0;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/StackTraceElement;", "elements", "", "Lcom/sumsub/sentry/h0;", "([Ljava/lang/StackTraceElement;)Ljava/util/List;", "", "className", "", "Ljava/util/List;", "inAppExcludes", "b", "inAppIncludes", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class j0 {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f32883a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f32884b;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SentryStackTraceFactory.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/j0;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<j0> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32885a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32886b;

        static {
            a aVar = new a();
            f32885a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SentryStackTraceFactory", aVar, 2);
            pluginGeneratedSerialDescriptor.k("inAppExcludes", true);
            pluginGeneratedSerialDescriptor.k("inAppIncludes", true);
            f32886b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public j0 deserialize(@NotNull e eVar) {
            int i10;
            Object obj;
            Object obj2;
            f descriptor = getDescriptor();
            c b10 = eVar.b(descriptor);
            if (b10.o()) {
                e2 e2Var = e2.f43502a;
                obj2 = b10.p(descriptor, 0, new kotlinx.serialization.internal.f(e2Var), null);
                obj = b10.p(descriptor, 1, new kotlinx.serialization.internal.f(e2Var), null);
                i10 = 3;
            } else {
                obj2 = null;
                Object obj3 = null;
                int i11 = 0;
                boolean z10 = true;
                while (z10) {
                    int n10 = b10.n(descriptor);
                    if (n10 == -1) {
                        z10 = false;
                    } else if (n10 == 0) {
                        obj2 = b10.p(descriptor, 0, new kotlinx.serialization.internal.f(e2.f43502a), obj2);
                        i11 |= 1;
                    } else if (n10 == 1) {
                        obj3 = b10.p(descriptor, 1, new kotlinx.serialization.internal.f(e2.f43502a), obj3);
                        i11 |= 2;
                    } else {
                        throw new r(n10);
                    }
                }
                obj = obj3;
                i10 = i11;
            }
            b10.c(descriptor);
            return new j0(i10, (List) obj2, (List) obj, (z1) null);
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new wn.c[]{xn.a.t(new kotlinx.serialization.internal.f(e2Var)), xn.a.t(new kotlinx.serialization.internal.f(e2Var))};
        }

        @NotNull
        public f getDescriptor() {
            return f32886b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull j0 j0Var) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            j0.a(j0Var, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/j0$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/j0;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<j0> serializer() {
            return a.f32885a;
        }
    }

    public j0() {
        this((List) null, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ j0(int i10, List list, List list2, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32885a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f32883a = null;
        } else {
            this.f32883a = list;
        }
        if ((i10 & 2) == 0) {
            this.f32884b = null;
        } else {
            this.f32884b = list2;
        }
    }

    public static final void a(@NotNull j0 j0Var, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || j0Var.f32883a != null) {
            dVar.i(fVar, 0, new kotlinx.serialization.internal.f(e2.f43502a), j0Var.f32883a);
        }
        if (dVar.z(fVar, 1) || j0Var.f32884b != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 1, new kotlinx.serialization.internal.f(e2.f43502a), j0Var.f32884b);
        }
    }

    public j0(List<String> list, List<String> list2) {
        this.f32883a = list;
        this.f32884b = list2;
    }

    public final List<h0> a(StackTraceElement[] stackTraceElementArr) {
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        if (stackTraceElementArr2 != null) {
            if (!(stackTraceElementArr2.length == 0)) {
                ArrayList arrayList = new ArrayList();
                Iterator a10 = kotlin.jvm.internal.c.a(stackTraceElementArr);
                while (a10.hasNext()) {
                    StackTraceElement stackTraceElement = (StackTraceElement) a10.next();
                    String className = stackTraceElement.getClassName();
                    boolean a11 = a(className);
                    String methodName = stackTraceElement.getMethodName();
                    String fileName = stackTraceElement.getFileName();
                    Integer valueOf = Integer.valueOf(stackTraceElement.getLineNumber());
                    h0 h0Var = r6;
                    h0 h0Var2 = new h0((List) null, (List) null, (Map) null, (List) null, fileName, methodName, className, valueOf.intValue() >= 0 ? valueOf : null, (Integer) null, (String) null, (String) null, Boolean.valueOf(a11), (String) null, Boolean.valueOf(stackTraceElement.isNativeMethod()), (String) null, (String) null, (String) null, (String) null, (String) null, 513807, (DefaultConstructorMarker) null);
                    arrayList.add(h0Var);
                }
                y.R(arrayList);
                return arrayList;
            }
        }
        return null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0035 A[LOOP:1: B:18:0x0035->B:21:0x0045, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 == 0) goto L_0x0048
            int r1 = r7.length()
            r2 = 0
            if (r1 != 0) goto L_0x000c
            r1 = 1
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            if (r1 == 0) goto L_0x0010
            goto L_0x0048
        L_0x0010:
            java.util.List<java.lang.String> r1 = r6.f32884b
            r3 = 0
            r4 = 2
            if (r1 == 0) goto L_0x002d
            java.util.Iterator r1 = r1.iterator()
        L_0x001a:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x002d
            java.lang.Object r5 = r1.next()
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = kotlin.text.r.R(r7, r5, r2, r4, r3)
            if (r5 == 0) goto L_0x001a
            return r0
        L_0x002d:
            java.util.List<java.lang.String> r0 = r6.f32883a
            if (r0 == 0) goto L_0x0047
            java.util.Iterator r0 = r0.iterator()
        L_0x0035:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0047
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = kotlin.text.r.R(r7, r1, r2, r4, r3)
            if (r1 == 0) goto L_0x0035
        L_0x0047:
            return r2
        L_0x0048:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.j0.a(java.lang.String):boolean");
    }
}
