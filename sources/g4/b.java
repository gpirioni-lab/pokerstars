package g4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004HÖ\u0001¨\u0006\r"}, d2 = {"Lg4/b;", "Lg4/g;", "", "toString", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class b extends g {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public static final b f11507a = new b();

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class a implements Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            if (parcel.readInt() != 0) {
                return b.f11507a;
            }
            return null;
        }

        @NotNull
        public final Object[] newArray(int i10) {
            return new b[i10];
        }
    }

    private b() {
        super((DefaultConstructorMarker) null);
    }

    public int describeContents() {
        return 0;
    }

    @NotNull
    public String toString() {
        return "coil.size.OriginalSize";
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeInt(1);
    }
}
