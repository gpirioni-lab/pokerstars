package gb;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.TimeUnit;

public class l4 implements Parcelable {
    public static final Parcelable.Creator<l4> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public final int f25736a;

    /* renamed from: b  reason: collision with root package name */
    public final int f25737b;

    /* renamed from: c  reason: collision with root package name */
    public final int f25738c;

    /* renamed from: d  reason: collision with root package name */
    private long f25739d;

    class a implements Parcelable.Creator<l4> {
        a() {
        }

        /* renamed from: a */
        public l4 createFromParcel(Parcel parcel) {
            return new l4(parcel);
        }

        /* renamed from: b */
        public l4[] newArray(int i10) {
            return new l4[i10];
        }
    }

    public l4(long j10) {
        this.f25739d = j10;
        long j11 = j10 + 60000;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int days = (int) timeUnit.toDays(j11);
        this.f25736a = days;
        this.f25737b = (int) (timeUnit.toHours(j11) - ((long) (days * 24)));
        this.f25738c = (int) (timeUnit.toMinutes(j11) - (timeUnit.toHours(j11) * 60));
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Long)) {
            return super.equals(obj);
        }
        if (this.f25739d == ((Long) obj).longValue()) {
            return true;
        }
        return false;
    }

    public String toString() {
        return this.f25736a + " : " + this.f25737b + " : " + this.f25738c;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f25736a);
        parcel.writeInt(this.f25737b);
        parcel.writeInt(this.f25738c);
        parcel.writeLong(this.f25739d);
    }

    protected l4(Parcel parcel) {
        this.f25736a = parcel.readInt();
        this.f25737b = parcel.readInt();
        this.f25738c = parcel.readInt();
        this.f25739d = parcel.readLong();
    }
}
