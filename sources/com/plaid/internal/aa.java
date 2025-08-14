package com.plaid.internal;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.b1;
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
public final class aa implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<aa> CREATOR = new b();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f21489a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final String f21490b;

    /* renamed from: c  reason: collision with root package name */
    public final long f21491c;

    public static final class a implements i0<aa> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f21492a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f21493b;

        static {
            a aVar = new a();
            f21492a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.workflow.model.OutOfProcessChannelInfo", aVar, 3);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, false);
            pluginGeneratedSerialDescriptor.k("secret", false);
            pluginGeneratedSerialDescriptor.k("polling_interval_ms", false);
            f21493b = pluginGeneratedSerialDescriptor;
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{e2Var, e2Var, b1.f43468a};
        }

        public Object deserialize(e eVar) {
            long j10;
            String str;
            String str2;
            int i10;
            f fVar = f21493b;
            yn.c b10 = eVar.b(fVar);
            if (b10.o()) {
                str2 = b10.m(fVar, 0);
                str = b10.m(fVar, 1);
                j10 = b10.f(fVar, 2);
                i10 = 7;
            } else {
                String str3 = null;
                long j11 = 0;
                int i11 = 0;
                boolean z10 = true;
                String str4 = null;
                while (z10) {
                    int n10 = b10.n(fVar);
                    if (n10 == -1) {
                        z10 = false;
                    } else if (n10 == 0) {
                        str3 = b10.m(fVar, 0);
                        i11 |= 1;
                    } else if (n10 == 1) {
                        str4 = b10.m(fVar, 1);
                        i11 |= 2;
                    } else if (n10 == 2) {
                        j11 = b10.f(fVar, 2);
                        i11 |= 4;
                    } else {
                        throw new r(n10);
                    }
                }
                str2 = str3;
                i10 = i11;
                str = str4;
                j10 = j11;
            }
            b10.c(fVar);
            return new aa(i10, str2, str, j10);
        }

        @NotNull
        public f getDescriptor() {
            return f21493b;
        }

        public void serialize(yn.f fVar, Object obj) {
            aa aaVar = (aa) obj;
            f fVar2 = f21493b;
            d b10 = fVar.b(fVar2);
            b10.y(fVar2, 0, aaVar.f21489a);
            b10.y(fVar2, 1, aaVar.f21490b);
            b10.F(fVar2, 2, aaVar.f21491c);
            b10.c(fVar2);
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    public static final class b implements Parcelable.Creator<aa> {
        public Object createFromParcel(Parcel parcel) {
            return new aa(parcel.readString(), parcel.readString(), parcel.readLong());
        }

        public Object[] newArray(int i10) {
            return new aa[i10];
        }
    }

    public /* synthetic */ aa(int i10, String str, String str2, long j10) {
        if (7 != (i10 & 7)) {
            p1.a(i10, 7, a.f21492a.getDescriptor());
        }
        this.f21489a = str;
        this.f21490b = str2;
        this.f21491c = j10;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa)) {
            return false;
        }
        aa aaVar = (aa) obj;
        return Intrinsics.a(this.f21489a, aaVar.f21489a) && Intrinsics.a(this.f21490b, aaVar.f21490b) && this.f21491c == aaVar.f21491c;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.topics.d.a(this.f21491c) + b0.a(this.f21490b, this.f21489a.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("OutOfProcessChannelInfo(channelId=");
        a10.append(this.f21489a);
        a10.append(", channelSecret=");
        a10.append(this.f21490b);
        a10.append(", pollingInterval=");
        a10.append(this.f21491c);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f21489a);
        parcel.writeString(this.f21490b);
        parcel.writeLong(this.f21491c);
    }

    public aa(@NotNull String str, @NotNull String str2, long j10) {
        this.f21489a = str;
        this.f21490b = str2;
        this.f21491c = j10;
    }
}
