package com.plaid.internal;

import com.google.android.gms.common.internal.ImagesContract;
import com.plaid.internal.aa;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.r0;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import wn.r;
import yn.d;
import yn.e;

@j
public final class ha {

    /* renamed from: a  reason: collision with root package name */
    public final int f22248a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final String f22249b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final String f22250c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final aa f22251d;

    public static final class a implements i0<ha> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f22252a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f22253b;

        static {
            a aVar = new a();
            f22252a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.url.OutOfProcessWebviewFallbackJson", aVar, 4);
            pluginGeneratedSerialDescriptor.k("mode", false);
            pluginGeneratedSerialDescriptor.k(ImagesContract.URL, false);
            pluginGeneratedSerialDescriptor.k("webview_fallback_id", false);
            pluginGeneratedSerialDescriptor.k("channel_from_webview", false);
            f22253b = pluginGeneratedSerialDescriptor;
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{r0.f43577a, e2Var, e2Var, aa.a.f21492a};
        }

        public Object deserialize(e eVar) {
            String str;
            String str2;
            int i10;
            int i11;
            Object obj;
            f fVar = f22253b;
            yn.c b10 = eVar.b(fVar);
            Object obj2 = null;
            if (b10.o()) {
                int i12 = b10.i(fVar, 0);
                String m10 = b10.m(fVar, 1);
                String m11 = b10.m(fVar, 2);
                obj = b10.z(fVar, 3, aa.a.f21492a, null);
                i10 = i12;
                str = m11;
                str2 = m10;
                i11 = 15;
            } else {
                String str3 = null;
                String str4 = null;
                int i13 = 0;
                int i14 = 0;
                boolean z10 = true;
                while (z10) {
                    int n10 = b10.n(fVar);
                    if (n10 == -1) {
                        z10 = false;
                    } else if (n10 == 0) {
                        i13 = b10.i(fVar, 0);
                        i14 |= 1;
                    } else if (n10 == 1) {
                        str3 = b10.m(fVar, 1);
                        i14 |= 2;
                    } else if (n10 == 2) {
                        str4 = b10.m(fVar, 2);
                        i14 |= 4;
                    } else if (n10 == 3) {
                        obj2 = b10.z(fVar, 3, aa.a.f21492a, obj2);
                        i14 |= 8;
                    } else {
                        throw new r(n10);
                    }
                }
                i10 = i13;
                obj = obj2;
                i11 = i14;
                str2 = str3;
                str = str4;
            }
            b10.c(fVar);
            return new ha(i11, i10, str2, str, (aa) obj);
        }

        @NotNull
        public f getDescriptor() {
            return f22253b;
        }

        public void serialize(yn.f fVar, Object obj) {
            ha haVar = (ha) obj;
            f fVar2 = f22253b;
            d b10 = fVar.b(fVar2);
            b10.w(fVar2, 0, haVar.f22248a);
            b10.y(fVar2, 1, haVar.f22249b);
            b10.y(fVar2, 2, haVar.f22250c);
            b10.e(fVar2, 3, aa.a.f21492a, haVar.f22251d);
            b10.c(fVar2);
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    public /* synthetic */ ha(int i10, int i11, String str, String str2, aa aaVar) {
        if (15 != (i10 & 15)) {
            p1.a(i10, 15, a.f22252a.getDescriptor());
        }
        this.f22248a = i11;
        this.f22249b = str;
        this.f22250c = str2;
        this.f22251d = aaVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha)) {
            return false;
        }
        ha haVar = (ha) obj;
        return this.f22248a == haVar.f22248a && Intrinsics.a(this.f22249b, haVar.f22249b) && Intrinsics.a(this.f22250c, haVar.f22250c) && Intrinsics.a(this.f22251d, haVar.f22251d);
    }

    public int hashCode() {
        return this.f22251d.hashCode() + b0.a(this.f22250c, b0.a(this.f22249b, this.f22248a * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("OutOfProcessWebviewFallbackJson(mode=");
        a10.append(this.f22248a);
        a10.append(", url=");
        a10.append(this.f22249b);
        a10.append(", webviewFallbackId=");
        a10.append(this.f22250c);
        a10.append(", outOfProcessChannelInfo=");
        a10.append(this.f22251d);
        a10.append(')');
        return a10.toString();
    }
}
