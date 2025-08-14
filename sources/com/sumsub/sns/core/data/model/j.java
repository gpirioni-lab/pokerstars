package com.sumsub.sns.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0018\u0012\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e¢\u0006\u0004\b%\u0010&J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/sumsub/sns/core/data/model/j;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "a", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "sourceId", "b", "f", "docType", "Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;", "c", "Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;", "e", "()Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;", "confirmationType", "", "Lcom/sumsub/sns/core/data/model/h$d;", "d", "Ljava/util/List;", "g", "()Ljava/util/List;", "fields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;Ljava/util/List;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class j implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<j> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f33857a;

    /* renamed from: b  reason: collision with root package name */
    private final String f33858b;

    /* renamed from: c  reason: collision with root package name */
    private final ConfirmationType f33859c;

    /* renamed from: d  reason: collision with root package name */
    private final List<h.d> f33860d;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<j> {
        @NotNull
        /* renamed from: a */
        public final j createFromParcel(@NotNull Parcel parcel) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            ArrayList arrayList = null;
            ConfirmationType valueOf = parcel.readInt() == 0 ? null : ConfirmationType.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    arrayList2.add(h.d.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new j(readString, readString2, valueOf, arrayList);
        }

        @NotNull
        /* renamed from: a */
        public final j[] newArray(int i10) {
            return new j[i10];
        }
    }

    public j(String str, String str2, ConfirmationType confirmationType, List<h.d> list) {
        this.f33857a = str;
        this.f33858b = str2;
        this.f33859c = confirmationType;
        this.f33860d = list;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.a(this.f33857a, jVar.f33857a) && Intrinsics.a(this.f33858b, jVar.f33858b) && this.f33859c == jVar.f33859c && Intrinsics.a(this.f33860d, jVar.f33860d);
    }

    public final String f() {
        return this.f33858b;
    }

    public final List<h.d> g() {
        return this.f33860d;
    }

    public final String h() {
        return this.f33857a;
    }

    public int hashCode() {
        String str = this.f33857a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f33858b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ConfirmationType confirmationType = this.f33859c;
        int hashCode3 = (hashCode2 + (confirmationType == null ? 0 : confirmationType.hashCode())) * 31;
        List<h.d> list = this.f33860d;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode3 + i10;
    }

    @NotNull
    public String toString() {
        return "ApplicantDataSource(sourceId=" + this.f33857a + ", docType=" + this.f33858b + ", confirmationType=" + this.f33859c + ", fields=" + this.f33860d + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f33857a);
        parcel.writeString(this.f33858b);
        ConfirmationType confirmationType = this.f33859c;
        if (confirmationType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(confirmationType.name());
        }
        List<h.d> list = this.f33860d;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (h.d writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i10);
        }
    }
}
