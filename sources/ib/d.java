package ib;

import android.net.Uri;
import android.text.TextUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.api.response.model.e;
import com.liveperson.infra.g;
import gb.y3;
import java.util.ArrayList;
import sa.j0;
import z8.f;

public class d implements com.liveperson.infra.c {

    /* renamed from: a  reason: collision with root package name */
    protected final j0 f26127a;

    /* renamed from: b  reason: collision with root package name */
    private final long f26128b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f26129c;

    /* renamed from: d  reason: collision with root package name */
    private long f26130d;

    /* renamed from: e  reason: collision with root package name */
    private String f26131e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public g<ArrayList<e>, Exception> f26132f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public ArrayList<e> f26133g = new ArrayList<>();

    class a extends ArrayList<e> {
        a() {
        }
    }

    class b extends ArrayList<e> {
        b() {
        }
    }

    class c implements g<String, Exception> {
        c() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c.f17176a.e("IncaGetConversationsListRequest", r7.a.ERR_000000C5, "Exception running inca conversation list.", exc);
            d.this.f26127a.V0(false);
            if (d.this.f26133g.isEmpty()) {
                d.this.f26132f.onError(exc);
            } else {
                d.this.f26132f.onSuccess(d.this.f26133g);
            }
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            try {
                u7.c cVar = u7.c.f17176a;
                cVar.a("IncaGetConversationsListRequest", "onSuccess with INCA history response details " + str);
                if (TextUtils.isEmpty(str)) {
                    d.this.f26127a.V0(false);
                    d.this.f26132f.onError(new Exception("Empty response"));
                    return;
                }
                y3 y3Var = new y3(str);
                if (y3Var.a() == null) {
                    d.this.f26127a.V0(false);
                    d.this.f26132f.onError(new Exception("Empty conversation list from INCA"));
                    return;
                }
                cVar.a("IncaGetConversationsListRequest", "onSuccess with INCA history: got " + y3Var.a().size() + " num of total conversations: " + y3Var.b());
                d.this.f26133g.addAll(y3Var.a());
                if (!TextUtils.isEmpty(y3Var.f25977a)) {
                    String unused = d.this.f26129c = y3Var.f25977a;
                    cVar.a("IncaGetConversationsListRequest", "More results available, sending next request...");
                    d.this.execute();
                    return;
                }
                d.this.f26127a.V0(false);
                d.this.f26132f.onSuccess(d.this.f26133g);
            } catch (Exception e10) {
                d.this.f26127a.V0(false);
                u7.c.f17176a.e("IncaGetConversationsListRequest", r7.a.ERR_000000C4, "Error parsing inca conversation list.", e10);
                d.this.f26132f.onError(e10);
            }
        }
    }

    public d(j0 j0Var, String str, long j10, long j11, long j12, g<ArrayList<e>, Exception> gVar) {
        this.f26131e = str;
        this.f26127a = j0Var;
        this.f26132f = gVar;
        long currentTimeMillis = System.currentTimeMillis() - 34070400000L;
        j10 = j10 < currentTimeMillis ? currentTimeMillis : j10;
        this.f26128b = j10;
        this.f26130d = j11;
        if (j11 < currentTimeMillis) {
            this.f26130d = currentTimeMillis;
            u7.c.f17176a.p("IncaGetConversationsListRequest", "Got startTo that is older than 13 months ago. aborting...");
            gVar.onSuccess(new a());
        } else if (j11 == j10) {
            u7.c.f17176a.p("IncaGetConversationsListRequest", "start to == start from , no need to bring data");
            gVar.onSuccess(new b());
        } else {
            String j13 = j0Var.f28011b.j(this.f26131e, "msgHist");
            if (!TextUtils.isEmpty(j13)) {
                this.f26129c = Uri.parse(String.format("https://%s/messaging_history/api/account/%s/conversations/consumer/metadata/%s", new Object[]{j13, this.f26131e, FirebaseAnalytics.Event.SEARCH})).buildUpon().appendQueryParameter(RemoteConfigConstants.ResponseFieldKey.STATE, "close").appendQueryParameter("startFrom", String.valueOf(j10)).appendQueryParameter("startTo", String.valueOf(this.f26130d)).appendQueryParameter("offset", String.valueOf(j12)).appendQueryParameter("limit", String.valueOf(100)).appendQueryParameter("sort", "start:desc").appendQueryParameter("source", "SDK_Android_History").build().toString();
            }
        }
    }

    public void execute() {
        if (TextUtils.isEmpty(this.f26129c)) {
            u7.c.f17176a.a("IncaGetConversationsListRequest", "mRequestUrl is empty");
            return;
        }
        gb.c c10 = this.f26127a.f28011b.c(this.f26131e);
        if (c10 == null) {
            u7.c.f17176a.a("IncaGetConversationsListRequest", "mAccountsController is empty");
            return;
        }
        this.f26127a.V0(true);
        u7.c cVar = u7.c.f17176a;
        cVar.a("IncaGetConversationsListRequest", "Getting inca conversation list url " + this.f26129c);
        v8.a aVar = new v8.a(this.f26129c, f.INCA_CONV_LIST_REQ);
        aVar.a("Authorization", "Bearer " + c10.g());
        aVar.o(this.f26127a.f28011b.d(this.f26131e));
        aVar.p(30000);
        aVar.n(new c());
        s8.c.d(aVar);
    }
}
