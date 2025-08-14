package h;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import b.c;
import e.x;

public class d {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f11538a;

    /* renamed from: b  reason: collision with root package name */
    public f f11539b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f11540c;

    /* renamed from: d  reason: collision with root package name */
    public final Context f11541d;

    public d(@NonNull Context context, @NonNull String str) {
        this.f11541d = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str, 0);
        this.f11538a = sharedPreferences;
        if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            this.f11540c = true;
            this.f11539b = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
    }

    @NonNull
    public SharedPreferences a() {
        return this.f11540c ? this.f11539b : this.f11538a;
    }

    public boolean b() {
        SharedPreferences a10 = a();
        String string = a10.getString("OTT_CREATE_CONSENT_PROFILE_STRING", (String) null);
        if (!c.o(string)) {
            boolean parseBoolean = Boolean.parseBoolean(string);
            int i10 = a10.getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1);
            if (!parseBoolean || i10 != 1) {
                return parseBoolean;
            }
        }
        return false;
    }

    public d(@NonNull Context context, @NonNull String str, boolean z10) {
        this.f11541d = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str, 0);
        this.f11538a = sharedPreferences;
        if (z10 && x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            this.f11540c = z10;
            this.f11539b = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
    }
}
