package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@SuppressLint({"BanParcelableUsage"})
public final class a implements Parcelable {
    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new C0012a();

    /* renamed from: a  reason: collision with root package name */
    private final int f462a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Intent f463b;

    /* renamed from: androidx.activity.result.a$a  reason: collision with other inner class name */
    class C0012a implements Parcelable.Creator<a> {
        C0012a() {
        }

        /* renamed from: a */
        public a createFromParcel(@NonNull Parcel parcel) {
            return new a(parcel);
        }

        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(int i10, @Nullable Intent intent) {
        this.f462a = i10;
        this.f463b = intent;
    }

    @NonNull
    public static String c(int i10) {
        return i10 != -1 ? i10 != 0 ? String.valueOf(i10) : "RESULT_CANCELED" : "RESULT_OK";
    }

    @Nullable
    public Intent a() {
        return this.f463b;
    }

    public int b() {
        return this.f462a;
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + c(this.f462a) + ", data=" + this.f463b + '}';
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int i11;
        parcel.writeInt(this.f462a);
        if (this.f463b == null) {
            i11 = 0;
        } else {
            i11 = 1;
        }
        parcel.writeInt(i11);
        Intent intent = this.f463b;
        if (intent != null) {
            intent.writeToParcel(parcel, i10);
        }
    }

    a(Parcel parcel) {
        this.f462a = parcel.readInt();
        this.f463b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
