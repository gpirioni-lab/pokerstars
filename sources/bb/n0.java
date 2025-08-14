package bb;

import android.text.TextUtils;
import com.liveperson.infra.g;
import com.liveperson.infra.i;
import com.pokerstars.mpsrv.mpsrvConstants;
import gb.f;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s9.x0;
import sa.r0;
import sa.z;
import u7.c;
import w7.b;

public class n0 extends c {

    /* renamed from: d  reason: collision with root package name */
    public final String f20487d = "messaging.consumer.unmasked.conversation.after.closed.minutes";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final cb.a f20488e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f20489f = true;

    /* renamed from: g  reason: collision with root package name */
    private boolean f20490g = true;

    /* renamed from: h  reason: collision with root package name */
    private boolean f20491h = true;

    /* renamed from: i  reason: collision with root package name */
    private boolean f20492i = true;

    /* renamed from: j  reason: collision with root package name */
    private boolean f20493j = false;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public String f20494k;

    /* renamed from: l  reason: collision with root package name */
    private String f20495l;

    class a implements g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (exc instanceof SSLPeerUnverifiedException) {
                n0.this.f20439b.b(r0.INVALID_CERTIFICATE, z.INVALID_CERTIFICATE, exc);
            } else {
                n0.this.f20439b.a();
            }
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            if (!TextUtils.isEmpty(str)) {
                String unused = n0.this.f20494k = null;
                if (n0.this.n(str)) {
                    c cVar = c.f17176a;
                    cVar.a("SiteSettingsFetcherTask", "onSuccess: Got photo sharing enable value from site settings: " + n0.this.f20489f);
                } else {
                    c.f17176a.p("SiteSettingsFetcherTask", "onSuccess: Cannot get photo sharing enable value from site settings. Use default (true)");
                }
                if (n0.this.f20494k != null) {
                    c cVar2 = c.f17176a;
                    cVar2.a("SiteSettingsFetcherTask", "onSuccess: Checking SDK version against version from site-settings");
                    db.g f10 = n0.this.f20488e.f(n0.this.f20451a);
                    if (f10 != null) {
                        f10.e(n0.this.f20494k);
                    } else {
                        cVar2.a("SiteSettingsFetcherTask", "onSuccess: did not get connection cache params for brand with id: " + n0.this.f20451a);
                    }
                    if (!x0.b(n0.this.f20494k)) {
                        n0.this.f20439b.b(r0.VERSION, z.INVALID_SDK_VERSION, new Exception("Current SDK version is smaller than the one from the server (" + n0.this.f20494k + "). SDK will not connect. Please upgrade SDK. "));
                        return;
                    }
                } else {
                    c.f17176a.p("SiteSettingsFetcherTask", "onSuccess: did not get min SDK version from site-settings. Ignore and continue as usual");
                }
                f.v();
                n0.this.f20439b.a();
            }
        }
    }

    public n0(cb.a aVar) {
        this.f20488e = aVar;
    }

    /* access modifiers changed from: private */
    public boolean n(String str) {
        try {
            this.f20489f = true;
            JSONArray jSONArray = new JSONArray(str);
            int i10 = -1;
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                String string = jSONObject.getString(TtmlNode.ATTR_ID);
                if (string.equalsIgnoreCase("messaging.file.sharing.enabled")) {
                    if (jSONObject.getJSONObject("propertyValue").getString("value").equalsIgnoreCase(mpsrvConstants.PYRC2LFalse)) {
                        this.f20489f = false;
                        c.f17176a.a("SiteSettingsFetcherTask", "parseConfigurationData: photo sharing is disabled in SiteSettings");
                    }
                } else if (string.equalsIgnoreCase("messaging.audio.sharing.enabled")) {
                    String string2 = jSONObject.getJSONObject("propertyValue").getString("value");
                    if (string2.equalsIgnoreCase(mpsrvConstants.PYRC2LFalse)) {
                        this.f20490g = false;
                    } else if (string2.equalsIgnoreCase(mpsrvConstants.PYRC2LTrue)) {
                        this.f20490g = true;
                    }
                    c cVar = c.f17176a;
                    cVar.a("SiteSettingsFetcherTask", "parseConfigurationData: audio sharing is enabled in SiteSettings = " + this.f20490g);
                } else if (string.equalsIgnoreCase("messaging.android.sdk.min.version")) {
                    this.f20494k = jSONObject.getJSONObject("propertyValue").getString("value");
                    c cVar2 = c.f17176a;
                    cVar2.a("SiteSettingsFetcherTask", "onSuccess: minSdkVersion from site-settings: " + this.f20494k);
                } else if (string.equalsIgnoreCase("messaging.android.sdk.analytics.enabled")) {
                    if (jSONObject.getJSONObject("propertyValue").getString("value").equalsIgnoreCase(mpsrvConstants.PYRC2LFalse)) {
                        this.f20491h = false;
                        c.f17176a.a("SiteSettingsFetcherTask", "parseConfigurationData: sdk analytics is disabled in SiteSettings");
                    }
                } else if (string.equalsIgnoreCase("messaging.sdk.event.manager.domain")) {
                    this.f20495l = jSONObject.getJSONObject("propertyValue").getString("value");
                } else if (string.equalsIgnoreCase("le.site.cobrowse.controllerBotPreferredForSystemMessages")) {
                    this.f20492i = jSONObject.getJSONObject("propertyValue").getString("value").equalsIgnoreCase(mpsrvConstants.PYRC2LFalse);
                    c cVar3 = c.f17176a;
                    cVar3.a("SiteSettingsFetcherTask", "enableTranscendentMessages: " + this.f20492i);
                } else if (string.equalsIgnoreCase("messaging.file.sharing.blurThumbnails")) {
                    if (jSONObject.getJSONObject("propertyValue").getString("value").equalsIgnoreCase(mpsrvConstants.PYRC2LTrue)) {
                        this.f20493j = true;
                        c.f17176a.a("SiteSettingsFetcherTask", "parseConfigurationData: File sharing thumbnail blur is enabled in SiteSettings");
                    }
                } else if (string.equalsIgnoreCase("messaging.consumer.unmasked.conversation.after.closed.minutes")) {
                    i10 = jSONObject.getJSONObject("propertyValue").getInt("value");
                }
            }
            c cVar4 = c.f17176a;
            cVar4.a("SiteSettingsFetcherTask", "onSuccess: site settings enablePhotoSharing is: " + this.f20489f);
            b.e().k("site_settings_photo_sharing_enabled_preference_key", "appLevelPreferences", this.f20489f);
            b.e().k("site_settings_voice_sharing_enabled_preference_key", "appLevelPreferences", this.f20490g);
            b.e().k("site_settings_sdk_analytics_enabled_preference_key", "appLevelPreferences", this.f20491h);
            b.e().k("enable_transcendent_messages_preference_key", "appLevelPreferences", this.f20492i);
            b.e().n("site_settings_event_manager_domain_preference_key", "appLevelPreferences", this.f20495l);
            b.e().k("site_settings_thumbnail_blur_enabled_preference_key", "appLevelPreferences", this.f20493j);
            b.e().l("SITE_SETTING_DATA_MASKING_PREFERENCE_KEY", "appLevelPreferences", i10);
            i.instance.getAnalyticsService().o(this.f20491h);
            return true;
        } catch (JSONException e10) {
            c.f17176a.q("SiteSettingsFetcherTask", "parseConfigurationData: error fetching photo sharing enabled from site settings. Use default (true)", e10);
            return false;
        }
    }

    public String d() {
        return "SiteSettingsFetcherTask";
    }

    public void execute() {
        c.f17176a.a("SiteSettingsFetcherTask", "Running site settings check task...");
        f.w();
        new w8.i(this.f20488e.j(this.f20451a, "acCdnDomain"), this.f20451a, this.f20488e.d(this.f20451a), new a()).execute();
    }
}
