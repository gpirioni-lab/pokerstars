package cb;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liveperson.infra.i;
import db.g;
import gb.c;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k7.b;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private Map<String, c> f20675a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private d f20676b;

    public a(d dVar) {
        this.f20676b = dVar;
    }

    private void m(String str) {
        String j10 = j(str, "loggos");
        List<String> d10 = d(str);
        i iVar = i.instance;
        iVar.getLoggos().a(str, j10, d10);
        iVar.getEventManagerService().l(j(str, "eventManager"));
    }

    private void q(@NonNull c cVar, @Nullable k7.a aVar) {
        k7.a e10 = cVar.e();
        if (aVar != null && e10 != null) {
            if (!TextUtils.isEmpty(aVar.b()) && !r.B(aVar.b(), e10.b(), true)) {
                u7.c.f17176a.a("AccountsController", "Resetting auth state for code flow.");
                cVar.n();
            } else if (!TextUtils.isEmpty(aVar.f()) && !r.B(aVar.f(), e10.f(), true)) {
                u7.c.f17176a.a("AccountsController", "Resetting auth state for implicit flow.");
                cVar.n();
            } else if (aVar.c() != b.AUTH && !aVar.equals(e10)) {
                u7.c cVar2 = u7.c.f17176a;
                cVar2.a("AccountsController", "Resetting auth state for " + aVar.c().name() + " flow.");
                cVar.n();
            }
        }
    }

    public void a(String str) {
        if (c(str) == null) {
            u7.c cVar = u7.c.f17176a;
            cVar.i("AccountsController", "Adding new account: " + str);
            this.f20675a.put(str, new c(str));
        }
    }

    public void b() {
        this.f20675a.clear();
    }

    public c c(String str) {
        return this.f20675a.get(str);
    }

    public List<String> d(String str) {
        c c10 = c(str);
        if (c10 != null) {
            return c10.b();
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000162;
        cVar.d("AccountsController", aVar, "getCertificatePinningKeys: getAccount returns null for brand with id: " + str);
        return Collections.emptyList();
    }

    public d e() {
        return this.f20676b;
    }

    public g f(String str) {
        c c10 = c(str);
        if (c10 != null) {
            return c10.c();
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000162;
        cVar.d("AccountsController", aVar, "getConnectionParamsCache: getAccount returns null for brand with id: " + str);
        return null;
    }

    public String g(String str) {
        c c10 = c(str);
        if (c10 == null) {
            u7.c cVar = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_00000162;
            cVar.d("AccountsController", aVar, "getConnectionUrl: getAccount returns null for brand with id: " + str);
            return null;
        }
        String f10 = c10.f("asyncMessagingEnt");
        String g10 = c10.g();
        if (TextUtils.isEmpty(f10) || TextUtils.isEmpty(g10)) {
            return null;
        }
        return Uri.parse(String.format("wss://%1$s/ws_api/account/%2$s/messaging/consumer", new Object[]{f10, str})).buildUpon().appendQueryParameter("v", String.valueOf(3)).build().toString();
    }

    public String h(String str) {
        c c10 = c(str);
        if (c10 == null) {
            u7.c cVar = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_00000162;
            cVar.d("AccountsController", aVar, "getConnectionUrlForLogs: getAccount returns null for brand with id: " + str);
            return null;
        }
        String f10 = c10.f("asyncMessagingEnt");
        String g10 = c10.g();
        if (TextUtils.isEmpty(f10) || TextUtils.isEmpty(g10)) {
            return null;
        }
        return String.format("wss://%1$s/ws_api/account/%2$s/messaging/consumer", new Object[]{f10, str});
    }

    public k7.a i(String str) {
        c c10 = c(str);
        if (c10 != null) {
            return c10.e();
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000162;
        cVar.d("AccountsController", aVar, "getLPAuthenticationParams: getAccount returns null for brand with id: " + str);
        return null;
    }

    public String j(String str, String str2) {
        c c10 = c(str);
        if (c10 != null) {
            return c10.f(str2);
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000162;
        cVar.d("AccountsController", aVar, "getServiceUrl: getAccount returns null for brand with id: " + str);
        return null;
    }

    public String k(String str) {
        c c10 = c(str);
        if (c10 != null) {
            return c10.g();
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000162;
        cVar.d("AccountsController", aVar, "getToken: getAccount returns null for brand with id: " + str);
        return null;
    }

    public String l(String str) {
        c c10 = c(str);
        if (c10 != null) {
            return c10.f("tokenizer");
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000162;
        cVar.d("AccountsController", aVar, "getTokenizerUrl: getAccount returns null for brand with id: " + str);
        return null;
    }

    public boolean n(String str) {
        c c10 = c(str);
        if (c10 != null) {
            return c10.j();
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000162;
        cVar.d("AccountsController", aVar, "isAutoMessagesEnabled: getAccount returns null for brand with id: " + str);
        return false;
    }

    public boolean o(String str) {
        c c10 = c(str);
        if (c10 != null) {
            return c10.k();
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000162;
        cVar.d("AccountsController", aVar, "isCsdsDataMissing: getAccount returns null for brand with id: " + str);
        return false;
    }

    public boolean p(String str) {
        c c10 = c(str);
        if (c10 != null) {
            return c10.l();
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000162;
        cVar.d("AccountsController", aVar, "isInUnAuthMode: getAccount returns null for brand with id: " + str);
        return false;
    }

    public boolean r(String str, HashMap<String, String> hashMap) {
        c c10 = c(str);
        if (c10 == null) {
            u7.c cVar = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_00000162;
            cVar.d("AccountsController", aVar, "setCSDSMap: getAccount returns null for brand with id: " + str);
            return false;
        }
        boolean p10 = c10.p(hashMap);
        m(str);
        return p10;
    }

    public void s(String str, k7.a aVar) {
        c c10 = c(str);
        if (c10 == null) {
            u7.c cVar = u7.c.f17176a;
            r7.a aVar2 = r7.a.ERR_00000162;
            cVar.d("AccountsController", aVar2, "setLPAuthenticationParams: getAccount returns null for brand with id: " + str);
            return;
        }
        q(c10, aVar);
        c10.r(aVar);
    }
}
