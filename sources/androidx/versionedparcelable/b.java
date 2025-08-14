package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.collection.a;
import java.lang.reflect.Method;

class b extends a {

    /* renamed from: d  reason: collision with root package name */
    private final SparseIntArray f7146d;

    /* renamed from: e  reason: collision with root package name */
    private final Parcel f7147e;

    /* renamed from: f  reason: collision with root package name */
    private final int f7148f;

    /* renamed from: g  reason: collision with root package name */
    private final int f7149g;

    /* renamed from: h  reason: collision with root package name */
    private final String f7150h;

    /* renamed from: i  reason: collision with root package name */
    private int f7151i;

    /* renamed from: j  reason: collision with root package name */
    private int f7152j;

    /* renamed from: k  reason: collision with root package name */
    private int f7153k;

    b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new a(), new a(), new a());
    }

    public void A(byte[] bArr) {
        if (bArr != null) {
            this.f7147e.writeInt(bArr.length);
            this.f7147e.writeByteArray(bArr);
            return;
        }
        this.f7147e.writeInt(-1);
    }

    /* access modifiers changed from: protected */
    public void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f7147e, 0);
    }

    public void E(int i10) {
        this.f7147e.writeInt(i10);
    }

    public void G(Parcelable parcelable) {
        this.f7147e.writeParcelable(parcelable, 0);
    }

    public void I(String str) {
        this.f7147e.writeString(str);
    }

    public void a() {
        int i10 = this.f7151i;
        if (i10 >= 0) {
            int i11 = this.f7146d.get(i10);
            int dataPosition = this.f7147e.dataPosition();
            this.f7147e.setDataPosition(i11);
            this.f7147e.writeInt(dataPosition - i11);
            this.f7147e.setDataPosition(dataPosition);
        }
    }

    /* access modifiers changed from: protected */
    public a b() {
        Parcel parcel = this.f7147e;
        int dataPosition = parcel.dataPosition();
        int i10 = this.f7152j;
        if (i10 == this.f7148f) {
            i10 = this.f7149g;
        }
        int i11 = i10;
        return new b(parcel, dataPosition, i11, this.f7150h + "  ", this.f7143a, this.f7144b, this.f7145c);
    }

    public boolean g() {
        return this.f7147e.readInt() != 0;
    }

    public byte[] i() {
        int readInt = this.f7147e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f7147e.readByteArray(bArr);
        return bArr;
    }

    /* access modifiers changed from: protected */
    public CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f7147e);
    }

    public boolean m(int i10) {
        while (this.f7152j < this.f7149g) {
            int i11 = this.f7153k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f7147e.setDataPosition(this.f7152j);
            int readInt = this.f7147e.readInt();
            this.f7153k = this.f7147e.readInt();
            this.f7152j += readInt;
        }
        if (this.f7153k == i10) {
            return true;
        }
        return false;
    }

    public int o() {
        return this.f7147e.readInt();
    }

    public <T extends Parcelable> T q() {
        return this.f7147e.readParcelable(getClass().getClassLoader());
    }

    public String s() {
        return this.f7147e.readString();
    }

    public void w(int i10) {
        a();
        this.f7151i = i10;
        this.f7146d.put(i10, this.f7147e.dataPosition());
        E(0);
        E(i10);
    }

    public void y(boolean z10) {
        this.f7147e.writeInt(z10 ? 1 : 0);
    }

    private b(Parcel parcel, int i10, int i11, String str, a<String, Method> aVar, a<String, Method> aVar2, a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f7146d = new SparseIntArray();
        this.f7151i = -1;
        this.f7153k = -1;
        this.f7147e = parcel;
        this.f7148f = i10;
        this.f7149g = i11;
        this.f7152j = i10;
        this.f7150h = str;
    }
}
