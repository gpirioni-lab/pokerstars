package g7;

import android.os.Parcel;
import android.os.Parcelable;
import f7.b;

public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0258a();

    /* renamed from: a  reason: collision with root package name */
    private String f18503a;

    /* renamed from: b  reason: collision with root package name */
    private b f18504b;

    /* renamed from: g7.a$a  reason: collision with other inner class name */
    class C0258a implements Parcelable.Creator<a> {
        C0258a() {
        }

        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(String str) {
        this.f18503a = str;
    }

    public b a() {
        return this.f18504b;
    }

    public String b() {
        return this.f18503a;
    }

    public void c(b bVar) {
        this.f18504b = bVar;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f18503a);
        parcel.writeInt(this.f18504b.ordinal());
    }

    protected a(Parcel parcel) {
        this.f18503a = parcel.readString();
        this.f18504b = b.values()[parcel.readInt()];
    }
}
