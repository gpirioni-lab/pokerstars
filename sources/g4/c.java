package g4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u001a"}, d2 = {"Lg4/c;", "Lg4/g;", "", "a", "b", "", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "I", "getWidth", "()I", "width", "getHeight", "height", "<init>", "(II)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class c extends g {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final int f11508a;

    /* renamed from: b  reason: collision with root package name */
    private final int f11509b;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class a implements Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            return new c(parcel.readInt(), parcel.readInt());
        }

        @NotNull
        public final Object[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(int i10, int i11) {
        super((DefaultConstructorMarker) null);
        boolean z10;
        this.f11508a = i10;
        this.f11509b = i11;
        if (i10 <= 0 || i11 <= 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            throw new IllegalArgumentException("Width and height must be > 0.".toString());
        }
    }

    public final int a() {
        return this.f11508a;
    }

    public final int b() {
        return this.f11509b;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f11508a == cVar.f11508a && this.f11509b == cVar.f11509b;
    }

    public final int getHeight() {
        return this.f11509b;
    }

    public final int getWidth() {
        return this.f11508a;
    }

    public int hashCode() {
        return (this.f11508a * 31) + this.f11509b;
    }

    @NotNull
    public String toString() {
        return "PixelSize(width=" + this.f11508a + ", height=" + this.f11509b + ")";
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeInt(this.f11508a);
        parcel.writeInt(this.f11509b);
    }
}
