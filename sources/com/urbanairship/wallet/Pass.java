package com.urbanairship.wallet;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAStringUtil;

public class Pass implements Parcelable {
    @NonNull
    public static final Parcelable.Creator<Pass> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Uri f38096a;

    /* renamed from: b  reason: collision with root package name */
    private final String f38097b;

    class a implements Parcelable.Creator<Pass> {
        a() {
        }

        @NonNull
        /* renamed from: a */
        public Pass createFromParcel(@NonNull Parcel parcel) {
            return new Pass(parcel);
        }

        @NonNull
        /* renamed from: b */
        public Pass[] newArray(int i10) {
            return new Pass[i10];
        }
    }

    Pass(@NonNull Uri uri, @Nullable String str) {
        this.f38096a = uri;
        this.f38097b = str;
    }

    @Nullable
    static Pass a(JsonValue jsonValue) {
        String string = jsonValue.optMap().opt(TtmlNode.ATTR_ID).getString();
        String string2 = jsonValue.optMap().opt("publicUrl").optMap().opt(mpsrvConstants.PYRInfoParamPath).getString();
        if (!UAStringUtil.isEmpty(string2)) {
            return new Pass(Uri.parse(string2), string);
        }
        UALog.e("Pass - unable to parse URI from %s", jsonValue);
        return null;
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public String getId() {
        return this.f38097b;
    }

    @NonNull
    public Uri getPublicUri() {
        return this.f38096a;
    }

    public void requestToSavePass(@NonNull Context context) {
        context.startActivity(new Intent("android.intent.action.VIEW").setData(this.f38096a).setFlags(268435456));
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeParcelable(this.f38096a, i10);
        parcel.writeString(this.f38097b);
    }

    protected Pass(@NonNull Parcel parcel) {
        this.f38096a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f38097b = parcel.readString();
    }
}
