package le;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.privacysandbox.ads.adservices.topics.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class c implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<c> CREATOR = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f26828a;

    /* renamed from: b  reason: collision with root package name */
    private final long f26829b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f26830c;

    public static final class a implements Parcelable.Creator<c> {
        @NotNull
        /* renamed from: a */
        public final c createFromParcel(@NotNull Parcel parcel) {
            return new c(parcel.readString(), parcel.readLong(), parcel.readInt() != 0);
        }

        @NotNull
        /* renamed from: b */
        public final c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(@NotNull String str, long j10, boolean z10) {
        this.f26828a = str;
        this.f26829b = j10;
        this.f26830c = z10;
    }

    public final long a() {
        return this.f26829b;
    }

    @NotNull
    public final String b() {
        return this.f26828a;
    }

    public final boolean c() {
        return this.f26830c;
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
        return Intrinsics.a(this.f26828a, cVar.f26828a) && this.f26829b == cVar.f26829b && this.f26830c == cVar.f26830c;
    }

    public int hashCode() {
        int hashCode = ((this.f26828a.hashCode() * 31) + d.a(this.f26829b)) * 31;
        boolean z10 = this.f26830c;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        String str = this.f26828a;
        long j10 = this.f26829b;
        boolean z10 = this.f26830c;
        return "Avatar(title=" + str + ", imageId=" + j10 + ", isCustom=" + z10 + ")";
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f26828a);
        parcel.writeLong(this.f26829b);
        parcel.writeInt(this.f26830c ? 1 : 0);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, long j10, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, (i10 & 4) != 0 ? false : z10);
    }
}
