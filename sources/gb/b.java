package gb;

import android.os.Parcel;
import android.os.Parcelable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public String f25461a;

    /* renamed from: b  reason: collision with root package name */
    public String f25462b;

    /* renamed from: c  reason: collision with root package name */
    public String f25463c;

    /* renamed from: d  reason: collision with root package name */
    public String f25464d;

    /* renamed from: e  reason: collision with root package name */
    public String f25465e;

    /* renamed from: f  reason: collision with root package name */
    public String f25466f;

    class a implements Parcelable.Creator<b> {
        a() {
        }

        /* renamed from: a */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        /* renamed from: b */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b() {
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "[" + this.f25461a + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f25462b + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f25463c + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f25464d + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f25465e + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f25466f + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + "]";
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f25461a);
        parcel.writeString(this.f25462b);
        parcel.writeString(this.f25463c);
        parcel.writeString(this.f25464d);
        parcel.writeString(this.f25465e);
        parcel.writeString(this.f25466f);
    }

    protected b(Parcel parcel) {
        this.f25461a = parcel.readString();
        this.f25462b = parcel.readString();
        this.f25463c = parcel.readString();
        this.f25464d = parcel.readString();
        this.f25465e = parcel.readString();
        this.f25466f = parcel.readString();
    }
}
