package za;

import androidx.annotation.NonNull;
import lb.p;
import org.json.JSONObject;
import r7.a;
import s9.f0;
import sa.j0;
import u7.c;

public class t extends s {
    public t(j0 j0Var, String str, String str2, String str3, f0 f0Var) {
        super(j0Var, str, str2, str3, f0Var);
    }

    private String w(String str) {
        try {
            return new JSONObject(str).getJSONObject("message_with_url").getString("original_message");
        } catch (Exception e10) {
            c cVar = c.f17176a;
            a aVar = a.ERR_000000D5;
            cVar.e("ResendURLMessageCommand", aVar, " cannot parse json " + cVar.m(str), e10);
            return str;
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public p i(j0 j0Var, String str, String str2, String str3, String str4, String str5) {
        p pVar = new p(j0Var, str, str2, str3, str4, str5);
        pVar.u(w(this.f28984d.c()));
        return pVar;
    }
}
