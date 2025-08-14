package n8;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import u7.c;

public final class e implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private String f18738a;

    /* renamed from: b  reason: collision with root package name */
    private String f18739b;

    /* renamed from: c  reason: collision with root package name */
    private JSONArray f18740c;

    /* renamed from: d  reason: collision with root package name */
    private h f18741d;

    class a implements Parcelable.Creator {
        a() {
        }

        /* renamed from: a */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel, (a) null);
        }

        /* renamed from: b */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    /* synthetic */ e(Parcel parcel, a aVar) {
        this(parcel);
    }

    public String a() {
        return this.f18738a;
    }

    public JSONArray b() {
        return this.f18740c;
    }

    @Nullable
    public h c() {
        return this.f18741d;
    }

    public String d() {
        return this.f18739b;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        String str;
        parcel.writeString(this.f18738a);
        parcel.writeString(this.f18739b);
        JSONArray jSONArray = this.f18740c;
        if (jSONArray == null) {
            str = "";
        } else {
            str = jSONArray.toString();
        }
        parcel.writeString(str);
        parcel.writeParcelable(this.f18741d, i10);
    }

    public e(@NonNull String str, @NonNull String str2) {
        this.f18738a = str;
        if (str2.trim().length() == 0) {
            this.f18739b = str;
        } else {
            this.f18739b = str2;
        }
    }

    public e(@NonNull String str, @NonNull String str2, JSONArray jSONArray, h hVar) {
        this(str, str2);
        this.f18740c = jSONArray;
        this.f18741d = hVar;
    }

    private e(Parcel parcel) {
        this.f18738a = parcel.readString();
        this.f18739b = parcel.readString();
        String readString = parcel.readString();
        if (!TextUtils.isEmpty(readString)) {
            try {
                this.f18740c = new JSONArray(readString);
            } catch (JSONException e10) {
                c.f17176a.e("MessageOption", r7.a.ERR_00000043, "Failed to parse JSON.", e10);
            }
        }
        this.f18741d = (h) parcel.readParcelable(h.class.getClassLoader());
    }
}
