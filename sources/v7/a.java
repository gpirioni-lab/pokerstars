package v7;

import com.liveperson.infra.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import s9.a0;
import u7.e;
import v7.c;

@Metadata(bv = {}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00072\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J&\u0010\u0010\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eJ\u0006\u0010\u0011\u001a\u00020\u0002JB\u0010\u001a\u001a\u00020\u00022\"\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u0012j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001`\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0006\u0010\u001b\u001a\u00020\u0002R\u0016\u0010\u001d\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0016\u0010#\u001a\u00020!8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\n\u0010\"R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0$8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010'R\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010'R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010(R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010*¨\u0006."}, d2 = {"Lv7/a;", "", "", "b", "Lv7/b;", "factory", "h", "i", "", "f", "c", "", "brandId", "domain", "", "certificates", "a", "e", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "userProperties", "Ljava/util/concurrent/LinkedBlockingQueue;", "Lh7/a;", "analyticsEvents", "Lv7/c$a;", "callback", "g", "d", "Z", "enabled", "Lv7/c;", "Lv7/c;", "logSender", "Lw7/b;", "Lw7/b;", "prefsMgr", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "internetCheck", "Ljava/lang/String;", "Ljava/util/List;", "", "J", "mLastTimeErrorSent", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public class a {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final C0241a f17188i = new C0241a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private boolean f17189a;

    /* renamed from: b  reason: collision with root package name */
    private c f17190b;

    /* renamed from: c  reason: collision with root package name */
    private w7.b f17191c;

    /* renamed from: d  reason: collision with root package name */
    private Function0<Boolean> f17192d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private String f17193e = "";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private String f17194f = "";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private List<String> f17195g = Collections.emptyList();

    /* renamed from: h  reason: collision with root package name */
    private long f17196h;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004¨\u0006\u000e"}, d2 = {"Lv7/a$a;", "", "", "CERTIFICATE_ERROR_ACTION", "Ljava/lang/String;", "DEFAULT_BRAND_ID_FOR_PREFS", "", "NUM_OF_MILLISECONDS_BETWEEN_ERRORS", "J", "PREFS_KEY_LOGGOS_BRAND_ID", "PREFS_KEY_LOGGOS_DOMAIN", "TAG", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: v7.a$a  reason: collision with other inner class name */
    public static final class C0241a {
        private C0241a() {
        }

        public /* synthetic */ C0241a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class b extends t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f17197l = new b();

        b() {
            super(0);
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(l.a());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\"\u0010\u000b\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\f"}, d2 = {"v7/a$c", "Lv7/c$a;", "", "logId", "", "onSuccess", "", "Lorg/json/JSONObject;", "messages", "", "exception", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f17198a;

        c(c.a aVar) {
            this.f17198a = aVar;
        }

        public void a(List<? extends JSONObject> list, Throwable th2) {
            if (th2 instanceof SSLPeerUnverifiedException) {
                a0.a("certificate_error_action");
            }
            this.f17198a.a(list, th2);
        }

        public void onSuccess(String str) {
            this.f17198a.onSuccess(str);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\"\u0010\u000b\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\f"}, d2 = {"v7/a$d", "Lv7/c$a;", "", "logId", "", "onSuccess", "", "Lorg/json/JSONObject;", "messages", "", "exception", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class d implements c.a {
        d() {
        }

        public void a(List<? extends JSONObject> list, Throwable th2) {
            if (th2 instanceof SSLPeerUnverifiedException) {
                a0.a("certificate_error_action");
            }
            u7.c cVar = u7.c.f17176a;
            cVar.p("Loggos", "uploadNow: Failed to upload error report to loggos: " + th2);
        }

        public void onSuccess(String str) {
        }
    }

    private final void b() {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (this.f17190b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.f17190b = new c();
        }
        if (this.f17191c != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            this.f17191c = w7.b.e();
        }
        if (this.f17192d == null) {
            z12 = false;
        }
        if (!z12) {
            this.f17192d = b.f17197l;
        }
    }

    private final boolean c() {
        if (this.f17189a) {
            w7.b bVar = this.f17191c;
            if (bVar == null) {
                bVar = null;
            }
            if (bVar.d("site_settings_sdk_analytics_enabled_preference_key", "appLevelPreferences", true)) {
                return true;
            }
        }
        return false;
    }

    private final boolean f() {
        boolean z10;
        if (System.currentTimeMillis() - this.f17196h > 100) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            u7.c.f17176a.a("Loggos", "Time since last error is less than 100 millis; no need to send to loggos");
        }
        return z10;
    }

    private final void h(b bVar) {
        boolean z10;
        boolean z11 = true;
        if (this.f17194f.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (this.f17193e.length() != 0) {
                z11 = false;
            }
            if (!z11) {
                Function0<Boolean> function0 = this.f17192d;
                c cVar = null;
                if (function0 == null) {
                    function0 = null;
                }
                if (!function0.invoke().booleanValue()) {
                    u7.c.f17176a.p("Loggos", "Cannot upload; no internet.");
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (e a10 : u7.c.f17176a.h(u7.d.VERBOSE)) {
                    arrayList.add(bVar.a(a10));
                }
                c cVar2 = this.f17190b;
                if (cVar2 != null) {
                    cVar = cVar2;
                }
                cVar.a(this.f17194f, arrayList, this.f17195g, new d());
                return;
            }
        }
        u7.c.f17176a.p("Loggos", "Cannot upload; Loggos is not initialized.");
    }

    private final void i() {
        boolean z10;
        boolean z11 = true;
        if (this.f17194f.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        w7.b bVar = null;
        if (z10) {
            w7.b bVar2 = this.f17191c;
            if (bVar2 == null) {
                bVar2 = null;
            }
            this.f17194f = bVar2.i("prefs_key_loggos_domain", "default_brand", "");
            u7.c.f17176a.n("Loggos", "validateDomainAndBrand: Got domain from preferences: " + this.f17194f);
        }
        if (this.f17193e.length() != 0) {
            z11 = false;
        }
        if (z11) {
            w7.b bVar3 = this.f17191c;
            if (bVar3 != null) {
                bVar = bVar3;
            }
            this.f17193e = bVar.i("prefs_key_loggos_targetid", "default_brand", "");
            u7.c.f17176a.n("Loggos", "validateDomainAndBrand: Got targetId from preferences: " + this.f17193e);
        }
    }

    public final void a(@NotNull String str, @NotNull String str2, @NotNull List<String> list) {
        this.f17193e = str;
        this.f17194f = str2;
        this.f17195g = list;
        b();
        i();
        u7.c cVar = u7.c.f17176a;
        cVar.a("Loggos", "Saving Loggos domain (" + this.f17194f + ") and brandId (" + this.f17193e + ") to Prefs.");
        w7.b bVar = this.f17191c;
        w7.b bVar2 = null;
        if (bVar == null) {
            bVar = null;
        }
        bVar.n("prefs_key_loggos_domain", "default_brand", this.f17194f);
        w7.b bVar3 = this.f17191c;
        if (bVar3 != null) {
            bVar2 = bVar3;
        }
        bVar2.n("prefs_key_loggos_targetid", "default_brand", this.f17193e);
        cVar.i("Loggos", "Loggos initialized successfully.");
    }

    public final void d() {
        if (this.f17189a && f()) {
            b bVar = new b(this.f17193e);
            u7.c.f17176a.i("Loggos", "Uploading error report to Loggos...");
            h(bVar);
            this.f17196h = System.currentTimeMillis();
        }
    }

    public final void e() {
        if (this.f17189a) {
            b bVar = new b(this.f17193e);
            u7.c.f17176a.i("Loggos", "Uploading feature use report to Loggos...");
            h(bVar);
        }
    }

    public void g(@NotNull HashMap<String, Object> hashMap, @NotNull LinkedBlockingQueue<h7.a> linkedBlockingQueue, @NotNull c.a aVar) {
        boolean z10;
        b();
        if (c()) {
            i();
            boolean z11 = true;
            if (this.f17194f.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            c cVar = null;
            if (!z10) {
                if (this.f17193e.length() != 0) {
                    z11 = false;
                }
                if (!z11) {
                    b bVar = new b(this.f17193e);
                    ArrayList arrayList = new ArrayList();
                    for (h7.a b10 : linkedBlockingQueue) {
                        arrayList.add(bVar.b(hashMap, b10));
                    }
                    u7.c cVar2 = u7.c.f17176a;
                    cVar2.i("Loggos", "uploadAnalyticsReport: Uploading analytics report to Loggos. Total event: " + arrayList.size());
                    c cVar3 = this.f17190b;
                    if (cVar3 != null) {
                        cVar = cVar3;
                    }
                    cVar.a(this.f17194f, arrayList, this.f17195g, new c(aVar));
                    return;
                }
            }
            u7.c.f17176a.p("Loggos", "uploadAnalyticsReport: Cannot upload; Loggos is not initialized.");
            aVar.a((List<? extends JSONObject>) null, new Throwable("Loggos is not initialized."));
            return;
        }
        u7.c.f17176a.i("Loggos", "Analytics is disabled. Do not send data to loggos");
    }
}
