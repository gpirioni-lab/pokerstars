package com.sumsub.sns.core.data.model.remote.response;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 +2\u00020\u0001:\u0002\b\nB7\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b%\u0010&BK\b\u0017\u0012\u0006\u0010'\u001a\u00020\u0015\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b%\u0010*J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0012\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ@\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\b\u0010\u0013J\t\u0010\u0014\u001a\u00020\tHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0019\u0012\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001bR\"\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0019\u0012\u0004\b!\u0010\u001d\u001a\u0004\b \u0010\u001bR\"\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010\"\u0012\u0004\b$\u0010\u001d\u001a\u0004\b#\u0010\u000e¨\u0006,"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/h;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "b", "c", "", "d", "()Ljava/lang/Boolean;", "workflowId", "runId", "runStatus", "levelChangePossible", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/sumsub/sns/core/data/model/remote/response/h;", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "getWorkflowId$annotations", "()V", "g", "getRunId$annotations", "i", "getRunStatus$annotations", "Ljava/lang/Boolean;", "e", "getLevelChangePossible$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class h {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f34108a;

    /* renamed from: b  reason: collision with root package name */
    private final String f34109b;

    /* renamed from: c  reason: collision with root package name */
    private final String f34110c;

    /* renamed from: d  reason: collision with root package name */
    private final Boolean f34111d;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/WorkflowStatus.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/h;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<h> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34112a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34113b;

        static {
            a aVar = new a();
            f34112a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.WorkflowStatus", aVar, 4);
            pluginGeneratedSerialDescriptor.k("workflowId", true);
            pluginGeneratedSerialDescriptor.k("runId", true);
            pluginGeneratedSerialDescriptor.k("runStatus", true);
            pluginGeneratedSerialDescriptor.k("levelChangePossible", true);
            f34113b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.remote.response.h deserialize(@org.jetbrains.annotations.NotNull yn.e r14) {
            /*
                r13 = this;
                kotlinx.serialization.descriptors.f r0 = r13.getDescriptor()
                yn.c r14 = r14.b(r0)
                boolean r1 = r14.o()
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 0
                r6 = 1
                if (r1 == 0) goto L_0x002c
                kotlinx.serialization.internal.e2 r1 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r5 = r14.p(r0, r5, r1, r4)
                java.lang.Object r6 = r14.p(r0, r6, r1, r4)
                java.lang.Object r1 = r14.p(r0, r3, r1, r4)
                kotlinx.serialization.internal.i r3 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r2 = r14.p(r0, r2, r3, r4)
                r3 = 15
                r4 = 15
                goto L_0x0073
            L_0x002c:
                r7 = r4
                r8 = r7
                r9 = r8
                r1 = 0
                r10 = 1
            L_0x0031:
                if (r10 == 0) goto L_0x006e
                int r11 = r14.n(r0)
                r12 = -1
                if (r11 == r12) goto L_0x006c
                if (r11 == 0) goto L_0x0063
                if (r11 == r6) goto L_0x005a
                if (r11 == r3) goto L_0x0051
                if (r11 != r2) goto L_0x004b
                kotlinx.serialization.internal.i r11 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r9 = r14.p(r0, r2, r11, r9)
                r1 = r1 | 8
                goto L_0x0031
            L_0x004b:
                wn.r r14 = new wn.r
                r14.<init>((int) r11)
                throw r14
            L_0x0051:
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r14.p(r0, r3, r11, r8)
                r1 = r1 | 4
                goto L_0x0031
            L_0x005a:
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r7 = r14.p(r0, r6, r11, r7)
                r1 = r1 | 2
                goto L_0x0031
            L_0x0063:
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r4 = r14.p(r0, r5, r11, r4)
                r1 = r1 | 1
                goto L_0x0031
            L_0x006c:
                r10 = 0
                goto L_0x0031
            L_0x006e:
                r5 = r4
                r6 = r7
                r2 = r9
                r4 = r1
                r1 = r8
            L_0x0073:
                r14.c(r0)
                com.sumsub.sns.core.data.model.remote.response.h r14 = new com.sumsub.sns.core.data.model.remote.response.h
                java.lang.String r5 = (java.lang.String) r5
                java.lang.String r6 = (java.lang.String) r6
                r7 = r1
                java.lang.String r7 = (java.lang.String) r7
                r8 = r2
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                r9 = 0
                r3 = r14
                r3.<init>((int) r4, (java.lang.String) r5, (java.lang.String) r6, (java.lang.String) r7, (java.lang.Boolean) r8, (kotlinx.serialization.internal.z1) r9)
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.h.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.response.h");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(i.f43529a)};
        }

        @NotNull
        public f getDescriptor() {
            return f34113b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull h hVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            h.a(hVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/h$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/h;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<h> serializer() {
            return a.f34112a;
        }
    }

    public h() {
        this((String) null, (String) null, (String) null, (Boolean) null, 15, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ h(int i10, String str, String str2, String str3, Boolean bool, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34112a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f34108a = null;
        } else {
            this.f34108a = str;
        }
        if ((i10 & 2) == 0) {
            this.f34109b = null;
        } else {
            this.f34109b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f34110c = null;
        } else {
            this.f34110c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f34111d = null;
        } else {
            this.f34111d = bool;
        }
    }

    public static /* synthetic */ h a(h hVar, String str, String str2, String str3, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hVar.f34108a;
        }
        if ((i10 & 2) != 0) {
            str2 = hVar.f34109b;
        }
        if ((i10 & 4) != 0) {
            str3 = hVar.f34110c;
        }
        if ((i10 & 8) != 0) {
            bool = hVar.f34111d;
        }
        return hVar.a(str, str2, str3, bool);
    }

    public static final void a(@NotNull h hVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || hVar.f34108a != null) {
            dVar.i(fVar, 0, e2.f43502a, hVar.f34108a);
        }
        if (dVar.z(fVar, 1) || hVar.f34109b != null) {
            dVar.i(fVar, 1, e2.f43502a, hVar.f34109b);
        }
        if (dVar.z(fVar, 2) || hVar.f34110c != null) {
            dVar.i(fVar, 2, e2.f43502a, hVar.f34110c);
        }
        if (dVar.z(fVar, 3) || hVar.f34111d != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 3, i.f43529a, hVar.f34111d);
        }
    }

    public static /* synthetic */ void f() {
    }

    public static /* synthetic */ void h() {
    }

    public static /* synthetic */ void j() {
    }

    public static /* synthetic */ void l() {
    }

    @NotNull
    public final h a(String str, String str2, String str3, Boolean bool) {
        return new h(str, str2, str3, bool);
    }

    public final String a() {
        return this.f34108a;
    }

    public final String b() {
        return this.f34109b;
    }

    public final String c() {
        return this.f34110c;
    }

    public final Boolean d() {
        return this.f34111d;
    }

    public final Boolean e() {
        return this.f34111d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.a(this.f34108a, hVar.f34108a) && Intrinsics.a(this.f34109b, hVar.f34109b) && Intrinsics.a(this.f34110c, hVar.f34110c) && Intrinsics.a(this.f34111d, hVar.f34111d);
    }

    public final String g() {
        return this.f34109b;
    }

    public int hashCode() {
        String str = this.f34108a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f34109b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34110c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.f34111d;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return hashCode3 + i10;
    }

    public final String i() {
        return this.f34110c;
    }

    public final String k() {
        return this.f34108a;
    }

    @NotNull
    public String toString() {
        return "WorkflowStatus(workflowId=" + this.f34108a + ", runId=" + this.f34109b + ", runStatus=" + this.f34110c + ", levelChangePossible=" + this.f34111d + ')';
    }

    public h(String str, String str2, String str3, Boolean bool) {
        this.f34108a = str;
        this.f34109b = str2;
        this.f34110c = str3;
        this.f34111d = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(String str, String str2, String str3, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : bool);
    }
}
