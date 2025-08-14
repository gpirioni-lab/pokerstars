package b7;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.liveperson.infra.b;
import f7.h;
import n8.f;
import org.json.JSONException;
import org.json.JSONObject;
import s9.c0;
import u7.c;
import x7.a;

public class d extends o {

    /* renamed from: b  reason: collision with root package name */
    public String f17227b;

    /* renamed from: c  reason: collision with root package name */
    public h f17228c;

    /* renamed from: d  reason: collision with root package name */
    public String f17229d;

    /* renamed from: e  reason: collision with root package name */
    public String f17230e;

    /* renamed from: f  reason: collision with root package name */
    public b f17231f;

    /* renamed from: g  reason: collision with root package name */
    public String f17232g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f17233h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f17234i = false;

    public d(String str, h hVar, String str2, String str3, @Nullable b bVar) {
        this.f17228c = hVar;
        this.f17227b = str;
        this.f17229d = str2;
        this.f17230e = str3;
        this.f17231f = bVar;
    }

    private void d() {
        c9.d dVar = c9.d.f17408a;
        String j10 = dVar.j();
        if (TextUtils.isEmpty(j10) && m7.b.b(a.show_outbound_in_app_message)) {
            j10 = dVar.k(this.f17229d);
        }
        if (!TextUtils.isEmpty(j10)) {
            f h10 = dVar.h(j10, this.f17229d);
            if (h10 != null && h10.c().f() && !h10.o()) {
                c.f17176a.a("ConsumerRequestConversation", "useOutboundCampaignIfAvailable: We have a valid outbound Campaign Info. Use it for consumer's conversation request.");
                this.f17233h = true;
                this.f17231f = h10.c();
                this.f17232g = h10.n();
                if (h10.j() != null) {
                    this.f17234i = true;
                }
                dVar.e(this.f17229d, j10);
            } else if (h10 != null && h10.o()) {
                c.f17176a.a("ConsumerRequestConversation", "useOutboundCampaignIfAvailable: Outbound campaign has expired...");
            }
        }
    }

    public String a() {
        return "cm.ConsumerRequestConversation";
    }

    /* access modifiers changed from: protected */
    public void b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("APP_ID", this.f17227b);
        JSONObject jSONObject3 = new JSONObject();
        d();
        b bVar = this.f17231f;
        if (bVar == null || bVar.a() == null || this.f17231f.c() == null) {
            jSONObject3.put(SessionDescription.ATTR_TYPE, "MobileAppContext");
        } else {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("campaignId", this.f17231f.a());
            jSONObject4.put("engagementId", this.f17231f.c());
            this.f17224a.put("campaignInfo", jSONObject4);
            if (this.f17231f.f()) {
                jSONObject3.put(SessionDescription.ATTR_TYPE, "MobileAppContext");
            } else {
                jSONObject3.put(SessionDescription.ATTR_TYPE, "SharkContext");
            }
            if (!TextUtils.isEmpty(this.f17231f.b())) {
                jSONObject3.put("interactionContextId", this.f17231f.b());
            }
            if (this.f17231f.d() != null) {
                jSONObject3.put("sessionId", this.f17231f.d());
            }
            if (this.f17231f.e() != null) {
                jSONObject3.put("visitorId", this.f17231f.e());
            }
        }
        jSONObject3.put("lang", c0.b().f());
        this.f17224a.put("conversationContext", jSONObject3);
        this.f17224a.put("context", jSONObject2);
        this.f17224a.put("ttrDefName", this.f17228c.name());
        this.f17224a.put("brandId", this.f17229d);
        if (TextUtils.isEmpty(this.f17230e)) {
            this.f17224a.put("skillId", -1);
        } else {
            this.f17224a.put("skillId", this.f17230e);
        }
        jSONObject.put("body", this.f17224a);
    }
}
