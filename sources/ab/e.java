package ab;

import android.text.TextUtils;
import com.google.firebase.messaging.Constants;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import com.liveperson.infra.i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.json.JSONArray;
import org.json.JSONObject;
import sa.j0;
import sa.r0;
import sa.z;
import w7.b;

public class e implements c {
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static Map<String, Integer> f19005g;

    /* renamed from: a  reason: collision with root package name */
    private final j0 f19006a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f19007b;

    /* renamed from: c  reason: collision with root package name */
    private g<Integer, Exception> f19008c;

    /* renamed from: d  reason: collision with root package name */
    private String f19009d;

    /* renamed from: e  reason: collision with root package name */
    private k7.a f19010e;

    /* renamed from: f  reason: collision with root package name */
    private f f19011f;

    class a implements g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (exc != null) {
                try {
                    String string = new JSONObject(e.this.r(exc.getMessage())).getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObject = new JSONObject(string);
                        String string2 = jSONObject.getString("statusCode");
                        String string3 = jSONObject.getString("internalCode");
                        if (string2.equals("404") || string3.equals("23")) {
                            e.this.q(0);
                        } else {
                            u7.c cVar = u7.c.f17176a;
                            r7.a aVar = r7.a.ERR_000000DC;
                            cVar.e("GetUnreadMessagesCountCommand", aVar, "Failed to send get unread message count to pusher. (http status: " + string2 + ", internal: " + string3 + ")", exc);
                            e eVar = e.this;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Server error: ");
                            sb2.append(exc.getMessage());
                            eVar.p(new Exception(sb2.toString()));
                        }
                        e.this.t();
                    }
                } catch (Exception e10) {
                    u7.c.f17176a.e("GetUnreadMessagesCountCommand", r7.a.ERR_000000DD, "Failed to parse unread message count exception from pusher.", e10);
                    e.this.p(e10);
                }
            }
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    int i10 = 0;
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i11);
                        int optInt = jSONObject.optInt("badge");
                        String optString = jSONObject.optString("conversationId");
                        if (e.f19005g == null) {
                            Map unused = e.f19005g = new HashMap();
                        }
                        e.f19005g.put(optString, Integer.valueOf(optInt));
                        i10 += optInt;
                    }
                    e.this.t();
                    b.e().l("badge_count", e.this.f19007b, i10);
                    e.this.q(i10);
                } catch (Exception e10) {
                    e.this.p(e10);
                }
            } else {
                u7.c.f17176a.d("GetUnreadMessagesCountCommand", r7.a.ERR_000000DB, "Returned an empty response from pusher");
            }
        }
    }

    public e(j0 j0Var, String str, String str2, k7.a aVar, g<Integer, Exception> gVar) {
        this.f19006a = j0Var;
        this.f19007b = str;
        this.f19009d = str2;
        this.f19008c = gVar;
        this.f19010e = aVar;
    }

    private String j(String str, String str2) {
        return String.format("https://%s/api/account/%s/device/unread-messages-count?appId=%s&lpId=%s&v=2.0", new Object[]{str, this.f19007b, this.f19009d, str2});
    }

    public static void k() {
        u7.c.f17176a.a("GetUnreadMessagesCountCommand", "Removing all mapped unread count data");
        f19005g = null;
    }

    public static Map<String, Integer> m() {
        return f19005g;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(Exception exc) {
        if (exc instanceof SSLPeerUnverifiedException) {
            this.f19006a.f28021l.n(r0.INVALID_CERTIFICATE, exc.getMessage());
            this.f19006a.f28021l.t(z.INVALID_CERTIFICATE, exc.getMessage());
        }
        this.f19008c.onError(exc);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(int i10) {
        this.f19008c.onSuccess(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public void p(Exception exc) {
        if (this.f19008c != null) {
            i.instance.postOnMainThread(new d(this, exc));
        }
    }

    /* access modifiers changed from: private */
    public void q(int i10) {
        if (this.f19008c != null) {
            i.instance.postOnMainThread(new c(this, i10));
        }
    }

    /* access modifiers changed from: private */
    public String r(String str) {
        return str.substring(str.indexOf(123));
    }

    private void s() {
        if (this.f19011f == null) {
            this.f19011f = new f(this.f19007b, this.f19006a);
        }
        List<String> c10 = this.f19011f.c();
        String d10 = this.f19011f.d();
        if (TextUtils.isEmpty(d10)) {
            u7.c.f17176a.p("GetUnreadMessagesCountCommand", "sendRequest: Failed to get consumerId. Quit get badge counter");
            p(new Exception("Unable to make request. Error: Missing consumerId"));
            return;
        }
        String e10 = this.f19011f.e();
        if (TextUtils.isEmpty(e10)) {
            u7.c.f17176a.d("GetUnreadMessagesCountCommand", r7.a.ERR_0000014C, "sendRequest: pusherDomain does not exists. Failed to get badge counter");
            p(new Exception("Unable to make request. Error: Missing domain"));
            return;
        }
        String j10 = j(e10, d10);
        String a10 = this.f19011f.a();
        if (a10 == null) {
            p(new Exception("Unable to make request. Error: Authorization failed. Token is missing or is invalid"));
        } else {
            new w8.c(j10, a10, c10, new a()).execute();
        }
    }

    /* access modifiers changed from: private */
    public void t() {
        b.e().m("badge_timestamp", this.f19007b, System.currentTimeMillis());
    }

    public void l() {
        if (f19005g == null) {
            f19005g = new HashMap();
            s();
            return;
        }
        Integer num = 0;
        for (String str : f19005g.keySet()) {
            num = Integer.valueOf(num.intValue() + f19005g.get(str).intValue());
        }
        q(num.intValue());
    }
}
