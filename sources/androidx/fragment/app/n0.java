package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.lifecycle.m;

@SuppressLint({"BanParcelableUsage"})
final class n0 implements Parcelable {
    public static final Parcelable.Creator<n0> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final String f5728a;

    /* renamed from: b  reason: collision with root package name */
    final String f5729b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f5730c;

    /* renamed from: d  reason: collision with root package name */
    final int f5731d;

    /* renamed from: e  reason: collision with root package name */
    final int f5732e;

    /* renamed from: f  reason: collision with root package name */
    final String f5733f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f5734g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f5735h;

    /* renamed from: i  reason: collision with root package name */
    final boolean f5736i;

    /* renamed from: j  reason: collision with root package name */
    final boolean f5737j;

    /* renamed from: k  reason: collision with root package name */
    final int f5738k;

    /* renamed from: l  reason: collision with root package name */
    final String f5739l;

    /* renamed from: m  reason: collision with root package name */
    final int f5740m;

    /* renamed from: n  reason: collision with root package name */
    final boolean f5741n;

    class a implements Parcelable.Creator<n0> {
        a() {
        }

        /* renamed from: a */
        public n0 createFromParcel(Parcel parcel) {
            return new n0(parcel);
        }

        /* renamed from: b */
        public n0[] newArray(int i10) {
            return new n0[i10];
        }
    }

    n0(Fragment fragment) {
        this.f5728a = fragment.getClass().getName();
        this.f5729b = fragment.mWho;
        this.f5730c = fragment.mFromLayout;
        this.f5731d = fragment.mFragmentId;
        this.f5732e = fragment.mContainerId;
        this.f5733f = fragment.mTag;
        this.f5734g = fragment.mRetainInstance;
        this.f5735h = fragment.mRemoving;
        this.f5736i = fragment.mDetached;
        this.f5737j = fragment.mHidden;
        this.f5738k = fragment.mMaxState.ordinal();
        this.f5739l = fragment.mTargetWho;
        this.f5740m = fragment.mTargetRequestCode;
        this.f5741n = fragment.mUserVisibleHint;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Fragment a(@NonNull w wVar, @NonNull ClassLoader classLoader) {
        Fragment a10 = wVar.a(classLoader, this.f5728a);
        a10.mWho = this.f5729b;
        a10.mFromLayout = this.f5730c;
        a10.mRestored = true;
        a10.mFragmentId = this.f5731d;
        a10.mContainerId = this.f5732e;
        a10.mTag = this.f5733f;
        a10.mRetainInstance = this.f5734g;
        a10.mRemoving = this.f5735h;
        a10.mDetached = this.f5736i;
        a10.mHidden = this.f5737j;
        a10.mMaxState = m.b.values()[this.f5738k];
        a10.mTargetWho = this.f5739l;
        a10.mTargetRequestCode = this.f5740m;
        a10.mUserVisibleHint = this.f5741n;
        return a10;
    }

    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f5728a);
        sb2.append(" (");
        sb2.append(this.f5729b);
        sb2.append(")}:");
        if (this.f5730c) {
            sb2.append(" fromLayout");
        }
        if (this.f5732e != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f5732e));
        }
        String str = this.f5733f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f5733f);
        }
        if (this.f5734g) {
            sb2.append(" retainInstance");
        }
        if (this.f5735h) {
            sb2.append(" removing");
        }
        if (this.f5736i) {
            sb2.append(" detached");
        }
        if (this.f5737j) {
            sb2.append(" hidden");
        }
        if (this.f5739l != null) {
            sb2.append(" targetWho=");
            sb2.append(this.f5739l);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f5740m);
        }
        if (this.f5741n) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f5728a);
        parcel.writeString(this.f5729b);
        parcel.writeInt(this.f5730c ? 1 : 0);
        parcel.writeInt(this.f5731d);
        parcel.writeInt(this.f5732e);
        parcel.writeString(this.f5733f);
        parcel.writeInt(this.f5734g ? 1 : 0);
        parcel.writeInt(this.f5735h ? 1 : 0);
        parcel.writeInt(this.f5736i ? 1 : 0);
        parcel.writeInt(this.f5737j ? 1 : 0);
        parcel.writeInt(this.f5738k);
        parcel.writeString(this.f5739l);
        parcel.writeInt(this.f5740m);
        parcel.writeInt(this.f5741n ? 1 : 0);
    }

    n0(Parcel parcel) {
        this.f5728a = parcel.readString();
        this.f5729b = parcel.readString();
        boolean z10 = true;
        this.f5730c = parcel.readInt() != 0;
        this.f5731d = parcel.readInt();
        this.f5732e = parcel.readInt();
        this.f5733f = parcel.readString();
        this.f5734g = parcel.readInt() != 0;
        this.f5735h = parcel.readInt() != 0;
        this.f5736i = parcel.readInt() != 0;
        this.f5737j = parcel.readInt() != 0;
        this.f5738k = parcel.readInt();
        this.f5739l = parcel.readString();
        this.f5740m = parcel.readInt();
        this.f5741n = parcel.readInt() == 0 ? false : z10;
    }
}
