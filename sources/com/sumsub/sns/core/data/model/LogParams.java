package com.sumsub.sns.core.data.model;

import androidx.annotation.Keep;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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

@Keep
@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\b\u0018\u0000 12\u00020\u0001:\u000223BW\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0016\u001a\u00020\t\u0012\u0006\u0010\u0017\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b+\u0010,Bk\b\u0017\u0012\u0006\u0010-\u001a\u00020\u001c\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b+\u00100J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\tHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u000e\u001a\u00020\tHÆ\u0003J\t\u0010\u000f\u001a\u00020\tHÆ\u0003J\t\u0010\u0010\u001a\u00020\tHÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\tHÆ\u0003J_\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\u001b\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001cHÖ\u0001J\u0013\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b$\u0010#R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b%\u0010#R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b&\u0010#R\u0017\u0010\u0016\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b'\u0010#R\u0017\u0010\u0017\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\u0018\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b)\u0010#R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b*\u0010#¨\u00064"}, d2 = {"Lcom/sumsub/sns/core/data/model/LogParams;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "write$Self", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "errorType", "location", "externalUserId", "fileName", "applicantId", "message", "kind", "stacktrace", "copy", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getErrorType", "()Ljava/lang/String;", "getLocation", "getExternalUserId", "getFileName", "getApplicantId", "getMessage", "getKind", "getStacktrace", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "a", "b", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class LogParams {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull
    private final String applicantId;
    @NotNull
    private final String errorType;
    private final String externalUserId;
    private final String fileName;
    @NotNull
    private final String kind;
    @NotNull
    private final String location;
    @NotNull
    private final String message;
    private final String stacktrace;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/LogParams.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/LogParams;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<LogParams> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33619a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33620b;

        static {
            a aVar = new a();
            f33619a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.LogParams", aVar, 8);
            pluginGeneratedSerialDescriptor.k("errorType", true);
            pluginGeneratedSerialDescriptor.k("location", false);
            pluginGeneratedSerialDescriptor.k("externalUserId", true);
            pluginGeneratedSerialDescriptor.k("fileName", true);
            pluginGeneratedSerialDescriptor.k("applicantId", false);
            pluginGeneratedSerialDescriptor.k(WebComponentsConstants.StarsWebConstants.MESSAGE, false);
            pluginGeneratedSerialDescriptor.k("kind", true);
            pluginGeneratedSerialDescriptor.k("stacktrace", true);
            f33620b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.LogParams deserialize(@org.jetbrains.annotations.NotNull yn.e r23) {
            /*
                r22 = this;
                kotlinx.serialization.descriptors.f r0 = r22.getDescriptor()
                r1 = r23
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 7
                r4 = 6
                r5 = 5
                r6 = 3
                r7 = 4
                r8 = 2
                r9 = 0
                r10 = 1
                r11 = 0
                if (r2 == 0) goto L_0x0049
                java.lang.String r2 = r1.m(r0, r9)
                java.lang.String r9 = r1.m(r0, r10)
                kotlinx.serialization.internal.e2 r10 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r1.p(r0, r8, r10, r11)
                java.lang.Object r6 = r1.p(r0, r6, r10, r11)
                java.lang.String r7 = r1.m(r0, r7)
                java.lang.String r5 = r1.m(r0, r5)
                java.lang.String r4 = r1.m(r0, r4)
                java.lang.Object r3 = r1.p(r0, r3, r10, r11)
                r10 = 255(0xff, float:3.57E-43)
                r13 = r2
                r19 = r4
                r18 = r5
                r17 = r7
                r14 = r9
                r12 = 255(0xff, float:3.57E-43)
                goto L_0x00b7
            L_0x0049:
                r9 = r11
                r12 = r9
                r13 = r12
                r14 = r13
                r15 = r14
                r16 = r15
                r17 = r16
                r2 = 0
                r18 = 1
            L_0x0055:
                if (r18 == 0) goto L_0x00ab
                int r10 = r1.n(r0)
                switch(r10) {
                    case -1: goto L_0x00a7;
                    case 0: goto L_0x009c;
                    case 1: goto L_0x0094;
                    case 2: goto L_0x008b;
                    case 3: goto L_0x0082;
                    case 4: goto L_0x007b;
                    case 5: goto L_0x0074;
                    case 6: goto L_0x006d;
                    case 7: goto L_0x0064;
                    default: goto L_0x005e;
                }
            L_0x005e:
                wn.r r0 = new wn.r
                r0.<init>((int) r10)
                throw r0
            L_0x0064:
                kotlinx.serialization.internal.e2 r10 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r9 = r1.p(r0, r3, r10, r9)
                r2 = r2 | 128(0x80, float:1.794E-43)
                goto L_0x00a9
            L_0x006d:
                java.lang.String r17 = r1.m(r0, r4)
                r2 = r2 | 64
                goto L_0x00a9
            L_0x0074:
                java.lang.String r16 = r1.m(r0, r5)
                r2 = r2 | 32
                goto L_0x00a9
            L_0x007b:
                java.lang.String r15 = r1.m(r0, r7)
                r2 = r2 | 16
                goto L_0x00a9
            L_0x0082:
                kotlinx.serialization.internal.e2 r10 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r14 = r1.p(r0, r6, r10, r14)
                r2 = r2 | 8
                goto L_0x00a9
            L_0x008b:
                kotlinx.serialization.internal.e2 r10 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r13 = r1.p(r0, r8, r10, r13)
                r2 = r2 | 4
                goto L_0x00a9
            L_0x0094:
                r10 = 1
                java.lang.String r12 = r1.m(r0, r10)
                r2 = r2 | 2
                goto L_0x0055
            L_0x009c:
                r10 = 1
                r11 = 0
                java.lang.String r19 = r1.m(r0, r11)
                r2 = r2 | 1
                r11 = r19
                goto L_0x0055
            L_0x00a7:
                r18 = 0
            L_0x00a9:
                r10 = 1
                goto L_0x0055
            L_0x00ab:
                r3 = r9
                r8 = r13
                r6 = r14
                r18 = r16
                r19 = r17
                r13 = r11
                r14 = r12
                r17 = r15
                r12 = r2
            L_0x00b7:
                r1.c(r0)
                com.sumsub.sns.core.data.model.LogParams r0 = new com.sumsub.sns.core.data.model.LogParams
                r15 = r8
                java.lang.String r15 = (java.lang.String) r15
                r16 = r6
                java.lang.String r16 = (java.lang.String) r16
                r20 = r3
                java.lang.String r20 = (java.lang.String) r20
                r21 = 0
                r11 = r0
                r11.<init>((int) r12, (java.lang.String) r13, (java.lang.String) r14, (java.lang.String) r15, (java.lang.String) r16, (java.lang.String) r17, (java.lang.String) r18, (java.lang.String) r19, (java.lang.String) r20, (kotlinx.serialization.internal.z1) r21)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.LogParams.a.deserialize(yn.e):com.sumsub.sns.core.data.model.LogParams");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{e2Var, e2Var, xn.a.t(e2Var), xn.a.t(e2Var), e2Var, e2Var, e2Var, xn.a.t(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f33620b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull LogParams logParams) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            LogParams.write$Self(logParams, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/LogParams$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/LogParams;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<LogParams> serializer() {
            return a.f33619a;
        }
    }

    public /* synthetic */ LogParams(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, z1 z1Var) {
        if (50 != (i10 & 50)) {
            p1.a(i10, 50, a.f33619a.getDescriptor());
        }
        this.errorType = (i10 & 1) == 0 ? "msdkError" : str;
        this.location = str2;
        if ((i10 & 4) == 0) {
            this.externalUserId = null;
        } else {
            this.externalUserId = str3;
        }
        if ((i10 & 8) == 0) {
            this.fileName = null;
        } else {
            this.fileName = str4;
        }
        this.applicantId = str5;
        this.message = str6;
        if ((i10 & 64) == 0) {
            this.kind = "sdk";
        } else {
            this.kind = str7;
        }
        if ((i10 & 128) == 0) {
            this.stacktrace = null;
        } else {
            this.stacktrace = str8;
        }
    }

    public static /* synthetic */ LogParams copy$default(LogParams logParams, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        LogParams logParams2 = logParams;
        int i11 = i10;
        return logParams.copy((i11 & 1) != 0 ? logParams2.errorType : str, (i11 & 2) != 0 ? logParams2.location : str2, (i11 & 4) != 0 ? logParams2.externalUserId : str3, (i11 & 8) != 0 ? logParams2.fileName : str4, (i11 & 16) != 0 ? logParams2.applicantId : str5, (i11 & 32) != 0 ? logParams2.message : str6, (i11 & 64) != 0 ? logParams2.kind : str7, (i11 & 128) != 0 ? logParams2.stacktrace : str8);
    }

    public static final void write$Self(@NotNull LogParams logParams, @NotNull d dVar, @NotNull f fVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = false;
        if (!dVar.z(fVar, 0) && Intrinsics.a(logParams.errorType, "msdkError")) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            dVar.y(fVar, 0, logParams.errorType);
        }
        dVar.y(fVar, 1, logParams.location);
        if (!dVar.z(fVar, 2) && logParams.externalUserId == null) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            dVar.i(fVar, 2, e2.f43502a, logParams.externalUserId);
        }
        if (!dVar.z(fVar, 3) && logParams.fileName == null) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            dVar.i(fVar, 3, e2.f43502a, logParams.fileName);
        }
        dVar.y(fVar, 4, logParams.applicantId);
        dVar.y(fVar, 5, logParams.message);
        if (!dVar.z(fVar, 6) && Intrinsics.a(logParams.kind, "sdk")) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z13) {
            dVar.y(fVar, 6, logParams.kind);
        }
        if (dVar.z(fVar, 7) || logParams.stacktrace != null) {
            z14 = true;
        }
        if (z14) {
            dVar.i(fVar, 7, e2.f43502a, logParams.stacktrace);
        }
    }

    @NotNull
    public final String component1() {
        return this.errorType;
    }

    @NotNull
    public final String component2() {
        return this.location;
    }

    public final String component3() {
        return this.externalUserId;
    }

    public final String component4() {
        return this.fileName;
    }

    @NotNull
    public final String component5() {
        return this.applicantId;
    }

    @NotNull
    public final String component6() {
        return this.message;
    }

    @NotNull
    public final String component7() {
        return this.kind;
    }

    public final String component8() {
        return this.stacktrace;
    }

    @NotNull
    public final LogParams copy(@NotNull String str, @NotNull String str2, String str3, String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, String str8) {
        return new LogParams(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogParams)) {
            return false;
        }
        LogParams logParams = (LogParams) obj;
        return Intrinsics.a(this.errorType, logParams.errorType) && Intrinsics.a(this.location, logParams.location) && Intrinsics.a(this.externalUserId, logParams.externalUserId) && Intrinsics.a(this.fileName, logParams.fileName) && Intrinsics.a(this.applicantId, logParams.applicantId) && Intrinsics.a(this.message, logParams.message) && Intrinsics.a(this.kind, logParams.kind) && Intrinsics.a(this.stacktrace, logParams.stacktrace);
    }

    @NotNull
    public final String getApplicantId() {
        return this.applicantId;
    }

    @NotNull
    public final String getErrorType() {
        return this.errorType;
    }

    public final String getExternalUserId() {
        return this.externalUserId;
    }

    public final String getFileName() {
        return this.fileName;
    }

    @NotNull
    public final String getKind() {
        return this.kind;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final String getStacktrace() {
        return this.stacktrace;
    }

    public int hashCode() {
        int hashCode = ((this.errorType.hashCode() * 31) + this.location.hashCode()) * 31;
        String str = this.externalUserId;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fileName;
        int hashCode3 = (((((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.applicantId.hashCode()) * 31) + this.message.hashCode()) * 31) + this.kind.hashCode()) * 31;
        String str3 = this.stacktrace;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode3 + i10;
    }

    @NotNull
    public String toString() {
        return "LogParams(errorType=" + this.errorType + ", location=" + this.location + ", externalUserId=" + this.externalUserId + ", fileName=" + this.fileName + ", applicantId=" + this.applicantId + ", message=" + this.message + ", kind=" + this.kind + ", stacktrace=" + this.stacktrace + ')';
    }

    public LogParams(@NotNull String str, @NotNull String str2, String str3, String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, String str8) {
        this.errorType = str;
        this.location = str2;
        this.externalUserId = str3;
        this.fileName = str4;
        this.applicantId = str5;
        this.message = str6;
        this.kind = str7;
        this.stacktrace = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LogParams(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r11 = this;
            r0 = r20
            r1 = r0 & 1
            if (r1 == 0) goto L_0x000a
            java.lang.String r1 = "msdkError"
            r3 = r1
            goto L_0x000b
        L_0x000a:
            r3 = r12
        L_0x000b:
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L_0x0012
            r5 = r2
            goto L_0x0013
        L_0x0012:
            r5 = r14
        L_0x0013:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0019
            r6 = r2
            goto L_0x001a
        L_0x0019:
            r6 = r15
        L_0x001a:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0022
            java.lang.String r1 = "sdk"
            r9 = r1
            goto L_0x0024
        L_0x0022:
            r9 = r18
        L_0x0024:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x002a
            r10 = r2
            goto L_0x002c
        L_0x002a:
            r10 = r19
        L_0x002c:
            r2 = r11
            r4 = r13
            r7 = r16
            r8 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.LogParams.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
