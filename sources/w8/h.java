package w8;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import t8.e;
import z8.f;

public class h implements c {

    /* renamed from: a  reason: collision with root package name */
    private String f18864a = "12345678";

    /* renamed from: b  reason: collision with root package name */
    private String f18865b;

    /* renamed from: c  reason: collision with root package name */
    String f18866c;

    /* renamed from: d  reason: collision with root package name */
    private String f18867d;

    /* renamed from: e  reason: collision with root package name */
    String f18868e;

    /* renamed from: f  reason: collision with root package name */
    String f18869f;

    /* renamed from: g  reason: collision with root package name */
    private String f18870g;

    /* renamed from: h  reason: collision with root package name */
    String f18871h;

    /* renamed from: i  reason: collision with root package name */
    private List<String> f18872i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    protected g<Void, Exception> f18873j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f18874k;

    class a implements g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            h.this.b(exc);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            h.this.c(str);
        }
    }

    public h(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<String> list, boolean z10) {
        this.f18870g = str;
        this.f18865b = str4;
        this.f18868e = str2;
        this.f18866c = str3;
        this.f18867d = str5;
        this.f18869f = str6;
        this.f18871h = str7;
        this.f18872i = list;
        this.f18874k = z10;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(RemoteConfigConstants.RequestFieldKey.APP_ID, this.f18866c);
            jSONObject.put("lpid", this.f18868e);
            jSONObject.put("platform", this.f18869f);
            jSONObject.put("pnToken", this.f18865b);
            jSONObject.put("deviceId", this.f18864a);
            jSONObject.put("jwt", this.f18867d);
            jSONObject.put("authType", this.f18871h);
            jSONObject.put("outboundMessagingSupport", true);
            jSONObject.put("outboundMessagingRichContent", true);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public void b(Exception exc) {
        if (exc != null) {
            u7.c.f17176a.b("PushRequest", "onError ", exc);
            g<Void, Exception> gVar = this.f18873j;
            if (gVar != null) {
                gVar.onError(new Exception("Failed to register to pusher. response message = ", exc));
                return;
            }
            return;
        }
        g<Void, Exception> gVar2 = this.f18873j;
        if (gVar2 != null) {
            gVar2.onError(new Exception("Failed to register to pusher."));
        }
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (!TextUtils.isEmpty(jSONObject.optString("pnToken"))) {
                    u7.c cVar = u7.c.f17176a;
                    cVar.a("PushRequest", "onSuccess " + str);
                    g<Void, Exception> gVar = this.f18873j;
                    if (gVar != null) {
                        gVar.onSuccess(null);
                        return;
                    }
                    return;
                }
                String optString = jSONObject.optString(WebComponentsConstants.StarsWebConstants.MESSAGE);
                if (!TextUtils.isEmpty(optString)) {
                    b(new Exception(optString));
                    return;
                }
                b(new Exception("Empty register pusher response " + str));
            } catch (JSONException unused) {
                b(new Exception(str));
            }
        } else {
            b(new Exception("Empty response!"));
        }
    }

    public h d(g<Void, Exception> gVar) {
        this.f18873j = gVar;
        return this;
    }

    public void execute() {
        f fVar;
        JSONObject a10 = a();
        if (this.f18874k) {
            fVar = f.PUSHER_REGISTER_REQ;
        } else {
            fVar = f.PUSHER_UNREGISTER_REQ;
        }
        v8.c cVar = new v8.c(this.f18870g, fVar);
        e eVar = new e(a10);
        cVar.m(eVar);
        cVar.o(this.f18872i);
        u7.c cVar2 = u7.c.f17176a;
        cVar2.i("PushRequest", "Pusher url " + this.f18870g);
        cVar2.a("PushRequest", "pusherJson " + a10.toString());
        cVar2.a("PushRequest", "pusherJson body " + eVar.toString());
        cVar.n(new a());
        s8.c.d(cVar);
    }
}
