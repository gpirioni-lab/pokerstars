package za;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f7.f;
import gb.o3;
import gb.z3;
import org.json.JSONException;
import org.json.JSONObject;
import r7.a;
import s9.f0;
import s9.m;
import s9.v0;
import sa.j0;
import u7.c;

public class n0 extends k0 {

    /* renamed from: h  reason: collision with root package name */
    private String f28997h;

    /* renamed from: i  reason: collision with root package name */
    private String f28998i;

    /* renamed from: j  reason: collision with root package name */
    private String f28999j;

    /* renamed from: k  reason: collision with root package name */
    private String f29000k;

    /* renamed from: l  reason: collision with root package name */
    private String f29001l;

    public n0(j0 j0Var, String str, String str2, f0 f0Var, String str3, String str4, String str5, String str6, String str7) {
        super(j0Var, str, str2, f0Var);
        this.f28982b = str2;
        this.f28983c = str;
        this.f28984d = f0Var;
        this.f28997h = str5;
        this.f28998i = str4;
        this.f29000k = str3;
        this.f28999j = str6;
        this.f29001l = str7;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(z3 z3Var, Long l10) {
        c cVar = c.f17176a;
        cVar.i("SendMessageWithURLCommand", "Send message, time: " + z3Var.i());
        if (z3Var.s() != z3.b.OFFLINE) {
            u();
        }
    }

    private JSONObject y(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("title", this.f28998i);
            jSONObject2.put(OTUXParamsKeys.OT_UX_DESCRIPTION, this.f28997h);
            jSONObject2.put("image_url", this.f28999j);
            jSONObject2.put("original_message", str);
            jSONObject2.put("original_url_to_parse", this.f29000k);
            jSONObject2.put("site_name_url_to_parse", this.f29001l);
            jSONObject.put("message_with_url", jSONObject2);
            return jSONObject;
        } catch (JSONException e10) {
            c.f17176a.e("SendMessageWithURLCommand", a.ERR_000000D4, "generateJSON exception", e10);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(z3 z3Var) {
        p(z3Var);
    }

    /* access modifiers changed from: protected */
    public void f(String str, f0 f0Var, z3.b bVar) {
        f0 f0Var2 = f0Var;
        f0Var2.e(y(f0Var.a()).toString());
        this.f28986f = v0.a();
        c cVar = c.f17176a;
        cVar.i("SendMessageWithURLCommand", "addMessageWithURLToDBAndSend: mEventId = " + this.f28986f + " dialog id = " + f0Var2);
        z3 j10 = j(str, f0Var, bVar);
        cVar.i("SendMessageWithURLCommand", "addMessageWithURLToDBAndSend: chatMessage.MessageType = " + j10.t() + " MessageState() = " + j10.s());
        this.f28981a.f28012c.a1(j10, true).i(new l0(this, j10)).g(new m0(this, j10)).c();
        if (this.f28984d.d()) {
            this.f28981a.f28012c.a1(new z3(j10.g(), f0Var.b(), 1 + j10.i(), j10.b(), this.f28986f + "-mm", z3.c.SYSTEM_MASKED, z3.b.RECEIVED, -3, com.liveperson.api.response.model.c.text_plain.getText(), m.NONE), true).c();
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public z3 j(String str, f0 f0Var, z3.b bVar) {
        z3.c cVar;
        if (f0Var.d()) {
            cVar = z3.c.CONSUMER_URL_MASKED;
        } else {
            cVar = z3.c.CONSUMER_URL;
        }
        return new z3(this.f28985e, f0Var.a(), System.currentTimeMillis(), str, this.f28986f, cVar, bVar, m.NONE);
    }

    /* access modifiers changed from: protected */
    public void u() {
        o3 u10 = this.f28981a.f28014e.u();
        if (u10 != null) {
            c cVar = c.f17176a;
            cVar.a("SendMessageWithURLCommand", "sendMessageIfDialogIsOpen: " + u10.o());
            if (u10.o() == f.OPEN) {
                t(u10.g(), i(this.f28981a, this.f28986f, this.f28983c, this.f28982b, u10.g(), u10.e()));
            } else if (u10.o() == f.PENDING) {
                u10.l().b(i(this.f28981a, this.f28986f, this.f28983c, this.f28982b, (String) null, (String) null));
            }
        }
    }
}
