package com.sumsub.sentry;

import com.sumsub.sentry.d0;
import com.sumsub.sentry.s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001d2\u00020\u0001:\u0002\b\u0010B\"\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000fø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017B6\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u001cJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R+\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\b\u0010\n\u0012\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000bR\"\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\r\u001a\u0004\b\u0012\u0010\u0013\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sentry/w;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Lcom/sumsub/sentry/d0;", "Ljava/lang/String;", "()Ljava/lang/String;", "getEventId-Chs0R2U$annotations", "()V", "eventId", "Lcom/sumsub/sentry/s;", "b", "Lcom/sumsub/sentry/s;", "c", "()Lcom/sumsub/sentry/s;", "getSdkVersion$annotations", "sdkVersion", "<init>", "(Ljava/lang/String;Lcom/sumsub/sentry/s;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/sumsub/sentry/s;Lkotlinx/serialization/internal/z1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class w {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f33002a;

    /* renamed from: b  reason: collision with root package name */
    private final s f33003b;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SentryEnvelopeHeader.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/w;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<w> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33004a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33005b;

        static {
            a aVar = new a();
            f33004a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SentryEnvelopeHeader", aVar, 2);
            pluginGeneratedSerialDescriptor.k("event_id", true);
            pluginGeneratedSerialDescriptor.k("sdk", true);
            f33005b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.w deserialize(@org.jetbrains.annotations.NotNull yn.e r11) {
            /*
                r10 = this;
                kotlinx.serialization.descriptors.f r0 = r10.getDescriptor()
                yn.c r11 = r11.b(r0)
                boolean r1 = r11.o()
                r2 = 0
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L_0x0020
                com.sumsub.sentry.d0$a r1 = com.sumsub.sentry.d0.a.f32801a
                java.lang.Object r1 = r11.p(r0, r3, r1, r2)
                com.sumsub.sentry.s$a r3 = com.sumsub.sentry.s.a.f32978a
                java.lang.Object r3 = r11.p(r0, r4, r3, r2)
                r4 = 3
                r5 = 3
                goto L_0x004d
            L_0x0020:
                r1 = r2
                r5 = r1
                r6 = 0
                r7 = 1
            L_0x0024:
                if (r7 == 0) goto L_0x004b
                int r8 = r11.n(r0)
                r9 = -1
                if (r8 == r9) goto L_0x0049
                if (r8 == 0) goto L_0x0040
                if (r8 != r4) goto L_0x003a
                com.sumsub.sentry.s$a r8 = com.sumsub.sentry.s.a.f32978a
                java.lang.Object r5 = r11.p(r0, r4, r8, r5)
                r6 = r6 | 2
                goto L_0x0024
            L_0x003a:
                wn.r r11 = new wn.r
                r11.<init>((int) r8)
                throw r11
            L_0x0040:
                com.sumsub.sentry.d0$a r8 = com.sumsub.sentry.d0.a.f32801a
                java.lang.Object r1 = r11.p(r0, r3, r8, r1)
                r6 = r6 | 1
                goto L_0x0024
            L_0x0049:
                r7 = 0
                goto L_0x0024
            L_0x004b:
                r3 = r5
                r5 = r6
            L_0x004d:
                r11.c(r0)
                com.sumsub.sentry.w r11 = new com.sumsub.sentry.w
                com.sumsub.sentry.d0 r1 = (com.sumsub.sentry.d0) r1
                if (r1 == 0) goto L_0x005a
                java.lang.String r2 = r1.b()
            L_0x005a:
                r6 = r2
                r7 = r3
                com.sumsub.sentry.s r7 = (com.sumsub.sentry.s) r7
                r8 = 0
                r9 = 0
                r4 = r11
                r4.<init>(r5, r6, r7, r8, r9)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.w.a.deserialize(yn.e):com.sumsub.sentry.w");
        }

        @NotNull
        public c<?>[] childSerializers() {
            return new c[]{xn.a.t(d0.a.f32801a), xn.a.t(s.a.f32978a)};
        }

        @NotNull
        public f getDescriptor() {
            return f33005b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull w wVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            w.a(wVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/w$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/w;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<w> serializer() {
            return a.f33004a;
        }
    }

    private w(int i10, String str, s sVar, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f33004a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f33002a = null;
        } else {
            this.f33002a = str;
        }
        if ((i10 & 2) == 0) {
            this.f33003b = null;
        } else {
            this.f33003b = sVar;
        }
    }

    public /* synthetic */ w(int i10, String str, s sVar, z1 z1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, sVar, z1Var);
    }

    public /* synthetic */ w(String str, s sVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, sVar);
    }

    public static final void a(@NotNull w wVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || wVar.f33002a != null) {
            d0.a aVar = d0.a.f32801a;
            String str = wVar.f33002a;
            dVar.i(fVar, 0, aVar, str != null ? d0.a(str) : null);
        }
        if (dVar.z(fVar, 1) || wVar.f33003b != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 1, s.a.f32978a, wVar.f33003b);
        }
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void d() {
    }

    public final s c() {
        return this.f33003b;
    }

    private w(String str, s sVar) {
        this.f33002a = str;
        this.f33003b = sVar;
    }

    public final String a() {
        return this.f33002a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(String str, s sVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : sVar, (DefaultConstructorMarker) null);
    }
}
