package com.sumsub.sns.core.data.source.applicant.remote;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\u000e\u001a\u00020\tHÖ\u0001J\u0019\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\tHÖ\u0001R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/f;", "Landroid/os/Parcelable;", "", "value", "", "a", "(Ljava/lang/Double;)Z", "", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "D", "d", "()D", "min", "b", "c", "max", "<init>", "(DD)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class f implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final double f34195a;

    /* renamed from: b  reason: collision with root package name */
    private final double f34196b;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<f> {
        @NotNull
        /* renamed from: a */
        public final f createFromParcel(@NotNull Parcel parcel) {
            return new f(parcel.readDouble(), parcel.readDouble());
        }

        @NotNull
        /* renamed from: a */
        public final f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public f(double d10, double d11) {
        this.f34195a = d10;
        this.f34196b = d11;
    }

    public final boolean a(Double d10) {
        if (d10 == null) {
            return false;
        }
        return l.b(this.f34195a, this.f34196b).contains(d10);
    }

    public final double c() {
        return this.f34196b;
    }

    public final double d() {
        return this.f34195a;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.a(Double.valueOf(this.f34195a), Double.valueOf(fVar.f34195a)) && Intrinsics.a(Double.valueOf(this.f34196b), Double.valueOf(fVar.f34196b));
    }

    public int hashCode() {
        return (Double.doubleToLongBits(this.f34195a) * 31) + Double.doubleToLongBits(this.f34196b);
    }

    @NotNull
    public String toString() {
        return "DoubleRange(min=" + this.f34195a + ", max=" + this.f34196b + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeDouble(this.f34195a);
        parcel.writeDouble(this.f34196b);
    }
}
