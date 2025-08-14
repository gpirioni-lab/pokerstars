package w8;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.infra.g;
import com.liveperson.infra.r;
import java.util.List;
import java.util.Objects;
import k7.b;
import org.json.JSONException;
import org.json.JSONObject;
import r7.a;
import u7.c;

public class j extends h {

    /* renamed from: l  reason: collision with root package name */
    private r f18881l;

    public j(String str, String str2, String str3, String str4, String str5, List<String> list) {
        super(str, str2, str3, (String) null, (String) null, str4, str5, list, false);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public JSONObject a() {
        boolean z10;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(RemoteConfigConstants.RequestFieldKey.APP_ID, this.f18866c);
            jSONObject.put("lpid", this.f18868e);
            jSONObject.put("platform", this.f18869f);
            if (this.f18881l != r.AGENT || !Objects.equals(this.f18871h, b.AUTH.name())) {
                z10 = false;
            } else {
                z10 = true;
            }
            jSONObject.put("softDelete", z10);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public void b(Exception exc) {
        if (exc != null) {
            c cVar = c.f17176a;
            cVar.b("UnregisterPushRequest", "onError ", exc);
            if (this.f18873j == null) {
                return;
            }
            if (exc.getMessage().contains("Token not found")) {
                cVar.a("UnregisterPushRequest", "handleError: token not found on pusher. Return success");
                this.f18873j.onSuccess(null);
                return;
            }
            this.f18873j.onError(new Exception("Failed to unregister to pusher. response message = ", exc));
        }
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            c cVar = c.f17176a;
            cVar.a("UnregisterPushRequest", "onSuccess " + str);
            g<Void, Exception> gVar = this.f18873j;
            if (gVar != null) {
                gVar.onSuccess(null);
                return;
            }
            return;
        }
        c.f17176a.d("UnregisterPushRequest", a.ERR_0000004D, "Unregister pusher with empty response");
    }

    public j e(r rVar) {
        this.f18881l = rVar;
        return this;
    }
}
