package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

@SuppressLint({"BanParcelableUsage"})
class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final List<String> f5665a;

    /* renamed from: b  reason: collision with root package name */
    final List<b> f5666b;

    class a implements Parcelable.Creator<c> {
        a() {
        }

        /* renamed from: a */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        /* renamed from: b */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    c(@NonNull Parcel parcel) {
        this.f5665a = parcel.createStringArrayList();
        this.f5666b = parcel.createTypedArrayList(b.CREATOR);
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeStringList(this.f5665a);
        parcel.writeTypedList(this.f5666b);
    }
}
