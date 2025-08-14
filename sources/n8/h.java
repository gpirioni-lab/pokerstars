package n8;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\b\u0018\u0000 %2\u00020\u0001:\u0001\u0010B?\u0012\u0006\u0010\u0014\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\b\u0010!\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\"\u0010#B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010$J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003R\u0017\u0010\u0014\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u0019\u0010 \u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001c\u0010\u001fR\u0019\u0010!\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0010\u0010\u001a¨\u0006&"}, d2 = {"Ln8/h;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", "flags", "", "writeToParcel", "describeContents", "", "toString", "hashCode", "", "other", "", "equals", "a", "Z", "b", "()Z", "bold", "e", "italic", "c", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "textColor", "d", "borderColor", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "borderRadius", "backgroundColor", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class h implements Parcelable {
    @NotNull
    public static final a CREATOR = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final boolean f18757a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f18758b;

    /* renamed from: c  reason: collision with root package name */
    private final String f18759c;

    /* renamed from: d  reason: collision with root package name */
    private final String f18760d;

    /* renamed from: e  reason: collision with root package name */
    private final Integer f18761e;

    /* renamed from: f  reason: collision with root package name */
    private final String f18762f;

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Ln8/h$a;", "Landroid/os/Parcelable$Creator;", "Ln8/h;", "Landroid/os/Parcel;", "parcel", "a", "", "size", "", "b", "(I)[Ln8/h;", "", "HEX_FORMATTER", "Ljava/lang/String;", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements Parcelable.Creator<h> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public h createFromParcel(@NotNull Parcel parcel) {
            return new h(parcel);
        }

        @NotNull
        /* renamed from: b */
        public h[] newArray(int i10) {
            return new h[i10];
        }
    }

    public h(boolean z10, boolean z11, String str, String str2, Integer num, String str3) {
        this.f18757a = z10;
        this.f18758b = z11;
        this.f18759c = str;
        this.f18760d = str2;
        this.f18761e = num;
        this.f18762f = str3;
    }

    public final String a() {
        return this.f18762f;
    }

    public final boolean b() {
        return this.f18757a;
    }

    public final String c() {
        return this.f18760d;
    }

    public final Integer d() {
        return this.f18761e;
    }

    public int describeContents() {
        return 0;
    }

    public final boolean e() {
        return this.f18758b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f18757a == hVar.f18757a && this.f18758b == hVar.f18758b && Intrinsics.a(this.f18759c, hVar.f18759c) && Intrinsics.a(this.f18760d, hVar.f18760d) && Intrinsics.a(this.f18761e, hVar.f18761e) && Intrinsics.a(this.f18762f, hVar.f18762f);
    }

    public final String f() {
        return this.f18759c;
    }

    public int hashCode() {
        boolean z10 = this.f18757a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f18758b;
        if (!z12) {
            z11 = z12;
        }
        int i11 = (i10 + (z11 ? 1 : 0)) * 31;
        String str = this.f18759c;
        int i12 = 0;
        int hashCode = (i11 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f18760d;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f18761e;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.f18762f;
        if (str3 != null) {
            i12 = str3.hashCode();
        }
        return hashCode3 + i12;
    }

    @NotNull
    public String toString() {
        return "QuickReplyStyle(bold=" + this.f18757a + ", italic=" + this.f18758b + ", textColor=" + this.f18759c + ", borderColor=" + this.f18760d + ", borderRadius=" + this.f18761e + ", backgroundColor=" + this.f18762f + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        int i11;
        parcel.writeByte(this.f18757a ? (byte) 1 : 0);
        parcel.writeByte(this.f18758b ? (byte) 1 : 0);
        parcel.writeString(this.f18759c);
        parcel.writeString(this.f18760d);
        Integer num = this.f18761e;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        parcel.writeInt(i11);
        parcel.writeString(this.f18762f);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public h(@org.jetbrains.annotations.NotNull android.os.Parcel r11) {
        /*
            r10 = this;
            byte r0 = r11.readByte()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x000a
            r4 = 1
            goto L_0x000b
        L_0x000a:
            r4 = 0
        L_0x000b:
            byte r0 = r11.readByte()
            if (r0 == 0) goto L_0x0013
            r5 = 1
            goto L_0x0014
        L_0x0013:
            r5 = 0
        L_0x0014:
            java.lang.String r6 = r11.readString()
            java.lang.String r7 = r11.readString()
            int r0 = r11.readInt()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r3 = r0.intValue()
            if (r3 >= 0) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r1 = 0
        L_0x002c:
            if (r1 != 0) goto L_0x002f
            goto L_0x0030
        L_0x002f:
            r0 = 0
        L_0x0030:
            r8 = r0
            java.lang.String r9 = r11.readString()
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.h.<init>(android.os.Parcel):void");
    }
}
