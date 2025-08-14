package com.sumsub.sentry;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.sumsub.sentry.SentryItemType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 12\u00020\u0001:\u0002\b\nB;\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b+\u0010,BU\b\u0017\u0012\u0006\u0010-\u001a\u00020\u000e\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u000e\u0012\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b+\u00100J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u000f\u001a\u00020\u000eHÆ\u0003JA\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0014\u001a\u00020\u000eHÆ\u0001J\t\u0010\u0015\u001a\u00020\tHÖ\u0001J\t\u0010\u0016\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u001a\u0012\u0004\b \u0010\u001e\u001a\u0004\b\u001f\u0010\u001cR \u0010\u0012\u001a\u00020\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010!\u0012\u0004\b$\u0010\u001e\u001a\u0004\b\"\u0010#R\"\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u001a\u0012\u0004\b&\u0010\u001e\u001a\u0004\b%\u0010\u001cR \u0010\u0014\u001a\u00020\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010'\u0012\u0004\b*\u0010\u001e\u001a\u0004\b(\u0010)¨\u00062"}, d2 = {"Lcom/sumsub/sentry/y;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "b", "Lcom/sumsub/sentry/SentryItemType;", "c", "d", "", "e", "contentType", "fileName", "type", "attachmentType", "length", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "getContentType$annotations", "()V", "j", "getFileName$annotations", "Lcom/sumsub/sentry/SentryItemType;", "n", "()Lcom/sumsub/sentry/SentryItemType;", "getType$annotations", "f", "getAttachmentType$annotations", "I", "l", "()I", "getLength$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sentry/SentryItemType;Ljava/lang/String;I)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/sumsub/sentry/SentryItemType;Ljava/lang/String;ILkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class y {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f33009a;

    /* renamed from: b  reason: collision with root package name */
    private final String f33010b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final SentryItemType f33011c;

    /* renamed from: d  reason: collision with root package name */
    private final String f33012d;

    /* renamed from: e  reason: collision with root package name */
    private final int f33013e;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SentryEnvelopeItemHeader.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/y;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<y> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33014a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33015b;

        static {
            a aVar = new a();
            f33014a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SentryEnvelopeItemHeader", aVar, 5);
            pluginGeneratedSerialDescriptor.k(FirebaseAnalytics.Param.CONTENT_TYPE, true);
            pluginGeneratedSerialDescriptor.k("filename", true);
            pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
            pluginGeneratedSerialDescriptor.k("attachment_type", true);
            pluginGeneratedSerialDescriptor.k("length", false);
            f33015b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.y deserialize(@org.jetbrains.annotations.NotNull yn.e r17) {
            /*
                r16 = this;
                kotlinx.serialization.descriptors.f r0 = r16.getDescriptor()
                r1 = r17
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 3
                r4 = 4
                r5 = 2
                r6 = 0
                r7 = 0
                r8 = 1
                if (r2 == 0) goto L_0x0032
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r7 = r1.p(r0, r7, r2, r6)
                java.lang.Object r8 = r1.p(r0, r8, r2, r6)
                com.sumsub.sentry.SentryItemType$a r9 = com.sumsub.sentry.SentryItemType.a.f32720a
                java.lang.Object r5 = r1.z(r0, r5, r9, r6)
                java.lang.Object r2 = r1.p(r0, r3, r2, r6)
                int r3 = r1.i(r0, r4)
                r4 = 31
                r9 = r3
                goto L_0x0085
            L_0x0032:
                r9 = r6
                r10 = r9
                r11 = r10
                r12 = r11
                r2 = 0
                r6 = 0
                r13 = 1
            L_0x0039:
                if (r13 == 0) goto L_0x007f
                int r14 = r1.n(r0)
                r15 = -1
                if (r14 == r15) goto L_0x007d
                if (r14 == 0) goto L_0x0074
                if (r14 == r8) goto L_0x006b
                if (r14 == r5) goto L_0x0062
                if (r14 == r3) goto L_0x0059
                if (r14 != r4) goto L_0x0053
                int r2 = r1.i(r0, r4)
                r6 = r6 | 16
                goto L_0x0039
            L_0x0053:
                wn.r r0 = new wn.r
                r0.<init>((int) r14)
                throw r0
            L_0x0059:
                kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r12 = r1.p(r0, r3, r14, r12)
                r6 = r6 | 8
                goto L_0x0039
            L_0x0062:
                com.sumsub.sentry.SentryItemType$a r14 = com.sumsub.sentry.SentryItemType.a.f32720a
                java.lang.Object r11 = r1.z(r0, r5, r14, r11)
                r6 = r6 | 4
                goto L_0x0039
            L_0x006b:
                kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r10 = r1.p(r0, r8, r14, r10)
                r6 = r6 | 2
                goto L_0x0039
            L_0x0074:
                kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r9 = r1.p(r0, r7, r14, r9)
                r6 = r6 | 1
                goto L_0x0039
            L_0x007d:
                r13 = 0
                goto L_0x0039
            L_0x007f:
                r4 = r6
                r7 = r9
                r8 = r10
                r5 = r11
                r9 = r2
                r2 = r12
            L_0x0085:
                r1.c(r0)
                com.sumsub.sentry.y r0 = new com.sumsub.sentry.y
                r1 = r7
                java.lang.String r1 = (java.lang.String) r1
                r6 = r8
                java.lang.String r6 = (java.lang.String) r6
                r7 = r5
                com.sumsub.sentry.SentryItemType r7 = (com.sumsub.sentry.SentryItemType) r7
                r8 = r2
                java.lang.String r8 = (java.lang.String) r8
                r10 = 0
                r3 = r0
                r5 = r1
                r3.<init>((int) r4, (java.lang.String) r5, (java.lang.String) r6, (com.sumsub.sentry.SentryItemType) r7, (java.lang.String) r8, (int) r9, (kotlinx.serialization.internal.z1) r10)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.y.a.deserialize(yn.e):com.sumsub.sentry.y");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), SentryItemType.a.f32720a, xn.a.t(e2Var), r0.f43577a};
        }

        @NotNull
        public f getDescriptor() {
            return f33015b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull y yVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            y.a(yVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/y$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/y;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<y> serializer() {
            return a.f33014a;
        }
    }

    public /* synthetic */ y(int i10, String str, String str2, SentryItemType sentryItemType, String str3, int i11, z1 z1Var) {
        if (20 != (i10 & 20)) {
            p1.a(i10, 20, a.f33014a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f33009a = null;
        } else {
            this.f33009a = str;
        }
        if ((i10 & 2) == 0) {
            this.f33010b = null;
        } else {
            this.f33010b = str2;
        }
        this.f33011c = sentryItemType;
        if ((i10 & 8) == 0) {
            this.f33012d = null;
        } else {
            this.f33012d = str3;
        }
        this.f33013e = i11;
    }

    public static /* synthetic */ y a(y yVar, String str, String str2, SentryItemType sentryItemType, String str3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = yVar.f33009a;
        }
        if ((i11 & 2) != 0) {
            str2 = yVar.f33010b;
        }
        String str4 = str2;
        if ((i11 & 4) != 0) {
            sentryItemType = yVar.f33011c;
        }
        SentryItemType sentryItemType2 = sentryItemType;
        if ((i11 & 8) != 0) {
            str3 = yVar.f33012d;
        }
        String str5 = str3;
        if ((i11 & 16) != 0) {
            i10 = yVar.f33013e;
        }
        return yVar.a(str, str4, sentryItemType2, str5, i10);
    }

    public static final void a(@NotNull y yVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || yVar.f33009a != null) {
            dVar.i(fVar, 0, e2.f43502a, yVar.f33009a);
        }
        if (dVar.z(fVar, 1) || yVar.f33010b != null) {
            dVar.i(fVar, 1, e2.f43502a, yVar.f33010b);
        }
        dVar.e(fVar, 2, SentryItemType.a.f32720a, yVar.f33011c);
        if (dVar.z(fVar, 3) || yVar.f33012d != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 3, e2.f43502a, yVar.f33012d);
        }
        dVar.w(fVar, 4, yVar.f33013e);
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void i() {
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void m() {
    }

    public static /* synthetic */ void o() {
    }

    @NotNull
    public final y a(String str, String str2, @NotNull SentryItemType sentryItemType, String str3, int i10) {
        return new y(str, str2, sentryItemType, str3, i10);
    }

    public final String a() {
        return this.f33009a;
    }

    public final String b() {
        return this.f33010b;
    }

    @NotNull
    public final SentryItemType c() {
        return this.f33011c;
    }

    public final String d() {
        return this.f33012d;
    }

    public final int e() {
        return this.f33013e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.a(this.f33009a, yVar.f33009a) && Intrinsics.a(this.f33010b, yVar.f33010b) && this.f33011c == yVar.f33011c && Intrinsics.a(this.f33012d, yVar.f33012d) && this.f33013e == yVar.f33013e;
    }

    public final String f() {
        return this.f33012d;
    }

    public final String h() {
        return this.f33009a;
    }

    public int hashCode() {
        String str = this.f33009a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f33010b;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f33011c.hashCode()) * 31;
        String str3 = this.f33012d;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return ((hashCode2 + i10) * 31) + this.f33013e;
    }

    public final String j() {
        return this.f33010b;
    }

    public final int l() {
        return this.f33013e;
    }

    @NotNull
    public final SentryItemType n() {
        return this.f33011c;
    }

    @NotNull
    public String toString() {
        return "SentryEnvelopeItemHeader(contentType=" + this.f33009a + ", fileName=" + this.f33010b + ", type=" + this.f33011c + ", attachmentType=" + this.f33012d + ", length=" + this.f33013e + ')';
    }

    public y(String str, String str2, @NotNull SentryItemType sentryItemType, String str3, int i10) {
        this.f33009a = str;
        this.f33010b = str2;
        this.f33011c = sentryItemType;
        this.f33012d = str3;
        this.f33013e = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(String str, String str2, SentryItemType sentryItemType, String str3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, sentryItemType, (i11 & 8) != 0 ? null : str3, i10);
    }
}
