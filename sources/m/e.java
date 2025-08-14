package m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public String f12167a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<d> f12168b = new ArrayList<>();

    public class a implements Parcelable.Creator<e> {
        public Object createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        public Object[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e() {
    }

    public e(Parcel parcel) {
        this.f12167a = parcel.readString();
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f12167a);
    }
}
