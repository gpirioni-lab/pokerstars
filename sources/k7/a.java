package k7;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import u7.c;

public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0159a();

    /* renamed from: a  reason: collision with root package name */
    private b f11884a;

    /* renamed from: b  reason: collision with root package name */
    private String f11885b;

    /* renamed from: c  reason: collision with root package name */
    private String f11886c;

    /* renamed from: d  reason: collision with root package name */
    private String f11887d;

    /* renamed from: e  reason: collision with root package name */
    private String f11888e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11889f;

    /* renamed from: g  reason: collision with root package name */
    private List<String> f11890g;

    /* renamed from: h  reason: collision with root package name */
    private String f11891h;

    /* renamed from: k7.a$a  reason: collision with other inner class name */
    class C0159a implements Parcelable.Creator<a> {
        C0159a() {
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

    public a() {
        this(b.SIGN_UP);
    }

    public a a(String str) {
        if (TextUtils.isEmpty(str)) {
            c.f17176a.d("LPAuthenticationParams", r7.a.ERR_0000003D, "Certificate key can't be an empty string");
            return this;
        }
        if (!str.startsWith("sha256/")) {
            str = "sha256/" + str;
        }
        this.f11890g.add(str);
        return this;
    }

    public String b() {
        return this.f11885b;
    }

    public b c() {
        return this.f11884a;
    }

    public List<String> d() {
        return this.f11890g;
    }

    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f11891h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f11884a != aVar.f11884a || !Objects.equals(this.f11885b, aVar.f11885b) || !Objects.equals(this.f11886c, aVar.f11886c) || !Objects.equals(this.f11887d, aVar.f11887d) || !Objects.equals(this.f11888e, aVar.f11888e) || !Objects.equals(this.f11890g, aVar.f11890g) || !Objects.equals(this.f11891h, aVar.f11891h)) {
            return false;
        }
        return true;
    }

    public String f() {
        return this.f11886c;
    }

    public String g() {
        return this.f11888e;
    }

    public String h() {
        return this.f11887d;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f11884a, this.f11885b, this.f11886c, this.f11887d, this.f11888e, this.f11890g, this.f11891h});
    }

    public boolean i() {
        return this.f11889f;
    }

    public boolean j() {
        return this.f11884a == b.AUTH;
    }

    public a k(String str) {
        this.f11885b = str;
        if (!TextUtils.isEmpty(str)) {
            this.f11884a = b.AUTH;
        }
        return this;
    }

    public a l(String str) {
        this.f11886c = str;
        if (!TextUtils.isEmpty(str)) {
            this.f11884a = b.AUTH;
        }
        return this;
    }

    public a m(String str) {
        this.f11888e = str;
        if (!TextUtils.isEmpty(str)) {
            this.f11884a = b.AUTH;
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f11885b);
        parcel.writeString(this.f11886c);
        parcel.writeString(this.f11887d);
        parcel.writeByte(this.f11889f ? (byte) 1 : 0);
        parcel.writeString(this.f11888e);
        parcel.writeStringList(this.f11890g);
        parcel.writeString(this.f11891h);
        parcel.writeInt(this.f11884a.ordinal());
    }

    public a(b bVar) {
        this.f11890g = new ArrayList();
        this.f11884a = bVar;
    }

    protected a(Parcel parcel) {
        this.f11890g = new ArrayList();
        this.f11885b = parcel.readString();
        this.f11886c = parcel.readString();
        this.f11887d = parcel.readString();
        this.f11889f = parcel.readByte() != 0;
        this.f11888e = parcel.readString();
        this.f11890g = parcel.createStringArrayList();
        this.f11891h = parcel.readString();
        int readInt = parcel.readInt();
        if (readInt != -1) {
            this.f11884a = b.values()[readInt];
        }
    }
}
