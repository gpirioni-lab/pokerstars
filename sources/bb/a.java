package bb;

import com.liveperson.infra.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import sa.r0;
import sa.z;
import u7.c;
import w7.b;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b+\u0010,J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\n\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016R\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001f\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u0014\u0010!\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b \u0010\u0016R\u0014\u0010#\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b\"\u0010\u0016R$\u0010*\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lbb/a;", "Lbb/c;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "o", "Lorg/json/JSONArray;", "data", "l", "", "n", "", "m", "execute", "d", "Lcb/a;", "Lcb/a;", "getAccountsController", "()Lcb/a;", "accountsController", "e", "Ljava/lang/String;", "TAG", "f", "CONFIGURATION_KEY", "g", "ID_KEY", "h", "JS_METHOD_NAME_KEY", "i", "JS_METHOD_CONTEXT_KEY", "j", "AUTH_TYPE_KEY", "k", "ISSUER_DISPLAY_NAME_KEY", "", "Ljava/lang/Boolean;", "getPerformStepUp", "()Ljava/lang/Boolean;", "setPerformStepUp", "(Ljava/lang/Boolean;)V", "performStepUp", "<init>", "(Lcb/a;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class a extends c {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final cb.a f20423d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final String f20424e = "ACCDNConnectorsTask";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f20425f = "configuration";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final String f20426g = TtmlNode.ATTR_ID;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f20427h = "jsMethodName";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final String f20428i = "jsContext";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f20429j = SessionDescription.ATTR_TYPE;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final String f20430k = "issuerDisplayName";

    /* renamed from: l  reason: collision with root package name */
    private Boolean f20431l = Boolean.FALSE;

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u000e\u0010\b\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¨\u0006\n"}, d2 = {"bb/a$a", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "value", "", "b", "exception", "a", "messaging_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: bb.a$a  reason: collision with other inner class name */
    public static final class C0275a implements g<String, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f20432a;

        C0275a(a aVar) {
            this.f20432a = aVar;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            this.f20432a.o(exc);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            boolean z10;
            c cVar = c.f17176a;
            String j10 = this.f20432a.f20424e;
            cVar.i(j10, "Successfully got connector information: " + str);
            if (str == null || str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                try {
                    this.f20432a.l(new JSONArray(str));
                } catch (Exception e10) {
                    this.f20432a.o(e10);
                }
            }
            this.f20432a.f20439b.a();
        }
    }

    public a(@NotNull cb.a aVar) {
        this.f20423d = aVar;
    }

    /* access modifiers changed from: private */
    public final void l(JSONArray jSONArray) {
        String m10 = m();
        int i10 = 0;
        if (m10 != null && Intrinsics.a(this.f20431l, Boolean.TRUE)) {
            int length = jSONArray.length();
            while (i10 < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                if (jSONObject.has(this.f20426g) && jSONObject.has(this.f20425f)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(this.f20425f);
                    if (jSONObject2.has(this.f20430k) && r.B(m10, jSONObject2.getString(this.f20430k), true)) {
                        String obj = jSONObject.get(this.f20426g).toString();
                        c cVar = c.f17176a;
                        String str = this.f20424e;
                        cVar.i(str, "Found valid connector id of " + m10 + ": " + obj);
                        b.e().n("KEY_AUTH_CONNECTOR_ID", this.f20451a, obj);
                        return;
                    }
                }
                i10++;
            }
        } else if (m10 != null || Intrinsics.a(this.f20431l, Boolean.TRUE)) {
            int length2 = jSONArray.length();
            while (i10 < length2) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                int n10 = n();
                if (jSONObject3.has(this.f20426g) && jSONObject3.has(this.f20425f)) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(this.f20425f);
                    if (m10 != null && jSONObject4.has(this.f20430k) && r.B(m10, jSONObject4.getString(this.f20430k), true)) {
                        String obj2 = jSONObject3.get(this.f20426g).toString();
                        c cVar2 = c.f17176a;
                        String str2 = this.f20424e;
                        cVar2.i(str2, "Found valid connector id of " + m10 + ": " + obj2);
                        b.e().n("KEY_AUTH_CONNECTOR_ID", this.f20451a, obj2);
                        return;
                    } else if (Intrinsics.a(this.f20431l, Boolean.TRUE) && ((!jSONObject4.has(this.f20427h) || !jSONObject4.getString(this.f20427h).equals("lpTag.taglets.unAuthMessaging.lpUnauthFunction")) && ((!jSONObject4.has(this.f20428i) || !jSONObject4.getString(this.f20428i).equals("lpTag.taglets.unAuthMessaging")) && jSONObject3.getInt(this.f20429j) == n10))) {
                        String obj3 = jSONObject3.get(this.f20426g).toString();
                        c cVar3 = c.f17176a;
                        String str3 = this.f20424e;
                        cVar3.i(str3, "Found valid connector id: " + obj3);
                        b.e().n("KEY_AUTH_CONNECTOR_ID", this.f20451a, obj3);
                        return;
                    }
                }
                i10++;
            }
        }
        c.f17176a.p(this.f20424e, "Valid auth connector id not found.");
    }

    private final String m() {
        String h10;
        k7.a i10 = this.f20423d.i(this.f20451a);
        if (i10 == null || (h10 = i10.h()) == null) {
            return null;
        }
        if (!(!r.E(h10))) {
            h10 = null;
        }
        if (h10 != null) {
            return h10;
        }
        return null;
    }

    private final int n() {
        String str;
        boolean z10;
        k7.a i10 = this.f20423d.i(this.f20451a);
        String str2 = null;
        if (i10 != null) {
            str = i10.b();
        } else {
            str = null;
        }
        boolean z11 = false;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return 2;
        }
        if (i10 != null) {
            str2 = i10.f();
        }
        if (str2 == null || str2.length() == 0) {
            z11 = true;
        }
        if (!z11) {
            return 1;
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public final void o(Exception exc) {
        c cVar = c.f17176a;
        String str = this.f20424e;
        r7.a aVar = r7.a.ERR_00000164;
        cVar.d(str, aVar, "Failed to get connector information: " + exc);
        this.f20439b.b(r0.ACCDN_CONNECTORS, z.UNKNOWN, exc);
    }

    @NotNull
    public String d() {
        return this.f20424e;
    }

    public void execute() {
        Boolean bool;
        gb.c c10 = this.f20423d.c(this.f20451a);
        if (c10 != null) {
            bool = Boolean.valueOf(c10.m());
        } else {
            bool = null;
        }
        this.f20431l = bool;
        if (!Intrinsics.a(bool, Boolean.FALSE) || m() != null) {
            List<String> d10 = this.f20423d.d(this.f20451a);
            String j10 = this.f20423d.j(this.f20451a, "acCdnDomain");
            c.f17176a.i(this.f20424e, "Starting ACCDNConnectors Task....");
            new w8.a(j10, this.f20451a, d10, new C0275a(this)).execute();
            return;
        }
        this.f20439b.a();
    }
}
