package com.plaid.internal;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import wn.r;
import yn.d;
import yn.e;

@j
public final class f9 {
    @SerializedName("available")

    /* renamed from: a  reason: collision with root package name */
    private final String f22153a;
    @SerializedName("current")

    /* renamed from: b  reason: collision with root package name */
    private final String f22154b;

    public static final class a implements i0<f9> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f22155a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f22156b;

        static {
            a aVar = new a();
            f22155a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.url.LocalizedLinkAccountResponseBalance", aVar, 2);
            pluginGeneratedSerialDescriptor.k("available", true);
            pluginGeneratedSerialDescriptor.k("current", true);
            f22156b = pluginGeneratedSerialDescriptor;
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var)};
        }

        public Object deserialize(e eVar) {
            Object obj;
            int i10;
            Object obj2;
            f fVar = f22156b;
            yn.c b10 = eVar.b(fVar);
            Object obj3 = null;
            if (b10.o()) {
                e2 e2Var = e2.f43502a;
                obj = b10.p(fVar, 0, e2Var, null);
                obj2 = b10.p(fVar, 1, e2Var, null);
                i10 = 3;
            } else {
                Object obj4 = null;
                int i11 = 0;
                boolean z10 = true;
                while (z10) {
                    int n10 = b10.n(fVar);
                    if (n10 == -1) {
                        z10 = false;
                    } else if (n10 == 0) {
                        obj4 = b10.p(fVar, 0, e2.f43502a, obj4);
                        i11 |= 1;
                    } else if (n10 == 1) {
                        obj3 = b10.p(fVar, 1, e2.f43502a, obj3);
                        i11 |= 2;
                    } else {
                        throw new r(n10);
                    }
                }
                obj = obj4;
                obj2 = obj3;
                i10 = i11;
            }
            b10.c(fVar);
            return new f9(i10, (String) obj, (String) obj2);
        }

        @NotNull
        public f getDescriptor() {
            return f22156b;
        }

        public void serialize(yn.f fVar, Object obj) {
            f fVar2 = f22156b;
            d b10 = fVar.b(fVar2);
            f9.a((f9) obj, b10, fVar2);
            b10.c(fVar2);
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    public f9() {
        this((String) null, (String) null, 3);
    }

    public /* synthetic */ f9(int i10, String str, String str2) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f22155a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f22153a = null;
        } else {
            this.f22153a = str;
        }
        if ((i10 & 2) == 0) {
            this.f22154b = null;
        } else {
            this.f22154b = str2;
        }
    }

    public static final void a(@NotNull f9 f9Var, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || f9Var.f22153a != null) {
            dVar.i(fVar, 0, e2.f43502a, f9Var.f22153a);
        }
        if (dVar.z(fVar, 1) || f9Var.f22154b != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 1, e2.f43502a, f9Var.f22154b);
        }
    }

    public final String b() {
        return this.f22154b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f9)) {
            return false;
        }
        f9 f9Var = (f9) obj;
        return Intrinsics.a(this.f22153a, f9Var.f22153a) && Intrinsics.a(this.f22154b, f9Var.f22154b);
    }

    public int hashCode() {
        String str = this.f22153a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f22154b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LocalizedLinkAccountResponseBalance(available=");
        a10.append(this.f22153a);
        a10.append(", current=");
        a10.append(this.f22154b);
        a10.append(')');
        return a10.toString();
    }

    public f9(String str, String str2) {
        this.f22153a = str;
        this.f22154b = str2;
    }

    public final String a() {
        return this.f22153a;
    }

    public /* synthetic */ f9(String str, String str2, int i10) {
        this((String) null, (String) null);
    }
}
