package com.sumsub.sentry;

import com.sumsub.sentry.h0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 %2\u00020\u0001:\u0002\b\u0012B=\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001e\u0010\u001fBQ\b\u0017\u0012\u0006\u0010!\u001a\u00020 \u0012\u0010\b\u0001\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0016\b\u0001\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b\u001e\u0010$J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R(\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\b\u0010\fR.\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0019\u0012\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001a\u0010\u001b¨\u0006&"}, d2 = {"Lcom/sumsub/sentry/i0;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Lcom/sumsub/sentry/h0;", "Ljava/util/List;", "()Ljava/util/List;", "getFrames$annotations", "()V", "frames", "", "", "b", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "getRegisters$annotations", "registers", "", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "getSnapshot$annotations", "snapshot", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class i0 {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final List<h0> f32866a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f32867b;

    /* renamed from: c  reason: collision with root package name */
    private final Boolean f32868c;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SentryStackTrace.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/i0;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements kotlinx.serialization.internal.i0<i0> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32869a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32870b;

        static {
            a aVar = new a();
            f32869a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SentryStackTrace", aVar, 3);
            pluginGeneratedSerialDescriptor.k("frames", true);
            pluginGeneratedSerialDescriptor.k("registers", true);
            pluginGeneratedSerialDescriptor.k("snapshot", true);
            f32870b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.i0 deserialize(@org.jetbrains.annotations.NotNull yn.e r12) {
            /*
                r11 = this;
                kotlinx.serialization.descriptors.f r0 = r11.getDescriptor()
                yn.c r12 = r12.b(r0)
                boolean r1 = r12.o()
                r2 = 0
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L_0x0032
                kotlinx.serialization.internal.f r1 = new kotlinx.serialization.internal.f
                com.sumsub.sentry.h0$a r6 = com.sumsub.sentry.h0.a.f32860a
                r1.<init>(r6)
                java.lang.Object r1 = r12.p(r0, r4, r1, r2)
                kotlinx.serialization.internal.v0 r4 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                r4.<init>(r6, r6)
                java.lang.Object r4 = r12.p(r0, r5, r4, r2)
                kotlinx.serialization.internal.i r5 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r2 = r12.p(r0, r3, r5, r2)
                r3 = 7
                r3 = r4
                r4 = 7
                goto L_0x0076
            L_0x0032:
                r1 = r2
                r6 = r1
                r7 = 0
                r8 = 1
            L_0x0036:
                if (r8 == 0) goto L_0x0072
                int r9 = r12.n(r0)
                r10 = -1
                if (r9 == r10) goto L_0x0070
                if (r9 == 0) goto L_0x0062
                if (r9 == r5) goto L_0x0054
                if (r9 != r3) goto L_0x004e
                kotlinx.serialization.internal.i r9 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r6 = r12.p(r0, r3, r9, r6)
                r7 = r7 | 4
                goto L_0x0036
            L_0x004e:
                wn.r r12 = new wn.r
                r12.<init>((int) r9)
                throw r12
            L_0x0054:
                kotlinx.serialization.internal.v0 r9 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r10 = kotlinx.serialization.internal.e2.f43502a
                r9.<init>(r10, r10)
                java.lang.Object r1 = r12.p(r0, r5, r9, r1)
                r7 = r7 | 2
                goto L_0x0036
            L_0x0062:
                kotlinx.serialization.internal.f r9 = new kotlinx.serialization.internal.f
                com.sumsub.sentry.h0$a r10 = com.sumsub.sentry.h0.a.f32860a
                r9.<init>(r10)
                java.lang.Object r2 = r12.p(r0, r4, r9, r2)
                r7 = r7 | 1
                goto L_0x0036
            L_0x0070:
                r8 = 0
                goto L_0x0036
            L_0x0072:
                r3 = r1
                r1 = r2
                r2 = r6
                r4 = r7
            L_0x0076:
                r12.c(r0)
                com.sumsub.sentry.i0 r12 = new com.sumsub.sentry.i0
                r5 = r1
                java.util.List r5 = (java.util.List) r5
                r6 = r3
                java.util.Map r6 = (java.util.Map) r6
                r7 = r2
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                r8 = 0
                r3 = r12
                r3.<init>((int) r4, (java.util.List) r5, (java.util.Map) r6, (java.lang.Boolean) r7, (kotlinx.serialization.internal.z1) r8)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.i0.a.deserialize(yn.e):com.sumsub.sentry.i0");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(new kotlinx.serialization.internal.f(h0.a.f32860a)), xn.a.t(new v0(e2Var, e2Var)), xn.a.t(i.f43529a)};
        }

        @NotNull
        public f getDescriptor() {
            return f32870b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull i0 i0Var) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            i0.a(i0Var, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/i0$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/i0;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<i0> serializer() {
            return a.f32869a;
        }
    }

    public i0() {
        this((List) null, (Map) null, (Boolean) null, 7, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ i0(int i10, List list, Map map, Boolean bool, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32869a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f32866a = null;
        } else {
            this.f32866a = list;
        }
        if ((i10 & 2) == 0) {
            this.f32867b = null;
        } else {
            this.f32867b = map;
        }
        if ((i10 & 4) == 0) {
            this.f32868c = null;
        } else {
            this.f32868c = bool;
        }
    }

    public static final void a(@NotNull i0 i0Var, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || i0Var.f32866a != null) {
            dVar.i(fVar, 0, new kotlinx.serialization.internal.f(h0.a.f32860a), i0Var.f32866a);
        }
        if (dVar.z(fVar, 1) || i0Var.f32867b != null) {
            e2 e2Var = e2.f43502a;
            dVar.i(fVar, 1, new v0(e2Var, e2Var), i0Var.f32867b);
        }
        if (dVar.z(fVar, 2) || i0Var.f32868c != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 2, i.f43529a, i0Var.f32868c);
        }
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    public final Map<String, String> c() {
        return this.f32867b;
    }

    public final Boolean e() {
        return this.f32868c;
    }

    public i0(List<h0> list, Map<String, String> map, Boolean bool) {
        this.f32866a = list;
        this.f32867b = map;
        this.f32868c = bool;
    }

    public final List<h0> a() {
        return this.f32866a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0(List list, Map map, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : bool);
    }
}
