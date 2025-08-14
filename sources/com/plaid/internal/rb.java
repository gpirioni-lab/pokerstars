package com.plaid.internal;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wn.j;

@j
public final class rb implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<rb> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public final boolean f23225a;

    /* renamed from: b  reason: collision with root package name */
    public final String f23226b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f23227c;

    public static final class a implements Parcelable.Creator<rb> {
        public Object createFromParcel(Parcel parcel) {
            boolean z10 = true;
            boolean z11 = parcel.readInt() != 0;
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                z10 = false;
            }
            return new rb(z11, readString, z10);
        }

        public Object[] newArray(int i10) {
            return new rb[i10];
        }
    }

    public rb() {
        this(false, (String) null, false, 7);
    }

    public rb(boolean z10, String str, boolean z11) {
        this.f23225a = z10;
        this.f23226b = str;
        this.f23227c = z11;
    }

    public static rb a(rb rbVar, boolean z10, String str, boolean z11, int i10) {
        if ((i10 & 1) != 0) {
            z10 = rbVar.f23225a;
        }
        if ((i10 & 2) != 0) {
            str = rbVar.f23226b;
        }
        if ((i10 & 4) != 0) {
            z11 = rbVar.f23227c;
        }
        return new rb(z10, str, z11);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb)) {
            return false;
        }
        rb rbVar = (rb) obj;
        return this.f23225a == rbVar.f23225a && Intrinsics.a(this.f23226b, rbVar.f23226b) && this.f23227c == rbVar.f23227c;
    }

    public int hashCode() {
        boolean z10 = this.f23225a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        String str = this.f23226b;
        int hashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        boolean z12 = this.f23227c;
        if (!z12) {
            z11 = z12;
        }
        return hashCode + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("PlaidClientSideOnlyConfiguration(noLoadingUi=");
        a10.append(this.f23225a);
        a10.append(", statusBarColor=");
        a10.append(this.f23226b);
        a10.append(", flagSecureOn=");
        a10.append(this.f23227c);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeInt(this.f23225a ? 1 : 0);
        parcel.writeString(this.f23226b);
        parcel.writeInt(this.f23227c ? 1 : 0);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rb(boolean z10, String str, boolean z11, int i10) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? false : z11);
    }
}
