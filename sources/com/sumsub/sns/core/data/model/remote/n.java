package com.sumsub.sns.core.data.model.remote;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0003J'\u0010\u0004\u001a\u00020\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\b\u001a\u00020\u0003HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\u000f\u001a\u00020\tHÖ\u0001J\u0019\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\tHÖ\u0001R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/n;", "Landroid/os/Parcelable;", "", "", "a", "b", "placeHolders", "regex", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Ljava/util/List;", "c", "()Ljava/util/List;", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class n implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<n> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f33995a;

    /* renamed from: b  reason: collision with root package name */
    private final String f33996b;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<n> {
        @NotNull
        /* renamed from: a */
        public final n createFromParcel(@NotNull Parcel parcel) {
            return new n(parcel.createStringArrayList(), parcel.readString());
        }

        @NotNull
        /* renamed from: a */
        public final n[] newArray(int i10) {
            return new n[i10];
        }
    }

    public n(List<String> list, String str) {
        this.f33995a = list;
        this.f33996b = str;
    }

    public static /* synthetic */ n a(n nVar, List<String> list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = nVar.f33995a;
        }
        if ((i10 & 2) != 0) {
            str = nVar.f33996b;
        }
        return nVar.a(list, str);
    }

    @NotNull
    public final n a(List<String> list, String str) {
        return new n(list, str);
    }

    public final List<String> a() {
        return this.f33995a;
    }

    public final String b() {
        return this.f33996b;
    }

    public final List<String> c() {
        return this.f33995a;
    }

    public final String d() {
        return this.f33996b;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.a(this.f33995a, nVar.f33995a) && Intrinsics.a(this.f33996b, nVar.f33996b);
    }

    public int hashCode() {
        List<String> list = this.f33995a;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.f33996b;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "TinInfo(placeHolders=" + this.f33995a + ", regex=" + this.f33996b + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeStringList(this.f33995a);
        parcel.writeString(this.f33996b);
    }
}
