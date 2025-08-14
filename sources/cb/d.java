package cb;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.infra.i;
import com.sumsub.sentry.q;
import com.urbanairship.util.PlatformUtils;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s9.x0;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private String f20680a;

    /* renamed from: b  reason: collision with root package name */
    private String f20681b;

    /* renamed from: c  reason: collision with root package name */
    private final String f20682c;

    /* renamed from: d  reason: collision with root package name */
    private JSONObject f20683d;

    private enum a {
        MOBILE,
        TABLET,
        PERSONAL_COMPUTER,
        PDA,
        OTHER,
        UNKNOWN
    }

    public enum b {
        CO_BROWSE,
        CO_APP,
        PHOTO_SHARING,
        SECURE_FORMS,
        RICH_CONTENT,
        AUTO_MESSAGES,
        QUICK_REPLIES,
        MULTI_DIALOG,
        FILE_SHARING,
        MARKDOWN_HYPERLINKS
    }

    private enum c {
        WEB_SDK,
        MOBILE_SDK,
        BRAND_SDK
    }

    /* renamed from: cb.d$d  reason: collision with other inner class name */
    private enum C0281d {
        WINDOWS,
        LINUX,
        OSX,
        ANDROID,
        IOS,
        OTHER
    }

    public d(String str, String str2) {
        String str3;
        try {
            str3 = InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e10) {
            u7.c.f17176a.e("ClientProperties", r7.a.ERR_0000008E, "Failed to get ip address, unknown host exception.", e10);
            str3 = PlatformUtils.UNKNOWN;
        }
        this.f20682c = str3;
        f(str);
        g(str2);
        b();
        u7.c.f17176a.n("ClientProperties", d(i.instance.getApplicationContext(), "Created ClientProperties:", str));
    }

    private void b() {
        JSONObject jSONObject = new JSONObject();
        this.f20683d = jSONObject;
        try {
            jSONObject.put(RemoteConfigConstants.RequestFieldKey.APP_ID, this.f20680a);
            this.f20683d.put(RemoteConfigConstants.RequestFieldKey.APP_VERSION, x0.a(i.instance.getApplicationContext()));
            this.f20683d.put("deviceFamily", a.MOBILE.name());
            this.f20683d.put(q.f32953g, C0281d.ANDROID.name());
            this.f20683d.put("osName", s9.i.f27889a.a());
            this.f20683d.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
            this.f20683d.put("deviceModel", Build.MODEL);
            this.f20683d.put("deviceManufacture", Build.MANUFACTURER);
            this.f20683d.put("integration", c.MOBILE_SDK.name());
            this.f20683d.put("integrationVersion", this.f20681b);
            this.f20683d.put(SessionDescription.ATTR_TYPE, ".ClientProperties");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(b.PHOTO_SHARING.name()).put(b.CO_APP.name()).put(b.RICH_CONTENT.name()).put(b.SECURE_FORMS.name()).put(b.AUTO_MESSAGES.name()).put(b.QUICK_REPLIES.name()).put(b.MULTI_DIALOG.name());
            if (m7.b.b(x7.a.enable_file_sharing)) {
                jSONArray.put(b.FILE_SHARING.name());
            }
            if (m7.b.b(x7.a.enable_markdown_hyperlink)) {
                jSONArray.put(b.MARKDOWN_HYPERLINKS.name());
            }
            this.f20683d.put("features", jSONArray);
            this.f20683d.put(RemoteConfigConstants.RequestFieldKey.TIME_ZONE, TimeZone.getDefault().getID());
        } catch (JSONException e10) {
            u7.c.f17176a.e("ClientProperties", r7.a.ERR_0000008F, "JSONException while adding properties to JSON Object.", e10);
        }
    }

    @NonNull
    public static String d(@NonNull Context context, @NonNull String str, @Nullable String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n========================================\n");
        sb2.append(str);
        sb2.append("\n----------------------------------------\nDevice Family:      ");
        sb2.append(a.MOBILE.name());
        sb2.append("\nOS:                 ");
        sb2.append(C0281d.ANDROID.name());
        sb2.append("\nOS Name:            ");
        sb2.append(s9.i.f27889a.a());
        sb2.append("\nOS Version:         ");
        sb2.append(Build.VERSION.RELEASE);
        sb2.append("\nOS Codename:        ");
        sb2.append(Build.VERSION.CODENAME);
        sb2.append("\nAPI Version:        ");
        sb2.append(Build.VERSION.SDK_INT);
        sb2.append("\nDevice Model:       ");
        sb2.append(Build.MODEL);
        sb2.append("\nDevice Maker:       ");
        sb2.append(Build.MANUFACTURER);
        sb2.append("\n");
        if (str2 != null) {
            str3 = "Host App ID:        " + str2 + "\n";
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append("Host App Version:   ");
        sb2.append(x0.a(context));
        sb2.append("\nLP Client:          ");
        sb2.append(c.MOBILE_SDK.name());
        sb2.append("\nLP Client Version:  ");
        sb2.append("5.20.1");
        sb2.append("\n========================================");
        return sb2.toString();
    }

    private boolean e(JSONArray jSONArray) throws JSONException {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (jSONArray.getString(i10).equals(b.CO_BROWSE.name())) {
                return true;
            }
        }
        return false;
    }

    private void f(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f20680a = w7.b.e().i("APP_ID_PREFERENCE_KEY", "appLevelPreferences", "");
            return;
        }
        this.f20680a = str;
        w7.b.e().n("APP_ID_PREFERENCE_KEY", "appLevelPreferences", this.f20680a);
    }

    private void g(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f20681b = w7.b.e().i("SDK_VERSION_PREFERENCE_KEY", "appLevelPreferences", "");
            return;
        }
        String i10 = w7.b.e().i("SDK_VERSION_PREFERENCE_KEY", "appLevelPreferences", "");
        if (!TextUtils.isEmpty(i10) && !i10.equals(str)) {
            w7.b.e().k("SDK_VERSION_CHANGED_CLEAR_DATABASE_KEY", "appLevelPreferences", true);
        }
        this.f20681b = str;
        w7.b.e().n("SDK_VERSION_PREFERENCE_KEY", "appLevelPreferences", this.f20681b);
    }

    public void a() {
        w7.b.e().j("APP_ID_PREFERENCE_KEY", "appLevelPreferences");
        w7.b.e().j("SDK_VERSION_PREFERENCE_KEY", "appLevelPreferences");
        w7.b.e().j("SDK_VERSION_CHANGED_CLEAR_DATABASE_KEY", "appLevelPreferences");
    }

    public String c() {
        if (m7.b.b(x7.a.lp_enable_voice_video_call)) {
            try {
                if (!e(this.f20683d.getJSONArray("features"))) {
                    this.f20683d.getJSONArray("features").put(b.CO_BROWSE.name());
                }
            } catch (JSONException e10) {
                u7.c.f17176a.e("ClientProperties", r7.a.ERR_0000008F, "JSONException while adding properties to JSON Object.", e10);
            }
        }
        return this.f20683d.toString();
    }

    public d() {
        this((String) null, (String) null);
    }
}
