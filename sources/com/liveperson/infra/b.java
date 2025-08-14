package com.liveperson.infra;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private Long f10736a;

    /* renamed from: b  reason: collision with root package name */
    private Long f10737b;

    /* renamed from: c  reason: collision with root package name */
    private String f10738c;

    /* renamed from: d  reason: collision with root package name */
    private String f10739d;

    /* renamed from: e  reason: collision with root package name */
    private String f10740e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f10741f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10742g;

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

    public b(@NonNull Long l10, @NonNull Long l11, @NonNull String str, @Nullable String str2, String str3, String str4) throws a {
        if (l10 == null || l11 == null) {
            throw new a("campaignId and engagement cannot be null");
        }
        this.f10736a = l10;
        this.f10737b = l11;
        this.f10740e = str;
        this.f10741f = str2;
        this.f10738c = str3;
        this.f10739d = str4;
    }

    public Long a() {
        return this.f10736a;
    }

    public String b() {
        return this.f10740e;
    }

    public Long c() {
        return this.f10737b;
    }

    public String d() {
        return this.f10738c;
    }

    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f10739d;
    }

    public boolean f() {
        return this.f10742g;
    }

    public void g(String str) {
        this.f10740e = str;
    }

    public String toString() {
        return "CampaignInfo{mCampaignId=" + this.f10736a + ", mEngagementId=" + this.f10737b + ", mSessionId=" + this.f10738c + ", mVisitorId=" + this.f10739d + ", mContextId=" + this.f10740e + ", mConnectorId=" + this.f10741f + '}';
    }

    public void writeToParcel(Parcel parcel, int i10) {
        if (this.f10736a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.f10736a.longValue());
        }
        if (this.f10737b == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.f10737b.longValue());
        }
        parcel.writeString(this.f10738c);
        parcel.writeString(this.f10739d);
        parcel.writeString(this.f10740e);
        parcel.writeString(this.f10741f);
        parcel.writeInt(this.f10742g ? 1 : 0);
    }

    public b(Long l10, Long l11, boolean z10) {
        this.f10736a = l10;
        this.f10737b = l11;
        this.f10742g = z10;
    }

    protected b(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.f10736a = null;
        } else {
            this.f10736a = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.f10737b = null;
        } else {
            this.f10737b = Long.valueOf(parcel.readLong());
        }
        this.f10738c = parcel.readString();
        this.f10739d = parcel.readString();
        this.f10740e = parcel.readString();
        this.f10741f = parcel.readString();
        this.f10742g = parcel.readInt() != 1 ? false : true;
    }
}
