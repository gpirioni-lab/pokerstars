package na;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000 #2\u00020\u0001:\u0001\nB1\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0018\u001a\u00020\u0013\u0012\u0006\u0010\u001e\u001a\u00020\t\u0012\u0006\u0010\u001f\u001a\u00020\t\u0012\u0006\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b \u0010!B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b \u0010\"J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0014\u0010\f\u001a\u00020\t8\u0002XD¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\n\u0010\u0017¨\u0006$"}, d2 = {"Lna/a;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", "flags", "", "writeToParcel", "describeContents", "", "a", "J", "DEFAULT_RANGE", "Lna/l;", "b", "Lna/l;", "e", "()Lna/l;", "type", "", "c", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "title", "()J", "minDate", "maxDate", "f", "dateFormat", "minDateInMilliSeconds", "maxDateInMilliSeconds", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public final class a implements Parcelable {
    public static final C0395a CREATOR = new C0395a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final long f27141a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l f27142b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f27143c;

    /* renamed from: d  reason: collision with root package name */
    private final long f27144d;

    /* renamed from: e  reason: collision with root package name */
    private final long f27145e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f27146f;

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lna/a$a;", "Landroid/os/Parcelable$Creator;", "Lna/a;", "Landroid/os/Parcel;", "parcel", "a", "", "size", "", "b", "(I)[Lna/a;", "<init>", "()V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: na.a$a  reason: collision with other inner class name */
    public static final class C0395a implements Parcelable.Creator<a> {
        private C0395a() {
        }

        public /* synthetic */ C0395a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public a createFromParcel(@NotNull Parcel parcel) {
            return new a(parcel, (DefaultConstructorMarker) null);
        }

        @NotNull
        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public /* synthetic */ a(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @NotNull
    public final String a() {
        return this.f27146f;
    }

    public final long b() {
        return this.f27145e;
    }

    public final long c() {
        return this.f27144d;
    }

    @NotNull
    public final String d() {
        return this.f27143c;
    }

    public int describeContents() {
        return 0;
    }

    @NotNull
    public final l e() {
        return this.f27142b;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeInt(this.f27142b.ordinal());
        parcel.writeString(this.f27143c);
        parcel.writeLong(this.f27144d);
        parcel.writeLong(this.f27145e);
        parcel.writeString(this.f27146f);
    }

    public a(@NotNull String str, @NotNull String str2, long j10, long j11, @NotNull String str3) {
        l lVar;
        this.f27141a = 4730400000000L;
        if (str.hashCode() == 108280125 && str.equals(SessionDescription.ATTR_RANGE)) {
            lVar = l.RANGE;
        } else {
            lVar = l.SINGLE;
        }
        this.f27142b = lVar;
        this.f27143c = str2;
        this.f27144d = j10;
        if (j11 < j10) {
            this.f27145e = j10 + 4730400000000L;
        } else {
            this.f27145e = j11;
        }
        this.f27146f = str3;
    }

    private a(Parcel parcel) {
        this.f27141a = 4730400000000L;
        this.f27142b = l.values()[parcel.readInt()];
        String readString = parcel.readString();
        this.f27143c = readString == null ? "" : readString;
        this.f27144d = parcel.readLong();
        this.f27145e = parcel.readLong();
        String readString2 = parcel.readString();
        if (readString2 == null) {
            Intrinsics.j();
        }
        this.f27146f = readString2;
    }
}
