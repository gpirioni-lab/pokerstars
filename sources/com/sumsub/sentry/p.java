package com.sumsub.sentry;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000  2\u00020\u0001:\u0002\b\u000fB1\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0013¢\u0006\u0004\b\u0019\u0010\u001aBE\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0013\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0019\u0010\u001fJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R\"\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\n\u0012\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000bR\"\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u0012\u0004\b\u0011\u0010\r\u001a\u0004\b\u0010\u0010\u000bR(\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00138\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u0012\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/sumsub/sentry/p;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/String;", "()Ljava/lang/String;", "getFormatted$annotations", "()V", "formatted", "b", "c", "getMessage$annotations", "message", "", "Ljava/util/List;", "e", "()Ljava/util/List;", "getParams$annotations", "params", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class p {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f32946a;

    /* renamed from: b  reason: collision with root package name */
    private final String f32947b;

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f32948c;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/Message.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/p;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<p> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32949a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32950b;

        static {
            a aVar = new a();
            f32949a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.Message", aVar, 3);
            pluginGeneratedSerialDescriptor.k("formatted", true);
            pluginGeneratedSerialDescriptor.k(WebComponentsConstants.StarsWebConstants.MESSAGE, true);
            pluginGeneratedSerialDescriptor.k("params", true);
            f32950b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.p deserialize(@org.jetbrains.annotations.NotNull yn.e r12) {
            /*
                r11 = this;
                kotlinx.serialization.descriptors.f r0 = r11.getDescriptor()
                yn.c r12 = r12.b(r0)
                boolean r1 = r12.o()
                r2 = 0
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L_0x0028
                kotlinx.serialization.internal.e2 r1 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r4 = r12.p(r0, r4, r1, r2)
                java.lang.Object r5 = r12.p(r0, r5, r1, r2)
                kotlinx.serialization.internal.f r6 = new kotlinx.serialization.internal.f
                r6.<init>(r1)
                java.lang.Object r1 = r12.p(r0, r3, r6, r2)
                r2 = 7
                r3 = 7
                goto L_0x0068
            L_0x0028:
                r1 = r2
                r6 = r1
                r7 = r6
                r2 = 0
                r8 = 1
            L_0x002d:
                if (r8 == 0) goto L_0x0064
                int r9 = r12.n(r0)
                r10 = -1
                if (r9 == r10) goto L_0x0062
                if (r9 == 0) goto L_0x0059
                if (r9 == r5) goto L_0x0050
                if (r9 != r3) goto L_0x004a
                kotlinx.serialization.internal.f r9 = new kotlinx.serialization.internal.f
                kotlinx.serialization.internal.e2 r10 = kotlinx.serialization.internal.e2.f43502a
                r9.<init>(r10)
                java.lang.Object r7 = r12.p(r0, r3, r9, r7)
                r2 = r2 | 4
                goto L_0x002d
            L_0x004a:
                wn.r r12 = new wn.r
                r12.<init>((int) r9)
                throw r12
            L_0x0050:
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r6 = r12.p(r0, r5, r9, r6)
                r2 = r2 | 2
                goto L_0x002d
            L_0x0059:
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r1 = r12.p(r0, r4, r9, r1)
                r2 = r2 | 1
                goto L_0x002d
            L_0x0062:
                r8 = 0
                goto L_0x002d
            L_0x0064:
                r4 = r1
                r3 = r2
                r5 = r6
                r1 = r7
            L_0x0068:
                r12.c(r0)
                com.sumsub.sentry.p r12 = new com.sumsub.sentry.p
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String r5 = (java.lang.String) r5
                r6 = r1
                java.util.List r6 = (java.util.List) r6
                r7 = 0
                r2 = r12
                r2.<init>((int) r3, (java.lang.String) r4, (java.lang.String) r5, (java.util.List) r6, (kotlinx.serialization.internal.z1) r7)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.p.a.deserialize(yn.e):com.sumsub.sentry.p");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(e2Var))};
        }

        @NotNull
        public f getDescriptor() {
            return f32950b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull p pVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            p.a(pVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/p$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/p;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<p> serializer() {
            return a.f32949a;
        }
    }

    public p() {
        this((String) null, (String) null, (List) null, 7, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ p(int i10, String str, String str2, List list, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32949a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f32946a = null;
        } else {
            this.f32946a = str;
        }
        if ((i10 & 2) == 0) {
            this.f32947b = null;
        } else {
            this.f32947b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f32948c = null;
        } else {
            this.f32948c = list;
        }
    }

    public static final void a(@NotNull p pVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || pVar.f32946a != null) {
            dVar.i(fVar, 0, e2.f43502a, pVar.f32946a);
        }
        if (dVar.z(fVar, 1) || pVar.f32947b != null) {
            dVar.i(fVar, 1, e2.f43502a, pVar.f32947b);
        }
        if (dVar.z(fVar, 2) || pVar.f32948c != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 2, new kotlinx.serialization.internal.f(e2.f43502a), pVar.f32948c);
        }
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    public final String c() {
        return this.f32947b;
    }

    public final List<String> e() {
        return this.f32948c;
    }

    public p(String str, String str2, List<String> list) {
        this.f32946a = str;
        this.f32947b = str2;
        this.f32948c = list;
    }

    public final String a() {
        return this.f32946a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(String str, String str2, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : list);
    }
}
