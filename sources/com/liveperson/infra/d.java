package com.liveperson.infra;

import android.os.Parcel;
import android.os.Parcelable;
import n8.b;

public class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    boolean f10743a;

    /* renamed from: b  reason: collision with root package name */
    b f10744b;

    /* renamed from: c  reason: collision with root package name */
    n f10745c;

    /* renamed from: d  reason: collision with root package name */
    m f10746d;

    /* renamed from: e  reason: collision with root package name */
    int f10747e;

    /* renamed from: f  reason: collision with root package name */
    private b f10748f;

    class a implements Parcelable.Creator<d> {
        a() {
        }

        /* renamed from: a */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        /* renamed from: b */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public d() {
        this.f10743a = false;
        this.f10745c = n.ALL;
        this.f10746d = m.startConversationDate;
        this.f10747e = -1;
        this.f10748f = new b((String) null);
    }

    public b a() {
        return this.f10744b;
    }

    public m b() {
        return this.f10746d;
    }

    public int c() {
        return this.f10747e;
    }

    public n d() {
        return this.f10745c;
    }

    public int describeContents() {
        return 0;
    }

    public b e() {
        return this.f10748f;
    }

    public boolean f() {
        return (this.f10745c == n.ALL && this.f10747e == -1) ? false : true;
    }

    public boolean g() {
        return this.f10743a;
    }

    public d h(b bVar) {
        this.f10744b = bVar;
        return this;
    }

    public String toString() {
        return "State To Display = " + this.f10745c.name() + ", Max Days = " + this.f10747e + ", Max Days Type = " + this.f10746d.name();
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByte(this.f10743a ? (byte) 1 : 0);
        parcel.writeParcelable(this.f10744b, i10);
        parcel.writeInt(this.f10747e);
        parcel.writeInt(this.f10746d.ordinal());
        parcel.writeInt(this.f10745c.ordinal());
        parcel.writeParcelable(this.f10748f, i10);
    }

    protected d(Parcel parcel) {
        boolean z10 = false;
        this.f10743a = false;
        this.f10745c = n.ALL;
        this.f10746d = m.startConversationDate;
        this.f10747e = -1;
        this.f10743a = parcel.readByte() != 0 ? true : z10;
        this.f10744b = (b) parcel.readParcelable(b.class.getClassLoader());
        this.f10747e = parcel.readInt();
        this.f10746d = m.values()[parcel.readInt()];
        this.f10745c = n.values()[parcel.readInt()];
        this.f10748f = (b) parcel.readParcelable(d.class.getClassLoader());
    }
}
