package le;

import android.os.Parcel;
import android.os.Parcelable;
import org.jetbrains.annotations.NotNull;

public final class g0 implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<g0> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final float f26875a;

    /* renamed from: b  reason: collision with root package name */
    private final float f26876b;

    /* renamed from: c  reason: collision with root package name */
    private final float f26877c;

    /* renamed from: d  reason: collision with root package name */
    private final float f26878d;

    public static final class a implements Parcelable.Creator<g0> {
        @NotNull
        /* renamed from: a */
        public final g0 createFromParcel(@NotNull Parcel parcel) {
            return new g0(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        }

        @NotNull
        /* renamed from: b */
        public final g0[] newArray(int i10) {
            return new g0[i10];
        }
    }

    public g0(float f10, float f11, float f12, float f13) {
        this.f26875a = f10;
        this.f26876b = f11;
        this.f26877c = f12;
        this.f26878d = f13;
    }

    public final float a() {
        return this.f26878d;
    }

    public final float b() {
        return this.f26877c;
    }

    public final float c() {
        return this.f26876b;
    }

    public final float d() {
        return this.f26875a;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Float.compare(this.f26875a, g0Var.f26875a) == 0 && Float.compare(this.f26876b, g0Var.f26876b) == 0 && Float.compare(this.f26877c, g0Var.f26877c) == 0 && Float.compare(this.f26878d, g0Var.f26878d) == 0;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.f26875a) * 31) + Float.floatToIntBits(this.f26876b)) * 31) + Float.floatToIntBits(this.f26877c)) * 31) + Float.floatToIntBits(this.f26878d);
    }

    @NotNull
    public String toString() {
        float f10 = this.f26875a;
        float f11 = this.f26876b;
        float f12 = this.f26877c;
        float f13 = this.f26878d;
        return "NgSizeScale(portraitScaleWidth=" + f10 + ", portraitScaleHeight=" + f11 + ", landscapeScaleWidth=" + f12 + ", landscapeScaleHeight=" + f13 + ")";
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeFloat(this.f26875a);
        parcel.writeFloat(this.f26876b);
        parcel.writeFloat(this.f26877c);
        parcel.writeFloat(this.f26878d);
    }
}
