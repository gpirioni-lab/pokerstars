package n8;

import android.os.Parcel;
import android.os.Parcelable;
import com.liveperson.infra.b;
import s9.e;

public class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private String f18742a;

    /* renamed from: b  reason: collision with root package name */
    private String f18743b;

    /* renamed from: c  reason: collision with root package name */
    private String f18744c;

    /* renamed from: d  reason: collision with root package name */
    private String f18745d;

    /* renamed from: e  reason: collision with root package name */
    private String f18746e;

    /* renamed from: f  reason: collision with root package name */
    private String f18747f;

    /* renamed from: g  reason: collision with root package name */
    private String f18748g;

    /* renamed from: h  reason: collision with root package name */
    private int f18749h;

    /* renamed from: i  reason: collision with root package name */
    private String f18750i;

    /* renamed from: j  reason: collision with root package name */
    private Long f18751j;

    /* renamed from: k  reason: collision with root package name */
    private Long f18752k;

    /* renamed from: l  reason: collision with root package name */
    private String f18753l;

    /* renamed from: m  reason: collision with root package name */
    private String f18754m;

    /* renamed from: n  reason: collision with root package name */
    private b f18755n;

    /* renamed from: o  reason: collision with root package name */
    private String f18756o;

    class a implements Parcelable.Creator<f> {
        a() {
        }

        /* renamed from: a */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel, (a) null);
        }

        /* renamed from: b */
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    /* synthetic */ f(Parcel parcel, a aVar) {
        this(parcel);
    }

    public void A(String str) {
        this.f18744c = str;
    }

    public void B(String str) {
        this.f18754m = str;
    }

    public String a() {
        return this.f18753l;
    }

    public String b() {
        return this.f18747f;
    }

    public b c() {
        return this.f18755n;
    }

    public String d() {
        return this.f18748g;
    }

    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f18746e;
    }

    public int f() {
        return this.f18749h;
    }

    public String g() {
        return this.f18745d;
    }

    public Long h() {
        return this.f18751j;
    }

    public String i() {
        return this.f18743b;
    }

    public String j() {
        return this.f18756o;
    }

    public String k() {
        return this.f18750i;
    }

    public Long l() {
        return this.f18752k;
    }

    public String m() {
        return this.f18744c;
    }

    public String n() {
        return this.f18754m;
    }

    public boolean o() {
        if (this.f18751j.longValue() != -1 && e.b() - this.f18752k.longValue() > this.f18751j.longValue()) {
            return true;
        }
        return false;
    }

    public void p(String str) {
        this.f18753l = str;
    }

    public void q(String str) {
        this.f18747f = str;
    }

    public void r(b bVar) {
        this.f18755n = bVar;
    }

    public void s(String str) {
        this.f18748g = str;
    }

    public void t(String str) {
        this.f18746e = str;
    }

    public String toString() {
        return "mBrandId: " + this.f18742a + " from: " + this.f18745d + " Message: " + this.f18743b + " convId: " + this.f18746e + " mCollapseKey: " + this.f18748g + " mBackendService: " + this.f18747f;
    }

    public void u(int i10) {
        this.f18749h = i10;
    }

    public void v(Long l10) {
        this.f18751j = l10;
    }

    public void w(String str) {
        this.f18743b = str;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f18742a);
        parcel.writeString(this.f18745d);
        parcel.writeString(this.f18743b);
        parcel.writeString(this.f18744c);
        parcel.writeString(this.f18750i);
        parcel.writeLong(this.f18752k.longValue());
        parcel.writeLong(this.f18751j.longValue());
        parcel.writeParcelable(this.f18755n, i10);
        parcel.writeString(this.f18756o);
    }

    public void x(String str) {
        this.f18756o = str;
    }

    public void y(String str) {
        this.f18750i = str;
    }

    public void z(Long l10) {
        this.f18752k = l10;
    }

    public f(String str, String str2, String str3) {
        this.f18749h = -1;
        this.f18751j = -1L;
        this.f18742a = str;
        this.f18745d = str2;
        this.f18743b = str3;
        Long valueOf = Long.valueOf(System.currentTimeMillis());
        this.f18752k = valueOf;
        this.f18750i = String.valueOf(valueOf);
    }

    private f(Parcel parcel) {
        this.f18749h = -1;
        this.f18751j = -1L;
        this.f18742a = parcel.readString();
        this.f18745d = parcel.readString();
        this.f18743b = parcel.readString();
        this.f18744c = parcel.readString();
        this.f18750i = parcel.readString();
        this.f18752k = Long.valueOf(parcel.readLong());
        this.f18751j = Long.valueOf(parcel.readLong());
        this.f18755n = (b) parcel.readParcelable(b.class.getClassLoader());
        this.f18756o = parcel.readString();
    }
}
