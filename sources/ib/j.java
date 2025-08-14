package ib;

import android.net.Uri;
import android.text.TextUtils;
import b7.m;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.liveperson.infra.g;
import gb.o3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import s9.n0;
import sa.j0;
import sa.p0;
import u7.c;
import z8.f;

public class j extends za.a {

    class a implements g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            c.f17176a.e("QueryMessagesINCACommand", r7.a.ERR_000000CC, "Exception", exc);
            j.this.j(exc);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            c cVar = c.f17176a;
            cVar.a("QueryMessagesINCACommand", "onSuccess with INCA history response details " + str);
            if (!TextUtils.isEmpty(str)) {
                try {
                    j.this.n(new m(new JSONObject(str).optJSONArray("messageEventRecords")).a());
                } catch (JSONException e10) {
                    c cVar2 = c.f17176a;
                    r7.a aVar = r7.a.ERR_000000CB;
                    cVar2.e("QueryMessagesINCACommand", aVar, "JSONException while parsing " + str, e10);
                }
            }
        }
    }

    class b implements g<o3, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n0.b f26148a;

        b(n0.b bVar) {
            this.f26148a = bVar;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            this.f26148a.c(Boolean.FALSE);
        }

        /* renamed from: b */
        public void onSuccess(o3 o3Var) {
            this.f26148a.c(Boolean.TRUE);
        }
    }

    public j(j0 j0Var, String str, String str2, String str3, boolean z10) {
        super(j0Var, str, str2, str3, z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(Exception exc) {
        this.f28919f.b(p0.QUERY_MESSAGES, exc);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() {
        this.f28919f.a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            Boolean bool = (Boolean) it.next();
            if (bool != null) {
                z10 &= bool.booleanValue();
            }
        }
        if (z10) {
            k();
        } else {
            j((Exception) null);
        }
    }

    /* access modifiers changed from: private */
    public void j(Exception exc) {
        l();
        if (this.f28919f != null) {
            if (exc == null) {
                exc = new Exception("unexpected QueryMessages");
            }
            o7.g.b(new g(this, exc));
        }
    }

    private void k() {
        l();
        if (this.f28919f != null) {
            o7.g.b(new i(this));
        }
    }

    private void l() {
        if (!TextUtils.isEmpty(this.f28915b)) {
            this.f28917d.f28013d.y1(this.f28915b);
        }
    }

    private void m() {
        if (!TextUtils.isEmpty(this.f28915b)) {
            this.f28917d.f28013d.k0(this.f28915b);
        }
    }

    /* access modifiers changed from: private */
    public void n(ArrayList<e7.a> arrayList) {
        HashMap hashMap = new HashMap();
        hashMap.put(this.f28916c, new ArrayList());
        Iterator<e7.a> it = arrayList.iterator();
        while (it.hasNext()) {
            e7.a next = it.next();
            if (TextUtils.isEmpty(next.f18396e)) {
                c.f17176a.f("QueryMessagesINCACommand", u7.b.DIALOGS, r7.a.ERR_000000CD, "Dialog ID of message is empty after fetching from INCA");
                next.f18396e = this.f28915b;
            }
            if (!hashMap.containsKey(next.f18396e)) {
                hashMap.put(next.f18396e, new ArrayList());
            }
            ((ArrayList) hashMap.get(next.f18396e)).add(next);
        }
        n0 n0Var = new n0(new h(this));
        for (Map.Entry entry : hashMap.entrySet()) {
            n0<T>.b f10 = n0Var.f();
            if (((ArrayList) entry.getValue()).isEmpty()) {
                c.f17176a.f("QueryMessagesINCACommand", u7.b.DIALOGS, r7.a.ERR_000000CE, "Received empty messages list.");
            }
            this.f28917d.f28014e.y1((String) entry.getKey(), (ArrayList) entry.getValue(), true, this.f28918e, new b(f10));
        }
    }

    public void execute() {
        String str;
        String j10 = this.f28917d.f28011b.j(this.f28914a, "msgHist");
        if (!TextUtils.isEmpty(j10)) {
            Uri build = Uri.parse(String.format("https://%s/messaging_history/api/account/%s/conversations/conversation/content/%s", new Object[]{j10, this.f28914a, FirebaseAnalytics.Event.SEARCH})).buildUpon().appendQueryParameter("conversationId", this.f28915b).appendQueryParameter("source", "SDK_Android_History").build();
            c cVar = c.f17176a;
            cVar.a("QueryMessagesINCACommand", "Getting inca messages url " + build.toString());
            v8.a aVar = new v8.a(build.toString(), f.INCA_GET_CONV_MESSAGES_REQ);
            gb.c c10 = this.f28917d.f28011b.c(this.f28914a);
            if (c10 == null) {
                str = "";
            } else {
                str = c10.g();
            }
            aVar.a("Authorization", "Bearer " + str);
            aVar.o(this.f28917d.f28011b.d(this.f28914a));
            aVar.p(30000);
            aVar.n(new a());
            s8.c.d(aVar);
            m();
        }
    }
}
