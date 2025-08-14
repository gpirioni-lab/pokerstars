package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.s0;
import androidx.lifecycle.m;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final int[] f5645a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<String> f5646b;

    /* renamed from: c  reason: collision with root package name */
    final int[] f5647c;

    /* renamed from: d  reason: collision with root package name */
    final int[] f5648d;

    /* renamed from: e  reason: collision with root package name */
    final int f5649e;

    /* renamed from: f  reason: collision with root package name */
    final String f5650f;

    /* renamed from: g  reason: collision with root package name */
    final int f5651g;

    /* renamed from: h  reason: collision with root package name */
    final int f5652h;

    /* renamed from: i  reason: collision with root package name */
    final CharSequence f5653i;

    /* renamed from: j  reason: collision with root package name */
    final int f5654j;

    /* renamed from: k  reason: collision with root package name */
    final CharSequence f5655k;

    /* renamed from: l  reason: collision with root package name */
    final ArrayList<String> f5656l;

    /* renamed from: m  reason: collision with root package name */
    final ArrayList<String> f5657m;

    /* renamed from: n  reason: collision with root package name */
    final boolean f5658n;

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

    b(a aVar) {
        int size = aVar.f5768c.size();
        this.f5645a = new int[(size * 6)];
        if (aVar.f5774i) {
            this.f5646b = new ArrayList<>(size);
            this.f5647c = new int[size];
            this.f5648d = new int[size];
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                s0.a aVar2 = aVar.f5768c.get(i10);
                int i12 = i11 + 1;
                this.f5645a[i11] = aVar2.f5785a;
                ArrayList<String> arrayList = this.f5646b;
                Fragment fragment = aVar2.f5786b;
                arrayList.add(fragment != null ? fragment.mWho : null);
                int[] iArr = this.f5645a;
                int i13 = i12 + 1;
                iArr[i12] = aVar2.f5787c;
                int i14 = i13 + 1;
                iArr[i13] = aVar2.f5788d;
                int i15 = i14 + 1;
                iArr[i14] = aVar2.f5789e;
                int i16 = i15 + 1;
                iArr[i15] = aVar2.f5790f;
                iArr[i16] = aVar2.f5791g;
                this.f5647c[i10] = aVar2.f5792h.ordinal();
                this.f5648d[i10] = aVar2.f5793i.ordinal();
                i10++;
                i11 = i16 + 1;
            }
            this.f5649e = aVar.f5773h;
            this.f5650f = aVar.f5776k;
            this.f5651g = aVar.f5638v;
            this.f5652h = aVar.f5777l;
            this.f5653i = aVar.f5778m;
            this.f5654j = aVar.f5779n;
            this.f5655k = aVar.f5780o;
            this.f5656l = aVar.f5781p;
            this.f5657m = aVar.f5782q;
            this.f5658n = aVar.f5783r;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    private void a(@NonNull a aVar) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 < this.f5645a.length) {
                s0.a aVar2 = new s0.a();
                int i12 = i10 + 1;
                aVar2.f5785a = this.f5645a[i10];
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i11 + " base fragment #" + this.f5645a[i12]);
                }
                aVar2.f5792h = m.b.values()[this.f5647c[i11]];
                aVar2.f5793i = m.b.values()[this.f5648d[i11]];
                int[] iArr = this.f5645a;
                int i13 = i12 + 1;
                if (iArr[i12] == 0) {
                    z10 = false;
                }
                aVar2.f5787c = z10;
                int i14 = i13 + 1;
                int i15 = iArr[i13];
                aVar2.f5788d = i15;
                int i16 = i14 + 1;
                int i17 = iArr[i14];
                aVar2.f5789e = i17;
                int i18 = i16 + 1;
                int i19 = iArr[i16];
                aVar2.f5790f = i19;
                int i20 = iArr[i18];
                aVar2.f5791g = i20;
                aVar.f5769d = i15;
                aVar.f5770e = i17;
                aVar.f5771f = i19;
                aVar.f5772g = i20;
                aVar.f(aVar2);
                i11++;
                i10 = i18 + 1;
            } else {
                aVar.f5773h = this.f5649e;
                aVar.f5776k = this.f5650f;
                aVar.f5774i = true;
                aVar.f5777l = this.f5652h;
                aVar.f5778m = this.f5653i;
                aVar.f5779n = this.f5654j;
                aVar.f5780o = this.f5655k;
                aVar.f5781p = this.f5656l;
                aVar.f5782q = this.f5657m;
                aVar.f5783r = this.f5658n;
                return;
            }
        }
    }

    @NonNull
    public a b(@NonNull FragmentManager fragmentManager) {
        a aVar = new a(fragmentManager);
        a(aVar);
        aVar.f5638v = this.f5651g;
        for (int i10 = 0; i10 < this.f5646b.size(); i10++) {
            String str = this.f5646b.get(i10);
            if (str != null) {
                aVar.f5768c.get(i10).f5786b = fragmentManager.j0(str);
            }
        }
        aVar.x(1);
        return aVar;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f5645a);
        parcel.writeStringList(this.f5646b);
        parcel.writeIntArray(this.f5647c);
        parcel.writeIntArray(this.f5648d);
        parcel.writeInt(this.f5649e);
        parcel.writeString(this.f5650f);
        parcel.writeInt(this.f5651g);
        parcel.writeInt(this.f5652h);
        TextUtils.writeToParcel(this.f5653i, parcel, 0);
        parcel.writeInt(this.f5654j);
        TextUtils.writeToParcel(this.f5655k, parcel, 0);
        parcel.writeStringList(this.f5656l);
        parcel.writeStringList(this.f5657m);
        parcel.writeInt(this.f5658n ? 1 : 0);
    }

    b(Parcel parcel) {
        this.f5645a = parcel.createIntArray();
        this.f5646b = parcel.createStringArrayList();
        this.f5647c = parcel.createIntArray();
        this.f5648d = parcel.createIntArray();
        this.f5649e = parcel.readInt();
        this.f5650f = parcel.readString();
        this.f5651g = parcel.readInt();
        this.f5652h = parcel.readInt();
        this.f5653i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f5654j = parcel.readInt();
        this.f5655k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f5656l = parcel.createStringArrayList();
        this.f5657m = parcel.createStringArrayList();
        this.f5658n = parcel.readInt() != 0;
    }
}
