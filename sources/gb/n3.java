package gb;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c9.d;
import com.liveperson.api.response.model.j;
import com.liveperson.api.response.model.q;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import f7.h;
import gb.r2;
import gb.z3;
import h7.g;
import java.util.List;
import n8.f;
import o7.e;
import org.json.JSONException;
import org.json.JSONObject;
import s9.c0;
import s9.m;
import sa.j0;
import u7.c;

public class n3 {

    /* renamed from: a  reason: collision with root package name */
    protected final j0 f25756a;

    private class b implements r2.f.a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final z3 f25757a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f25758b;

        public void a(boolean z10) {
            if (z10) {
                n3.this.f25756a.f28012c.a1(this.f25757a, false).c();
                if (this.f25757a.s() != z3.b.OFFLINE) {
                    n3.this.f25756a.f28012c.K2(this.f25757a, this.f25758b);
                } else {
                    n3.this.f25756a.f28012c.h1();
                }
            } else {
                n3.this.l();
            }
        }

        public void b() {
            n3.this.x().c();
        }

        private b(@NonNull z3 z3Var, @Nullable String str) {
            this.f25757a = z3Var;
            this.f25758b = str;
        }
    }

    public n3(j0 j0Var) {
        this.f25756a = j0Var;
    }

    public static void B(j0 j0Var, String str) {
        j0Var.f28013d.L1(str);
    }

    private void E(@NonNull String str, @NonNull String str2, @NonNull z3.c cVar) {
        boolean z10;
        k7.a i10 = this.f25756a.f28011b.i(str);
        if (i10 != null) {
            g.b bVar = g.b.f11616c;
            k7.b c10 = i10.c();
            String f10 = c0.b().f();
            if (cVar == z3.c.AGENT_STRUCTURED_CONTENT) {
                z10 = true;
            } else {
                z10 = false;
            }
            bVar.d(c10, f10, z10, str2);
            return;
        }
        c cVar2 = c.f17176a;
        cVar2.a("ConversationUtils", "getLPAuthenticationParams: getLPAuthenticationParams returns null for brand with id: " + str);
    }

    private z3 i(String str, long j10, String str2, int i10, z3.c cVar, String str3, z3.b bVar) {
        int i11 = i10;
        String str4 = str;
        this.f25756a.f28013d.s0(str4, "WELCOME_CONVERSATION_ID", j10);
        this.f25756a.f28014e.v0(str4, "WELCOME_CONVERSATION_ID", str3, (long) i11, j10);
        z3 z3Var = new z3("", str2, j10, str3, str3 + "-wm", cVar, bVar, m.NONE);
        z3Var.p(i11);
        return z3Var;
    }

    private void m() {
        this.f25756a.f28012c.h1();
    }

    private void n(String str, String str2) {
        f fVar;
        String str3;
        z3.c cVar;
        if (!TextUtils.isEmpty(str2)) {
            fVar = d.f17408a.h(str2, str);
        } else {
            fVar = null;
        }
        f fVar2 = fVar;
        if (fVar2 == null || TextUtils.isEmpty(fVar2.j())) {
            str3 = d.f17408a.i(str2, str);
        } else {
            str3 = o(fVar2.j(), fVar2);
        }
        String str4 = str3;
        if (fVar2 == null || !q(fVar2.j())) {
            cVar = z3.c.BRAND;
        } else {
            cVar = z3.c.AGENT_STRUCTURED_CONTENT;
        }
        z3.c cVar2 = cVar;
        String m10 = d.f17408a.m(str2, str);
        c cVar3 = c.f17176a;
        cVar3.a("ConversationUtils", "newOutboundMessage: " + str4 + "\nmsgType: " + cVar2.name());
        if (!TextUtils.isEmpty(str4)) {
            this.f25756a.f28012c.y1().g(new h3(this, str, str4, cVar2, fVar2, m10)).c();
            return;
        }
        cVar3.a("ConversationUtils", "displayOutboundCampaignMessage: Removing existing outbound welcome message");
        this.f25756a.f28012c.M2().c();
    }

    private String o(String str, f fVar) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("content")) {
                return jSONObject.optString("content");
            }
            if (!jSONObject.has(SessionDescription.ATTR_TYPE) || !jSONObject.optString(SessionDescription.ATTR_TYPE).equalsIgnoreCase(j.b.ContentEvent.name())) {
                return "";
            }
            String optString = jSONObject.optString(WebComponentsConstants.StarsWebConstants.MESSAGE);
            if (TextUtils.isEmpty(optString)) {
                return fVar.i();
            }
            return optString;
        } catch (JSONException e10) {
            c.f17176a.e("ConversationUtils", r7.a.ERR_00000161, "Exception while parsing json.", e10);
            return "";
        }
    }

    private boolean q(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has(SessionDescription.ATTR_TYPE) || !jSONObject.optString(SessionDescription.ATTR_TYPE).equalsIgnoreCase(j.b.RichContentEvent.name())) {
                return false;
            }
            return true;
        } catch (JSONException e10) {
            c.f17176a.e("ConversationUtils", r7.a.ERR_00000161, "Exception while parsing json.", e10);
            return false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(String str, String str2) {
        boolean B = this.f25756a.f28012c.F1().B(str);
        if (TextUtils.isEmpty(str2) && !B) {
            c.f17176a.a("ConversationUtils", "addWelcomeMessage: Requesting welcome message");
            y(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Boolean bool) {
        if (bool.booleanValue()) {
            m();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(String str, String str2, z3.c cVar, f fVar, String str3, String str4) {
        x().d();
        if (TextUtils.isEmpty(str4)) {
            z3 i10 = i(str, System.currentTimeMillis(), str2, -5, cVar, "KEY_WELCOME_DIALOG_ID", z3.b.READ);
            this.f25756a.f28012c.M2().c();
            if (fVar == null || fVar.o()) {
                c.f17176a.a("ConversationUtils", "displayOutboundCampaignMessage: message expired, skipped");
                return;
            }
            c.f17176a.a("ConversationUtils", "displayOutboundCampaignMessage: Adding new outbound campaign welcome message.");
            this.f25756a.f28012c.a1(i10, true).c();
            this.f25756a.G().h(str, str3, true, s7.a.READ, (String) null, (String) null, this.f25756a.A());
        } else if (!str2.equals(str4)) {
            z3 i11 = i(str, System.currentTimeMillis(), str2, -5, cVar, "KEY_WELCOME_DIALOG_ID", z3.b.READ);
            this.f25756a.G().h(str, str3, true, s7.a.READ, (String) null, (String) null, this.f25756a.A());
            if (fVar == null || fVar.o()) {
                c.f17176a.a("ConversationUtils", "displayOutboundCampaignMessage: Removing existing outbound welcome message");
                this.f25756a.f28012c.M2().c();
                return;
            }
            c.f17176a.a("ConversationUtils", "displayOutboundCampaignMessage: Updating existing outbound campaign welcome message with new one.");
            this.f25756a.f28012c.g3(i11).c();
            E(str, str3, cVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(e3 e3Var) {
        c.f17176a.a("ConversationUtils", "onResult: Calling agent details callback with null agent");
        this.f25756a.u0((a4) null, e3Var.n());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(String str, n8.b bVar, String str2) {
        boolean B = this.f25756a.f28012c.F1().B(str);
        if (TextUtils.isEmpty(str2) && !B) {
            c.f17176a.a("ConversationUtils", "addWelcomeMessage: Adding welcome message from view params");
            C(str, bVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(q.b bVar, String str, String str2, String str3, boolean z10, com.liveperson.infra.g gVar, boolean z11, a4 a4Var) {
        if (a4Var == null) {
            a4 a4Var2 = new a4("", "", bVar);
            a4Var2.w(str);
            this.f25756a.f28015f.l0(a4Var2);
            this.f25756a.f28012c.J2(a4Var2);
            c cVar = c.f17176a;
            cVar.i("ConversationUtils", "First time bringing information for another participant that joined conversation " + str2);
            z(str3, str, str2, z10, gVar);
        } else if (a4Var.D() || z11) {
            z(str3, str, str2, z10, gVar);
        } else if (gVar != null) {
            gVar.onSuccess(a4Var);
        }
    }

    /* access modifiers changed from: private */
    public e<Boolean> x() {
        return this.f25756a.f28012c.N2();
    }

    private void z(String str, String str2, String str3, boolean z10, com.liveperson.infra.g<a4, Exception> gVar) {
        if (!TextUtils.isEmpty(str2)) {
            new ib.b(this.f25756a, str, str2, str3, z10).j(gVar).execute();
        } else if (TextUtils.isEmpty(str3)) {
            c.f17176a.a("ConversationUtils", "sendUpdateUserRequest: no dialog id");
        } else {
            this.f25756a.f28013d.s1(str3).g(new m3(this)).c();
        }
    }

    public void A(String str, n8.b bVar) {
        this.f25756a.f28012c.y1().g(new j3(this, str, bVar)).c();
    }

    public void C(String str, n8.b bVar) {
        D(str, bVar, "KEY_WELCOME_DIALOG_ID", z3.b.READ);
    }

    public void D(String str, n8.b bVar, String str2, z3.b bVar2) {
        long j10;
        String str3;
        d4 c10;
        if (bVar2.equals(z3.b.OFFLINE)) {
            j10 = 9223372036854775805L;
        } else {
            j10 = System.currentTimeMillis();
        }
        z3 i10 = i(str, j10, bVar.d(), -4, z3.c.BRAND, str2, bVar2);
        List<n8.e> b10 = bVar.b();
        if (b10 == null || b10.isEmpty() || (c10 = d4.c(str, n7.e.a(m.VERSION_1, bVar.c(true)))) == null) {
            str3 = null;
        } else {
            str3 = c10.e();
        }
        if (i10 != null) {
            this.f25756a.f28012c.X2(i10, bVar, new b(i10, str3));
        }
    }

    public void F(String str) {
        d dVar = d.f17408a;
        if (dVar.o()) {
            n(str, dVar.j());
        } else if (m7.b.b(x7.a.show_outbound_in_app_message)) {
            n(str, dVar.k(str));
        } else {
            c.f17176a.a("ConversationUtils", "updateOutboundCampaignMessage: Removing existing outbound welcome message");
            this.f25756a.f28012c.M2().c();
        }
    }

    public void G(String str, String[] strArr, q.b bVar, String str2, boolean z10, boolean z11) {
        H(str, strArr, bVar, str2, z10, z11, (com.liveperson.infra.g<a4, Exception>) null);
    }

    public void H(String str, String[] strArr, q.b bVar, String str2, boolean z10, boolean z11, com.liveperson.infra.g<a4, Exception> gVar) {
        for (String str3 : strArr) {
            if (!TextUtils.isEmpty(str3)) {
                this.f25756a.f28015f.Y(str3).g(new k3(this, bVar, str3, str2, str, z10, gVar, z11)).c();
            }
        }
    }

    public void I(h hVar, long j10, String str) {
        c cVar = c.f17176a;
        cVar.a("ConversationUtils", "update TTR type to - " + hVar + ". EffectiveTTR = " + j10);
        this.f25756a.f28013d.U1(str, hVar, j10);
    }

    public void h(String str) {
        this.f25756a.f28012c.y1().g(new i3(this, str)).c();
    }

    public long j(String str, long j10, long j11, long j12) {
        long h10 = this.f25756a.f28010a.h(str);
        return this.f25756a.f28013d.l0(str, j10, j11, j12, h10);
    }

    public void k() {
        sb.c R = this.f25756a.R();
        if (R != null) {
            R.a();
        }
    }

    public void l() {
        x().g(new l3(this)).c();
    }

    public n8.b p(String str) {
        sb.c R = this.f25756a.R();
        if (R == null) {
            return null;
        }
        return R.d(str);
    }

    public void y(String str) {
        sb.c R = this.f25756a.R();
        if (R != null) {
            R.g(str);
        }
    }
}
