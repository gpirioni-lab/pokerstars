package com.plaid.internal;

import com.google.gson.annotations.SerializedName;
import com.plaid.internal.f9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.a0;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@j
public final class v5 {
    @SerializedName("available")

    /* renamed from: a  reason: collision with root package name */
    private final Double f23441a;
    @SerializedName("current")

    /* renamed from: b  reason: collision with root package name */
    private final Double f23442b;
    @SerializedName("currency")

    /* renamed from: c  reason: collision with root package name */
    private final String f23443c;
    @SerializedName("localized")

    /* renamed from: d  reason: collision with root package name */
    private final f9 f23444d;

    public static final class a implements i0<v5> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f23445a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f23446b;

        static {
            a aVar = new a();
            f23445a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.url.LinkAccountResponseBalance", aVar, 4);
            pluginGeneratedSerialDescriptor.k("available", true);
            pluginGeneratedSerialDescriptor.k("current", true);
            pluginGeneratedSerialDescriptor.k("currency", true);
            pluginGeneratedSerialDescriptor.k("localized", true);
            f23446b = pluginGeneratedSerialDescriptor;
        }

        @NotNull
        public c<?>[] childSerializers() {
            a0 a0Var = a0.f43463a;
            return new c[]{xn.a.t(a0Var), xn.a.t(a0Var), xn.a.t(e2.f43502a), xn.a.t(f9.a.f22155a)};
        }

        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object deserialize(yn.e r14) {
            /*
                r13 = this;
                kotlinx.serialization.descriptors.f r0 = f23446b
                yn.c r14 = r14.b(r0)
                boolean r1 = r14.o()
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 0
                r6 = 1
                if (r1 == 0) goto L_0x002d
                kotlinx.serialization.internal.a0 r1 = kotlinx.serialization.internal.a0.f43463a
                java.lang.Object r5 = r14.p(r0, r5, r1, r4)
                java.lang.Object r1 = r14.p(r0, r6, r1, r4)
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r3 = r14.p(r0, r3, r6, r4)
                com.plaid.internal.f9$a r6 = com.plaid.internal.f9.a.f22155a
                java.lang.Object r2 = r14.p(r0, r2, r6, r4)
                r4 = 15
                r8 = r5
                r5 = 15
                goto L_0x0073
            L_0x002d:
                r1 = r4
                r7 = r1
                r8 = r7
                r9 = 0
                r10 = 1
            L_0x0032:
                if (r10 == 0) goto L_0x006f
                int r11 = r14.n(r0)
                r12 = -1
                if (r11 == r12) goto L_0x006d
                if (r11 == 0) goto L_0x0064
                if (r11 == r6) goto L_0x005b
                if (r11 == r3) goto L_0x0052
                if (r11 != r2) goto L_0x004c
                com.plaid.internal.f9$a r11 = com.plaid.internal.f9.a.f22155a
                java.lang.Object r4 = r14.p(r0, r2, r11, r4)
                r9 = r9 | 8
                goto L_0x0032
            L_0x004c:
                wn.r r14 = new wn.r
                r14.<init>((int) r11)
                throw r14
            L_0x0052:
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r1 = r14.p(r0, r3, r11, r1)
                r9 = r9 | 4
                goto L_0x0032
            L_0x005b:
                kotlinx.serialization.internal.a0 r11 = kotlinx.serialization.internal.a0.f43463a
                java.lang.Object r7 = r14.p(r0, r6, r11, r7)
                r9 = r9 | 2
                goto L_0x0032
            L_0x0064:
                kotlinx.serialization.internal.a0 r11 = kotlinx.serialization.internal.a0.f43463a
                java.lang.Object r8 = r14.p(r0, r5, r11, r8)
                r9 = r9 | 1
                goto L_0x0032
            L_0x006d:
                r10 = 0
                goto L_0x0032
            L_0x006f:
                r3 = r1
                r2 = r4
                r1 = r7
                r5 = r9
            L_0x0073:
                r14.c(r0)
                com.plaid.internal.v5 r14 = new com.plaid.internal.v5
                r6 = r8
                java.lang.Double r6 = (java.lang.Double) r6
                r7 = r1
                java.lang.Double r7 = (java.lang.Double) r7
                r8 = r3
                java.lang.String r8 = (java.lang.String) r8
                r9 = r2
                com.plaid.internal.f9 r9 = (com.plaid.internal.f9) r9
                r4 = r14
                r4.<init>((int) r5, (java.lang.Double) r6, (java.lang.Double) r7, (java.lang.String) r8, (com.plaid.internal.f9) r9)
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.v5.a.deserialize(yn.e):java.lang.Object");
        }

        @NotNull
        public f getDescriptor() {
            return f23446b;
        }

        public void serialize(yn.f fVar, Object obj) {
            f fVar2 = f23446b;
            d b10 = fVar.b(fVar2);
            v5.a((v5) obj, b10, fVar2);
            b10.c(fVar2);
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    public v5() {
        this((Double) null, (Double) null, (String) null, (f9) null, 15);
    }

    public /* synthetic */ v5(int i10, Double d10, Double d11, String str, f9 f9Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f23445a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f23441a = null;
        } else {
            this.f23441a = d10;
        }
        if ((i10 & 2) == 0) {
            this.f23442b = null;
        } else {
            this.f23442b = d11;
        }
        if ((i10 & 4) == 0) {
            this.f23443c = null;
        } else {
            this.f23443c = str;
        }
        if ((i10 & 8) == 0) {
            this.f23444d = null;
        } else {
            this.f23444d = f9Var;
        }
    }

