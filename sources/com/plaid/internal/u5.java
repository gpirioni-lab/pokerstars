package com.plaid.internal;

import com.google.gson.annotations.SerializedName;
import com.plaid.internal.v5;
import com.plaid.internal.w5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@j
public final class u5 {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final b f23366g = new b();
    @SerializedName("_id")
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f23367a;
    @SerializedName("meta")

    /* renamed from: b  reason: collision with root package name */
    private final w5 f23368b;
    @SerializedName("type")

    /* renamed from: c  reason: collision with root package name */
    private final String f23369c;
    @SerializedName("subtype")

    /* renamed from: d  reason: collision with root package name */
    private final String f23370d;
    @SerializedName("verification_status")

    /* renamed from: e  reason: collision with root package name */
    private final String f23371e;
    @SerializedName("balance")

    /* renamed from: f  reason: collision with root package name */
    private final v5 f23372f;

    public static final class a implements i0<u5> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f23373a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f23374b;

        static {
            a aVar = new a();
            f23373a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.url.LinkAccountResponseAccount", aVar, 6);
            pluginGeneratedSerialDescriptor.k("_id", true);
            pluginGeneratedSerialDescriptor.k("meta", true);
            pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, true);
            pluginGeneratedSerialDescriptor.k("subtype", true);
            pluginGeneratedSerialDescriptor.k("verification_status", true);
            pluginGeneratedSerialDescriptor.k("balance", true);
            f23374b = pluginGeneratedSerialDescriptor;
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{e2Var, xn.a.t(w5.a.f23528a), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(v5.a.f23445a)};
        }

        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object deserialize(yn.e r17) {
            /*
                r16 = this;
                kotlinx.serialization.descriptors.f r0 = f23374b
                r1 = r17
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 5
                r4 = 3
                r5 = 4
                r6 = 2
                r7 = 0
                r8 = 1
                r9 = 0
                if (r2 == 0) goto L_0x003a
                java.lang.String r2 = r1.m(r0, r7)
                com.plaid.internal.w5$a r7 = com.plaid.internal.w5.a.f23528a
                java.lang.Object r7 = r1.p(r0, r8, r7, r9)
                kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r6 = r1.p(r0, r6, r8, r9)
                java.lang.Object r4 = r1.p(r0, r4, r8, r9)
                java.lang.Object r5 = r1.p(r0, r5, r8, r9)
                com.plaid.internal.v5$a r8 = com.plaid.internal.v5.a.f23445a
                java.lang.Object r3 = r1.p(r0, r3, r8, r9)
                r8 = 63
                r10 = r2
                r9 = 63
                goto L_0x0090
            L_0x003a:
                r10 = r9
                r11 = r10
                r12 = r11
                r13 = r12
                r14 = r13
                r2 = 0
                r15 = 1
            L_0x0041:
                if (r15 == 0) goto L_0x0089
                int r7 = r1.n(r0)
                switch(r7) {
                    case -1: goto L_0x0086;
                    case 0: goto L_0x007e;
                    case 1: goto L_0x0074;
                    case 2: goto L_0x006b;
                    case 3: goto L_0x0062;
                    case 4: goto L_0x0059;
                    case 5: goto L_0x0050;
                    default: goto L_0x004a;
                }
            L_0x004a:
                wn.r r0 = new wn.r
                r0.<init>((int) r7)
                throw r0
            L_0x0050:
                com.plaid.internal.v5$a r7 = com.plaid.internal.v5.a.f23445a
                java.lang.Object r9 = r1.p(r0, r3, r7, r9)
                r2 = r2 | 32
                goto L_0x007c
            L_0x0059:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r10 = r1.p(r0, r5, r7, r10)
                r2 = r2 | 16
                goto L_0x007c
            L_0x0062:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r11 = r1.p(r0, r4, r7, r11)
                r2 = r2 | 8
                goto L_0x007c
            L_0x006b:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r12 = r1.p(r0, r6, r7, r12)
                r2 = r2 | 4
                goto L_0x007c
            L_0x0074:
                com.plaid.internal.w5$a r7 = com.plaid.internal.w5.a.f23528a
                java.lang.Object r13 = r1.p(r0, r8, r7, r13)
                r2 = r2 | 2
            L_0x007c:
                r7 = 0
                goto L_0x0041
            L_0x007e:
                r7 = 0
                java.lang.String r14 = r1.m(r0, r7)
                r2 = r2 | 1
                goto L_0x0041
            L_0x0086:
                r7 = 0
                r15 = 0
                goto L_0x0041
            L_0x0089:
                r3 = r9
                r5 = r10
                r4 = r11
                r6 = r12
                r7 = r13
                r10 = r14
                r9 = r2
            L_0x0090:
                r1.c(r0)
                com.plaid.internal.u5 r0 = new com.plaid.internal.u5
                r11 = r7
                com.plaid.internal.w5 r11 = (com.plaid.internal.w5) r11
                r12 = r6
                java.lang.String r12 = (java.lang.String) r12
                r13 = r4
                java.lang.String r13 = (java.lang.String) r13
                r14 = r5
                java.lang.String r14 = (java.lang.String) r14
                r15 = r3
                com.plaid.internal.v5 r15 = (com.plaid.internal.v5) r15
                r8 = r0
                r8.<init>((int) r9, (java.lang.String) r10, (com.plaid.internal.w5) r11, (java.lang.String) r12, (java.lang.String) r13, (java.lang.String) r14, (com.plaid.internal.v5) r15)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.u5.a.deserialize(yn.e):java.lang.Object");
        }

        @NotNull
        public f getDescriptor() {
            return f23374b;
        }

        public void serialize(yn.f fVar, Object obj) {
            f fVar2 = f23374b;
            d b10 = fVar.b(fVar2);
            u5.a((u5) obj, b10, fVar2);
            b10.c(fVar2);
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    public static final class b {
    }

    public u5() {
        this((String) null, (w5) null, (String) null, (String) null, (String) null, (v5) null, 63);
    }

    public /* synthetic */ u5(int i10, String str, w5 w5Var, String str2, String str3, String str4, v5 v5Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f23373a.getDescriptor());
        }
        this.f23367a = (i10 & 1) == 0 ? "" : str;
        if ((i10 & 2) == 0) {
            this.f23368b = null;
        } else {
            this.f23368b = w5Var;
        }
        if ((i10 & 4) == 0) {
            this.f23369c = null;
        } else {
            this.f23369c = str2;
        }
        if ((i10 & 8) == 0) {
            this.f23370d = null;
        } else {
            this.f23370d = str3;
        }
        if ((i10 & 16) == 0) {
            this.f23371e = null;
        } else {
            this.f23371e = str4;
        }
        if ((i10 & 32) == 0) {
            this.f23372f = null;
        } else {
            this.f23372f = v5Var;
        }
    }

    public static final void a(@NotNull u5 u5Var, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || !Intrinsics.a(u5Var.f23367a, "")) {
            dVar.y(fVar, 0, u5Var.f23367a);
        }
        if (dVar.z(fVar, 1) || u5Var.f23368b != null) {
            dVar.i(fVar, 1, w5.a.f23528a, u5Var.f23368b);
        }
        if (dVar.z(fVar, 2) || u5Var.f23369c != null) {
            dVar.i(fVar, 2, e2.f43502a, u5Var.f23369c);
        }
        if (dVar.z(fVar, 3) || u5Var.f23370d != null) {
            dVar.i(fVar, 3, e2.f43502a, u5Var.f23370d);
        }
        if (dVar.z(fVar, 4) || u5Var.f23371e != null) {
            dVar.i(fVar, 4, e2.f43502a, u5Var.f23371e);
        }
        if (dVar.z(fVar, 5) || u5Var.f23372f != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 5, v5.a.f23445a, u5Var.f23372f);
        }
    }

    public final w5 b() {
        return this.f23368b;
    }

    public final String c() {
        return this.f23370d;
    }

    public final String d() {
        return this.f23369c;
    }

    public final String e() {
        return this.f23371e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u5)) {
            return false;
        }
        u5 u5Var = (u5) obj;
        return Intrinsics.a(this.f23367a, u5Var.f23367a) && Intrinsics.a(this.f23368b, u5Var.f23368b) && Intrinsics.a(this.f23369c, u5Var.f23369c) && Intrinsics.a(this.f23370d, u5Var.f23370d) && Intrinsics.a(this.f23371e, u5Var.f23371e) && Intrinsics.a(this.f23372f, u5Var.f23372f);
    }

    @NotNull
    public final String f() {
        return this.f23367a;
    }

    public int hashCode() {
        int hashCode = this.f23367a.hashCode() * 31;
        w5 w5Var = this.f23368b;
        int i10 = 0;
        int hashCode2 = (hashCode + (w5Var == null ? 0 : w5Var.hashCode())) * 31;
        String str = this.f23369c;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f23370d;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f23371e;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        v5 v5Var = this.f23372f;
        if (v5Var != null) {
            i10 = v5Var.hashCode();
        }
        return hashCode5 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkAccountResponseAccount(_id=");
        a10.append(this.f23367a);
        a10.append(", meta=");
        a10.append(this.f23368b);
        a10.append(", type=");
        a10.append(this.f23369c);
        a10.append(", subtype=");
        a10.append(this.f23370d);
        a10.append(", verification_status=");
        a10.append(this.f23371e);
        a10.append(", balance=");
        a10.append(this.f23372f);
        a10.append(')');
        return a10.toString();
    }

    public u5(@NotNull String str, w5 w5Var, String str2, String str3, String str4, v5 v5Var) {
        this.f23367a = str;
        this.f23368b = w5Var;
        this.f23369c = str2;
        this.f23370d = str3;
        this.f23371e = str4;
        this.f23372f = v5Var;
    }

    public final v5 a() {
        return this.f23372f;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u5(String str, w5 w5Var, String str2, String str3, String str4, v5 v5Var, int i10) {
        this((i10 & 1) != 0 ? "" : null, (w5) null, (String) null, (String) null, (String) null, (v5) null);
    }
}
