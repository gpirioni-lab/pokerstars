package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
final class j0 implements Parcelable {
    public static final Parcelable.Creator<j0> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    ArrayList<String> f5692a;

    /* renamed from: b  reason: collision with root package name */
    ArrayList<String> f5693b;

    /* renamed from: c  reason: collision with root package name */
    b[] f5694c;

    /* renamed from: d  reason: collision with root package name */
    int f5695d;

    /* renamed from: e  reason: collision with root package name */
    String f5696e = null;

    /* renamed from: f  reason: collision with root package name */
    ArrayList<String> f5697f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    ArrayList<c> f5698g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    ArrayList<FragmentManager.l> f5699h;

    class a implements Parcelable.Creator<j0> {
        a() {
        }

        /* renamed from: a */
        public j0 createFromParcel(Parcel parcel) {
            return new j0(parcel);
        }

        /* renamed from: b */
        public j0[] newArray(int i10) {
            return new j0[i10];
        }
    }

    public j0() {
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f5692a);
        parcel.writeStringList(this.f5693b);
        parcel.writeTypedArray(this.f5694c, i10);
        parcel.writeInt(this.f5695d);
        parcel.writeString(this.f5696e);
        parcel.writeStringList(this.f5697f);
        parcel.writeTypedList(this.f5698g);
        parcel.writeTypedList(this.f5699h);
    }

    public j0(Parcel parcel) {
        this.f5692a = parcel.createStringArrayList();
        this.f5693b = parcel.createStringArrayList();
        this.f5694c = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f5695d = parcel.readInt();
        this.f5696e = parcel.readString();
        this.f5697f = parcel.createStringArrayList();
        this.f5698g = parcel.createTypedArrayList(c.CREATOR);
        this.f5699h = parcel.createTypedArrayList(FragmentManager.l.CREATOR);
    }
}
