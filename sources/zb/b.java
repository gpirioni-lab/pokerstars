package zb;

import com.liveperson.infra.g;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import sk.y;
import u7.c;
import yb.a;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 (2\u00020\u0001:\u0001\u0010BA\u0012\u0006\u0010\u0014\u001a\u00020\t\u0012\u0006\u0010\u001a\u001a\u00020\u0015\u0012\u0006\u0010 \u001a\u00020\u001b\u0012\u0018\u0010&\u001a\u0014\u0012\u0006\b\u0001\u0012\u00020\"\u0012\b\u0012\u00060\u0002j\u0002`\u00030!\u0012\u0006\u0010*\u001a\u00020\u0001¢\u0006\u0004\b+\u0010,J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\n\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002J\u001e\u0010\u000f\u001a\u00020\u00052\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0016R\u0017\u0010\u0014\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR)\u0010&\u001a\u0014\u0012\u0006\b\u0001\u0012\u00020\"\u0012\b\u0012\u00060\u0002j\u0002`\u00030!8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010*\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lzb/b;", "Lyb/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "g", "Lorg/json/JSONArray;", "data", "", "d", "e", "", "", "args", "execute", "a", "Ljava/lang/String;", "getBrandId", "()Ljava/lang/String;", "brandId", "Lk7/a;", "b", "Lk7/a;", "getLpAuthenticationParams", "()Lk7/a;", "lpAuthenticationParams", "Lxb/a;", "c", "Lxb/a;", "getParamsCache", "()Lxb/a;", "paramsCache", "Lfc/b;", "Lgc/b;", "Lfc/b;", "getCallback", "()Lfc/b;", "callback", "Lyb/a;", "f", "()Lyb/a;", "nextTask", "<init>", "(Ljava/lang/String;Lk7/a;Lxb/a;Lfc/b;Lyb/a;)V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class b implements yb.a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f29025f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f29026a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final k7.a f29027b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final xb.a f29028c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final fc.b<? extends gc.b, Exception> f29029d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final yb.a f29030e;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lzb/b$a;", "", "", "CONFIGURATION_KEY", "Ljava/lang/String;", "ID_KEY", "ISSUER_DISPLAY_NAME_KEY", "TAG", "<init>", "()V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u000e\u0010\b\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¨\u0006\n"}, d2 = {"zb/b$b", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "value", "", "b", "exception", "a", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: zb.b$b  reason: collision with other inner class name */
    public static final class C0454b implements g<String, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f29031a;

        C0454b(b bVar) {
            this.f29031a = bVar;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            this.f29031a.g(exc);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            boolean z10;
            c cVar = c.f17176a;
            cVar.i("ACCDNConnectorsTask", "Successfully got connector information: " + str);
            if (str == null || str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                try {
                    this.f29031a.f().execute(m0.f(y.a("connectorId", this.f29031a.d(new JSONArray(str)))));
                } catch (Exception e10) {
                    this.f29031a.g(e10);
                }
            } else {
                a.C0449a.a(this.f29031a.f(), (Map) null, 1, (Object) null);
            }
        }
    }

    public b(@NotNull String str, @NotNull k7.a aVar, @NotNull xb.a aVar2, @NotNull fc.b<? extends gc.b, Exception> bVar, @NotNull yb.a aVar3) {
        this.f29026a = str;
        this.f29027b = aVar;
        this.f29028c = aVar2;
        this.f29029d = bVar;
        this.f29030e = aVar3;
    }

    /* access modifiers changed from: private */
    public final String d(JSONArray jSONArray) {
        String e10 = e();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            if (jSONObject.has(TtmlNode.ATTR_ID) && jSONObject.has("configuration")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("configuration");
                if (e10 != null && jSONObject2.has("issuerDisplayName") && r.B(e10, jSONObject2.getString("issuerDisplayName"), true)) {
                    String obj = jSONObject.get(TtmlNode.ATTR_ID).toString();
                    c cVar = c.f17176a;
                    cVar.i("ACCDNConnectorsTask", "Found valid connector id of " + e10 + ": " + obj);
                    return obj;
                }
            }
        }
        return null;
    }

    private final String e() {
        String h10 = this.f29027b.h();
        if (h10 == null || !(!r.E(h10))) {
            return null;
        }
        return h10;
    }

    /* access modifiers changed from: private */
    public final void g(Exception exc) {
        c cVar = c.f17176a;
        r7.a aVar = r7.a.ERR_00000163;
        cVar.d("ACCDNConnectorsTask", aVar, "Failed to get connector information: " + exc);
        wb.b.f28574a.b().g(new a(this, exc));
    }

    /* access modifiers changed from: private */
    public static final void h(b bVar, Exception exc) {
        bVar.f29029d.a(fc.c.ACCDN_ERROR, exc);
    }

    public void execute(@NotNull Map<String, ? extends Object> map) {
        boolean z10;
        String str = null;
        if (e() == null) {
            a.C0449a.a(this.f29030e, (Map) null, 1, (Object) null);
            return;
        }
        c.f17176a.i("ACCDNConnectorsTask", "executeNextTask: Starting ACCDNConnectorsTask");
        List<String> d10 = this.f29027b.d();
        String c10 = this.f29028c.c();
        if (c10 == null || c10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (true ^ z10) {
            str = c10;
        }
        if (str == null) {
            g(new Exception("Domain not found"));
        } else {
            new w8.a(str, this.f29026a, d10, new C0454b(this)).execute();
        }
    }

    @NotNull
    public final yb.a f() {
        return this.f29030e;
    }
}
