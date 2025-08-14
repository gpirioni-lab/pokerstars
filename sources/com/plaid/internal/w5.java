package com.plaid.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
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
public final class w5 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final b f23525c = new b();
    @SerializedName("name")

    /* renamed from: a  reason: collision with root package name */
    private final String f23526a;
    @SerializedName("number")

    /* renamed from: b  reason: collision with root package name */
    private final String f23527b;

    public static final class a implements i0<w5> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f23528a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f23529b;

        static {
            a aVar = new a();
            f23528a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.url.LinkAccountResponseMeta", aVar, 2);
            pluginGeneratedSerialDescriptor.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
            pluginGeneratedSerialDescriptor.k("number", true);
            f23529b = pluginGeneratedSerialDescriptor;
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
            f fVar = f23529b;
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
            return new w5(i10, (String) obj, (String) obj2);
        }

        @NotNull
        public f getDescriptor() {
            return f23529b;
        }

        public void serialize(yn.f fVar, Object obj) {
            f fVar2 = f23529b;
            d b10 = fVar.b(fVar2);
            w5.a((w5) obj, b10, fVar2);
            b10.c(fVar2);
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    public static final class b {
    }

    public w5() {
        this((String) null, (String) null, 3);
    }

    public /* synthetic */ w5(int i10, String str, String str2) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f23528a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f23526a = null;
        } else {
            this.f23526a = str;
        }
        if ((i10 & 2) == 0) {
            this.f23527b = null;
        } else {
            this.f23527b = str2;
        }
    }

    public static final void a(@NotNull w5 w5Var, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || w5Var.f23526a != null) {
            dVar.i(fVar, 0, e2.f43502a, w5Var.f23526a);
        }
        if (dVar.z(fVar, 1) || w5Var.f23527b != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 1, e2.f43502a, w5Var.f23527b);
        }
    }

    public final String b() {
        return this.f23527b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w5)) {
            return false;
        }
        w5 w5Var = (w5) obj;
        return Intrinsics.a(this.f23526a, w5Var.f23526a) && Intrinsics.a(this.f23527b, w5Var.f23527b);
    }

    public int hashCode() {
        String str = this.f23526a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f23527b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkAccountResponseMeta(name=");
        a10.append(this.f23526a);
        a10.append(", number=");
        a10.append(this.f23527b);
        a10.append(')');
        return a10.toString();
    }

    public w5(String str, String str2) {
        this.f23526a = str;
        this.f23527b = str2;
    }

    public final String a() {
        return this.f23526a;
    }

    public /* synthetic */ w5(String str, String str2, int i10) {
        this((String) null, (String) null);
    }
}
