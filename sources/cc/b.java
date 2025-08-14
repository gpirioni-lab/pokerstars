package cc;

import android.content.Context;
import android.text.TextUtils;
import bc.c;
import com.liveperson.infra.g;
import com.liveperson.infra.i;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v8.e;

@Metadata(bv = {}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b&\u0018\u0000 \u00042\u00020\u0001:\u0001\u001eB3\u0012\u0006\u0010#\u001a\u00020\u001f\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b3\u00104J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H$J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H$J \u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eH$J\b\u0010\u0011\u001a\u00020\u0002H$J\b\u0010\u0012\u001a\u00020\tH\u0016J\u0012\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0004J \u0010\u0016\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e2\u0006\u0010\u0015\u001a\u00020\u0006H\u0014J\b\u0010\u0017\u001a\u00020\u0002H\u0014J\"\u0010\u001e\u001a\u00020\u001d2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014R\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010$R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%R\u0019\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u0014\u0010&R\u001c\u0010/\u001a\u0004\u0018\u00010+8\u0004X\u0004¢\u0006\f\n\u0004\b!\u0010,\u001a\u0004\b-\u0010.R\u0016\u00102\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u00101¨\u00065"}, d2 = {"Lcc/b;", "", "", "brandId", "h", "g", "Lv8/e;", "j", "response", "", "m", "Lfc/c;", "monitoringErrorType", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "c", "k", "d", "message", "e", "httpRequest", "l", "b", "", "Lbc/c;", "identities", "Ldc/b;", "monitoringParams", "Lorg/json/JSONObject;", "a", "Landroid/content/Context;", "Landroid/content/Context;", "f", "()Landroid/content/Context;", "context", "Ljava/util/List;", "Ldc/b;", "Ljava/lang/String;", "getAuthToken", "()Ljava/lang/String;", "authToken", "baseSessionVisitorString", "Lxb/a;", "Lxb/a;", "i", "()Lxb/a;", "paramsCache", "", "I", "retryCounter", "<init>", "(Landroid/content/Context;Ljava/util/List;Ldc/b;Ljava/lang/String;)V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public abstract class b {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f20697h = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f20698a;

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f20699b;

    /* renamed from: c  reason: collision with root package name */
    private final dc.b f20700c;

    /* renamed from: d  reason: collision with root package name */
    private final String f20701d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f20702e = "&vid=%s&sid=%s";

    /* renamed from: f  reason: collision with root package name */
    private final xb.a f20703f = wb.b.f28574a.b().c();

    /* renamed from: g  reason: collision with root package name */
    private int f20704g = 1;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\r\u001a\u00020\f8\u0004XT¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004¨\u0006\u0014"}, d2 = {"Lcc/b$a;", "", "", "ACR", "Ljava/lang/String;", "DEFAULT_AUTH_ACR", "DEFAULT_UNAUTH_ACR", "ISSUER", "KEY_CONSUMER_ID", "KEY_ENGAGEMENT_ATTRIBUTES", "KEY_ENTRY_POINTS", "KEY_IDENTITIES", "", "NUM_OF_RETRIES", "I", "SUB", "TAG", "TKN", "<init>", "()V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u000e\u0010\b\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¨\u0006\n"}, d2 = {"cc/b$b", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "value", "", "b", "exception", "a", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: cc.b$b  reason: collision with other inner class name */
    public static final class C0283b implements g<String, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f20705a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f20706b;

        C0283b(b bVar, e eVar) {
            this.f20705a = bVar;
            this.f20706b = eVar;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            String str;
            if (exc != null) {
                str = exc.getMessage();
            } else {
                str = null;
            }
            if (str != null && s.W(str, "internalCode\":20", false, 2, (Object) null)) {
                this.f20705a.e(str);
                this.f20706b.r(this.f20705a.b());
                u7.c.f17176a.a("BaseMonitoringRequest", "Account is not loaded yet. Retry...");
            } else if (exc != null) {
                u7.c.f17176a.q("BaseMonitoringRequest", "Request error.", exc);
            }
            this.f20705a.l(exc, this.f20706b);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            if (str != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    u7.c cVar = u7.c.f17176a;
                    cVar.a("BaseMonitoringRequest", "Response: " + cVar.m(jSONObject.toString(4)));
                } catch (JSONException e10) {
                    u7.c cVar2 = u7.c.f17176a;
                    cVar2.q("BaseMonitoringRequest", "Error parsing response: " + cVar2.m(str), e10);
                }
                this.f20705a.m(str);
                return;
            }
            u7.c.f17176a.p("BaseMonitoringRequest", "Error parsing response: value is null.");
        }
    }

    public b(@NotNull Context context, List<c> list, dc.b bVar, String str) {
        this.f20698a = context;
        this.f20699b = list;
        this.f20700c = bVar;
        this.f20701d = str;
    }

    private final String g() {
        String str;
        xb.a aVar = this.f20703f;
        if (aVar != null) {
            str = aVar.h();
        } else {
            str = null;
        }
        return "https://" + str;
    }

    private final String h(String str) {
        n8.a f10;
        i iVar = i.instance;
        if (!iVar.getConsumerManager().m() || (f10 = iVar.getConsumerManager().f()) == null) {
            return null;
        }
        return f10.e();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public JSONObject a(List<c> list, dc.b bVar) {
        JSONArray a10;
        JSONArray b10;
        String str;
        boolean z10;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            for (c cVar : list) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(cVar.a()) || !TextUtils.isEmpty(this.f20701d)) {
                    if (!TextUtils.isEmpty(cVar.b())) {
                        jSONObject2.put("iss", cVar.b());
                    }
                    jSONObject2.put("acr", "loa1");
                    String a11 = cVar.a();
                    if (a11 != null) {
                        jSONObject2.put("sub", a11);
                    }
                    String str2 = this.f20701d;
                    if (str2 != null) {
                        jSONObject2.put("tkn", str2);
                    }
                } else {
                    jSONObject2.put("acr", SessionDescription.SUPPORTED_SDP_VERSION);
                    xb.a aVar = this.f20703f;
                    if (aVar != null) {
                        str = aVar.e();
                    } else {
                        str = null;
                    }
                    jSONObject2.put("iss", g());
                    String h10 = h(str);
                    if (h10 == null || r.E(h10)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        jSONObject2.put("sub", h10);
                    }
                }
                jSONArray.put(jSONObject2);
            }
        }
        jSONObject.put("identities", jSONArray);
        if (!(bVar == null || (b10 = bVar.b()) == null)) {
            jSONObject.put("entryPoints", b10);
        }
        if (!(bVar == null || (a10 = bVar.a()) == null)) {
            jSONObject.put("engagementAttributes", a10);
        }
        return jSONObject;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String b() {
        String str;
        String str2;
        String str3;
        String str4;
        s0 s0Var = s0.f39155a;
        String k10 = k();
        Object[] objArr = new Object[3];
        xb.a aVar = this.f20703f;
        String str5 = null;
        if (aVar != null) {
            str = aVar.k();
        } else {
            str = null;
        }
        objArr[0] = str;
        xb.a aVar2 = this.f20703f;
        if (aVar2 != null) {
            str2 = aVar2.e();
        } else {
            str2 = null;
        }
        objArr[1] = str2;
        xb.a aVar3 = this.f20703f;
        if (aVar3 != null) {
            str3 = aVar3.d();
        } else {
            str3 = null;
        }
        objArr[2] = str3;
        String format = String.format(k10, Arrays.copyOf(objArr, 3));
        xb.a aVar4 = this.f20703f;
        if (aVar4 != null) {
            str4 = aVar4.j();
        } else {
            str4 = null;
        }
        if (str4 == null) {
            xb.a aVar5 = this.f20703f;
            if (aVar5 != null) {
                str5 = aVar5.l();
            }
            if (str5 == null) {
                return format;
            }
        }
        u7.c.f17176a.a("BaseMonitoringRequest", "SessionId and VisitorId exist. Add them as request params (SessionId=" + this.f20703f.j() + ", VisitorId=" + this.f20703f.l() + ')');
        return format + String.format(this.f20702e, Arrays.copyOf(new Object[]{this.f20703f.l(), this.f20703f.j()}, 2));
    }

    /* access modifiers changed from: protected */
    public abstract void c(@NotNull fc.c cVar, Exception exc);

    public void d() {
        e j10 = j();
        JSONObject a10 = a(this.f20699b, this.f20700c);
        j10.m(new t8.e(a10));
        u7.c cVar = u7.c.f17176a;
        cVar.a("BaseMonitoringRequest", "Sending body: " + cVar.m(a10.toString(4)));
        j10.n(new C0283b(this, j10));
        s8.c.d(j10);
    }

    /* access modifiers changed from: protected */
    public final void e(String str) {
        if (str != null) {
            String a12 = s.a1(new JSONObject(s.a1(str, "body:", (String) null, 2, (Object) null)).getString(WebComponentsConstants.StarsWebConstants.MESSAGE), "vid: ", (String) null, 2, (Object) null);
            xb.a aVar = this.f20703f;
            if (aVar != null) {
                aVar.s(a12);
            }
        }
    }

    @NotNull
    public final Context f() {
        return this.f20698a;
    }

    /* access modifiers changed from: protected */
    public final xb.a i() {
        return this.f20703f;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract e j();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String k();

    /* access modifiers changed from: protected */
    public void l(Exception exc, @NotNull e eVar) {
        if (this.f20704g > 4) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("BaseMonitoringRequest", "Done with retries (retry number " + this.f20704g + ").");
            if (exc != null) {
                cVar.e("BaseMonitoringRequest", r7.a.ERR_00000052, "Error: ", exc);
            }
            c(fc.c.REQUEST_ERROR, exc);
            return;
        }
        u7.c cVar2 = u7.c.f17176a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Retry No. ");
        int i10 = this.f20704g;
        this.f20704g = i10 + 1;
        sb2.append(i10);
        cVar2.a("BaseMonitoringRequest", sb2.toString());
        s8.c.e(eVar, (long) (this.f20704g * 1000));
    }

    /* access modifiers changed from: protected */
    public abstract void m(@NotNull String str);
}
