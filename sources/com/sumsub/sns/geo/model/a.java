package com.sumsub.sns.geo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.sumsub.sns.core.data.model.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/geo/model/a;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/h$d;", "a", "Lcom/sumsub/sns/core/data/model/h$d;", "c", "()Lcom/sumsub/sns/core/data/model/h$d;", "field", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "value", "<init>", "(Lcom/sumsub/sns/core/data/model/h$d;Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<a> CREATOR = new C0590a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final h.d f35004a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f35005b;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: com.sumsub.sns.geo.model.a$a  reason: collision with other inner class name */
    public static final class C0590a implements Parcelable.Creator<a> {
        @NotNull
        /* renamed from: a */
        public final a createFromParcel(@NotNull Parcel parcel) {
            return new a((h.d) parcel.readParcelable(a.class.getClassLoader()), parcel.readString());
        }

        @NotNull
        /* renamed from: a */
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(@NotNull h.d dVar, @NotNull String str) {
        this.f35004a = dVar;
        this.f35005b = str;
    }

    @NotNull
    public final h.d c() {
        return this.f35004a;
    }

    @NotNull
    public final String d() {
        return this.f35005b;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f35004a, aVar.f35004a) && Intrinsics.a(this.f35005b, aVar.f35005b);
    }

    public int hashCode() {
        return (this.f35004a.hashCode() * 31) + this.f35005b.hashCode();
    }

    @NotNull
    public String toString() {
        return "AddressItem(field=" + this.f35004a + ", value=" + this.f35005b + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeParcelable(this.f35004a, i10);
        parcel.writeString(this.f35005b);
    }
}
