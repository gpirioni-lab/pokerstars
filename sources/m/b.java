package m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public String f12138a;

    /* renamed from: b  reason: collision with root package name */
    public String f12139b;

    /* renamed from: c  reason: collision with root package name */
    public String f12140c;

    /* renamed from: d  reason: collision with root package name */
    public String f12141d;

    /* renamed from: e  reason: collision with root package name */
    public String f12142e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList<d> f12143f = new ArrayList<>();

    public class a implements Parcelable.Creator<b> {
        public Object createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        public Object[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b() {
    }

    public b(Parcel parcel) {
        this.f12138a = parcel.readString();
        this.f12139b = parcel.readString();
        this.f12140c = parcel.readString();
        this.f12141d = parcel.readString();
        this.f12142e = parcel.readString();
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "OTConsentPreferencesCustomPreferencesModel{Id='" + this.f12138a + '\'' + ", Name='" + this.f12139b + '\'' + ", Description='" + this.f12140c + '\'' + ", SelectionType='" + this.f12141d + '\'' + ", Required='" + this.f12142e + '\'' + ", otConsentPreferencesOptionsModels=" + this.f12143f + '}';
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f12138a);
        parcel.writeString(this.f12139b);
        parcel.writeString(this.f12140c);
        parcel.writeString(this.f12141d);
        parcel.writeString(this.f12142e);
    }
}