    public static final void a(@NotNull v5 v5Var, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || v5Var.f23441a != null) {
            dVar.i(fVar, 0, a0.f43463a, v5Var.f23441a);
        }
        if (dVar.z(fVar, 1) || v5Var.f23442b != null) {
            dVar.i(fVar, 1, a0.f43463a, v5Var.f23442b);
        }
        if (dVar.z(fVar, 2) || v5Var.f23443c != null) {
            dVar.i(fVar, 2, e2.f43502a, v5Var.f23443c);
        }
        if (dVar.z(fVar, 3) || v5Var.f23444d != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 3, f9.a.f22155a, v5Var.f23444d);
        }
    }

    public final String b() {
        return this.f23443c;
    }

    public final Double c() {
        return this.f23442b;
    }

    public final f9 d() {
        return this.f23444d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v5)) {
            return false;
        }
        v5 v5Var = (v5) obj;
        return Intrinsics.a(this.f23441a, v5Var.f23441a) && Intrinsics.a(this.f23442b, v5Var.f23442b) && Intrinsics.a(this.f23443c, v5Var.f23443c) && Intrinsics.a(this.f23444d, v5Var.f23444d);
    }

    public int hashCode() {
        Double d10 = this.f23441a;
        int i10 = 0;
        int hashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.f23442b;
        int hashCode2 = (hashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str = this.f23443c;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        f9 f9Var = this.f23444d;
        if (f9Var != null) {
            i10 = f9Var.hashCode();
        }
        return hashCode3 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkAccountResponseBalance(available=");
        a10.append(this.f23441a);
        a10.append(", current=");
        a10.append(this.f23442b);
        a10.append(", currency=");
        a10.append(this.f23443c);
        a10.append(", localized=");
        a10.append(this.f23444d);
        a10.append(')');
        return a10.toString();
    }

    public v5(Double d10, Double d11, String str, f9 f9Var) {
        this.f23441a = d10;
        this.f23442b = d11;
        this.f23443c = str;
        this.f23444d = f9Var;
    }

    public final Double a() {
        return this.f23441a;
    }

    public /* synthetic */ v5(Double d10, Double d11, String str, f9 f9Var, int i10) {
        this((Double) null, (Double) null, (String) null, (f9) null);
    }
}
