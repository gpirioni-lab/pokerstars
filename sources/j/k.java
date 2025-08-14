package j;

import android.content.Context;
import android.content.SharedPreferences;
import e.x;
import h.f;
import org.json.JSONObject;
import v.b;

public class k {

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f11731a = new JSONObject();

    /* renamed from: b  reason: collision with root package name */
    public JSONObject f11732b = new JSONObject();

    /* renamed from: c  reason: collision with root package name */
    public boolean f11733c;

    /* renamed from: d  reason: collision with root package name */
    public int f11734d;

    /* renamed from: e  reason: collision with root package name */
    public int f11735e = 10;

    public void a(Context context) {
        if (b.i(context, "AppDataParser")) {
            f fVar = null;
            boolean z10 = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                z10 = true;
                fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            if (z10) {
                sharedPreferences = fVar;
            }
            sharedPreferences.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 10).apply();
        }
    }
}
