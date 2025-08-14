package ab;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.Constants;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import com.liveperson.infra.l;
import com.liveperson.infra.n;
import gb.j4;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sa.j0;
import t8.e;
import v8.d;
import z8.f;

public class i implements c {

    /* renamed from: f  reason: collision with root package name */
    private static HashSet<String> f19028f;

    /* renamed from: a  reason: collision with root package name */
    private final j0 f19029a;

    /* renamed from: b  reason: collision with root package name */
    private String f19030b;

    /* renamed from: c  reason: collision with root package name */
    private String f19031c;

    /* renamed from: d  reason: collision with root package name */
    private String f19032d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public g<String, Exception> f19033e;

    class a implements g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (exc != null) {
                try {
                    String string = new JSONObject(i.this.g(exc.getMessage())).getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObject = new JSONObject(string);
                        String string2 = jSONObject.getString("statusCode");
                        String string3 = jSONObject.getString("internalCode");
                        if (string2.equals("404") || string3.equals("23")) {
                            i.this.f19033e.onSuccess("");
                            return;
                        }
                        u7.c cVar = u7.c.f17176a;
                        r7.a aVar = r7.a.ERR_000000E0;
                        cVar.e("SendReadAcknowledgementCommand", aVar, "Failed to send read acknowledgement to pusher. (http status: " + string2 + ", internal: " + string3 + ")", exc);
                    }
                } catch (Exception e10) {
                    u7.c.f17176a.e("SendReadAcknowledgementCommand", r7.a.ERR_000000E1, "Failed to parse unread message count exception from pusher.", e10);
                }
            }
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    u7.c cVar = u7.c.f17176a;
                    cVar.a("SendReadAcknowledgementCommand", "onSuccess: " + str);
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        i.this.f19033e.onSuccess(jSONArray.getJSONObject(i10).getString("conversationId"));
                    }
                    return;
                }
                u7.c.f17176a.d("SendReadAcknowledgementCommand", r7.a.ERR_000000DE, "Received empty response from pusher for read ack request");
            } catch (JSONException e10) {
                u7.c.f17176a.e("SendReadAcknowledgementCommand", r7.a.ERR_000000DF, "Failed to parse read-ack response: ", e10);
            }
        }
    }

    public i(j0 j0Var, String str, String str2, String str3, g<String, Exception> gVar) {
        this.f19029a = j0Var;
        this.f19030b = str;
        this.f19031c = str2;
        this.f19032d = str3;
        this.f19033e = gVar;
    }

    public static void d() {
        if (f19028f != null) {
            u7.c.f17176a.a("SendReadAcknowledgementCommand", "Removing all cached conversation ids");
            f19028f.clear();
        }
    }

    /* access modifiers changed from: private */
    public String g(String str) {
        return str.substring(str.indexOf(123));
    }

    /* access modifiers changed from: private */
    /* renamed from: h */
    public void f(String str) {
        String k10 = this.f19029a.f28011b.k(this.f19030b);
        JSONObject e10 = e();
        d dVar = new d(str, f.PUSHER_CLEAR_BADGE_COUNT_REQ);
        dVar.m(new e(e10));
        dVar.a("authorization", "bearer " + k10);
        dVar.n(new a());
        u7.c cVar = u7.c.f17176a;
        cVar.a("SendReadAcknowledgementCommand", "Sending read ack to pusher for: " + this.f19032d);
        s8.c.d(dVar);
    }

    private void i(String str) {
        if (l.a()) {
            f(str);
        } else {
            new j4(new h(this, str)).execute();
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("consumerId", this.f19029a.f28015f.T(this.f19030b));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(0, this.f19032d);
            jSONObject.put("conversationIds", jSONArray);
        } catch (Exception e10) {
            u7.c.f17176a.e("SendReadAcknowledgementCommand", r7.a.ERR_000000E2, "getBody: ", e10);
        }
        return jSONObject;
    }

    public void execute() {
        if (f19028f == null) {
            f19028f = new HashSet<>();
        }
        n d10 = this.f19029a.E().d();
        boolean a02 = this.f19029a.a0(this.f19031c);
        u7.c cVar = u7.c.f17176a;
        cVar.a("SendReadAcknowledgementCommand", "isDialog " + this.f19031c + " Closed: " + a02 + " historyStateToDisplay: " + d10);
        if (a02 && d10 == n.OPEN) {
            return;
        }
        if ((!a02 && d10 == n.CLOSE) || !com.liveperson.infra.e.b().a(this.f19030b)) {
            return;
        }
        if (f19028f.contains(this.f19032d)) {
            cVar.a("SendReadAcknowledgementCommand", "Already acknowledged conversation: " + this.f19032d);
            this.f19033e.onSuccess(this.f19032d);
            return;
        }
        f19028f.add(this.f19032d);
        i(String.format("https://%s/api/account/%s/device/read-ack", new Object[]{this.f19029a.f28011b.j(this.f19030b, "pusher"), this.f19030b}));
    }
}
