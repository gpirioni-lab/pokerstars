package h7;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.infra.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import s9.x0;
import v7.c;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0016\u0018\u0000 \u00102\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0001H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\u001e\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tJ\u0012\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u000e\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\u0015\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0004R\u0016\u0010\u001a\u001a\u00020\f8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000e\u001a\u00020\t8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u000f\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR2\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u001ej\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001`\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00110#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010,R\u0016\u0010/\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001c¨\u00062"}, d2 = {"Lh7/b;", "", "", "p", "", "shouldClearAllEvents", "k", "evenName", "q", "", "h", "i", "Landroid/content/Context;", "applicationContext", "brandId", "appId", "j", "Lh7/a;", "analyticsEvent", "l", "m", "n", "isEnabled", "o", "a", "Landroid/content/Context;", "appContext", "b", "Ljava/lang/String;", "c", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "d", "Ljava/util/HashMap;", "userProperties", "Ljava/util/concurrent/LinkedBlockingQueue;", "e", "Ljava/util/concurrent/LinkedBlockingQueue;", "userEvents", "", "f", "I", "retryCount", "g", "Z", "isAnalyticsEnabled", "isUploadingReport", "sessionId", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public class b {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f11600j = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Context f11601a;

    /* renamed from: b  reason: collision with root package name */
    private String f11602b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private String f11603c = "";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public HashMap<String, Object> f11604d = new HashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public LinkedBlockingQueue<a> f11605e = new LinkedBlockingQueue<>();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f11606f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f11607g = true;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f11608h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public String f11609i = "";

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00118\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004¨\u0006\u001a"}, d2 = {"Lh7/b$a;", "", "", "APP_ID", "Ljava/lang/String;", "APP_VERSION", "BRAND_ID", "CSDS_LOGGOS_DOMAIN_KEY", "DEVICE_API", "DEVICE_LANGUAGE", "DEVICE_MAKE", "DEVICE_MODEL", "DEVICE_OS", "DEVICE_OS_VERSION", "DEVICE_REGION", "DEVICE_SCRIPT", "DEVICE_TIME_ZONE", "", "EVENT_CACHE_SIZE", "I", "LOG_TIME", "SDK_VERSION", "SESSION_ID", "TAG", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\"\u0010\u000b\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\f"}, d2 = {"h7/b$b", "Lv7/c$a;", "", "logId", "", "onSuccess", "", "Lorg/json/JSONObject;", "messages", "", "exception", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: h7.b$b  reason: collision with other inner class name */
    public static final class C0149b implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f11610a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f11611b;

        C0149b(b bVar, boolean z10) {
            this.f11610a = bVar;
            this.f11611b = z10;
        }

        public void a(List<? extends JSONObject> list, Throwable th2) {
            String str;
            u7.c.f17176a.q("AnalyticsService", "sendAnalyticsDataToLoggos: onError: Failed to upload report", th2);
            this.f11610a.f11608h = false;
            if (th2 != null) {
                str = th2.getMessage();
            } else {
                str = null;
            }
            if (!r.C(str, "Loggos is not initialized.", false, 2, (Object) null) || this.f11610a.f11606f >= 4) {
                this.f11610a.f11606f = 0;
            } else {
                this.f11610a.k(this.f11611b);
            }
        }

        public void onSuccess(String str) {
            u7.c.f17176a.i("AnalyticsService", "sendAnalyticsDataToLoggos: onSuccess: Uploaded report to Loggos for session: " + this.f11610a.f11609i);
            this.f11610a.f11608h = false;
            this.f11610a.f11606f = 0;
            if (this.f11611b) {
                this.f11610a.f11604d.clear();
                this.f11610a.f11605e.clear();
                return;
            }
            int i10 = 10;
            while (this.f11610a.f11605e.size() > 0 && i10 > 0) {
                this.f11610a.f11605e.poll();
                i10--;
            }
        }
    }

    private final String h() {
        boolean z10;
        boolean z11 = true;
        if (this.f11603c.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            String str = this.f11602b;
            String str2 = null;
            if (str == null) {
                str = null;
            }
            if (str.length() <= 0) {
                z11 = false;
            }
            if (z11) {
                u7.c.f17176a.a("AnalyticsService", "getBrandAppId: Missing appId, trying to get it from shared preference.");
                w7.b e10 = w7.b.e();
                String str3 = this.f11602b;
                if (str3 != null) {
                    str2 = str3;
                }
                this.f11603c = e10.i("APP_ID_PREFERENCE_KEY", str2, "");
            }
        }
        return this.f11603c;
    }

    private final String i() {
        boolean z10;
        if (this.f11609i.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f11609i = UUID.randomUUID().toString();
        }
        return this.f11609i;
    }

    /* access modifiers changed from: private */
    public final void k(boolean z10) {
        w7.b e10 = w7.b.e();
        String str = this.f11602b;
        String str2 = null;
        if (str == null) {
            str = null;
        }
        String i10 = e10.i("loggos", str, (String) null);
        if (!TextUtils.isEmpty(i10)) {
            v7.a loggos = i.instance.getLoggos();
            String str3 = this.f11602b;
            if (str3 != null) {
                str2 = str3;
            }
            loggos.a(i10, str2, new ArrayList());
            this.f11606f++;
            m(z10);
            return;
        }
        u7.c.f17176a.a("AnalyticsService", "initLoggosAndRetry: Loggos domain not found. Cannot send analytics report.");
    }

    private final void p() {
        try {
            this.f11604d.put("hostAppName", h());
            HashMap<String, Object> hashMap = this.f11604d;
            Context context = this.f11601a;
            String str = null;
            if (context == null) {
                context = null;
            }
            hashMap.put("hostAppVersion", x0.a(context));
            this.f11604d.put(RemoteConfigConstants.RequestFieldKey.SDK_VERSION, "5.20.1");
            HashMap<String, Object> hashMap2 = this.f11604d;
            String str2 = this.f11602b;
            if (str2 != null) {
                str = str2;
            }
            hashMap2.put("accountID", str);
            this.f11604d.put("deviceApi", Integer.valueOf(Build.VERSION.SDK_INT));
            this.f11604d.put("language", Locale.getDefault().toString());
            this.f11604d.put("region", Locale.getDefault().getCountry());
            this.f11604d.put("geoip.timezone", TimeZone.getDefault().getID());
            this.f11604d.put("deviceFamily", Build.MANUFACTURER);
            this.f11604d.put("deviceModel", Build.MODEL);
            this.f11604d.put("deviceOS", s9.i.f27889a.a());
            this.f11604d.put("deviceOSVersion", Build.VERSION.RELEASE);
            this.f11604d.put("sessionId", i());
        } catch (Exception e10) {
            u7.c.f17176a.q("AnalyticsService", "setUserProperties: Exception while mapping user properties.", e10);
        }
    }

    private final boolean q(Object obj) {
        if (obj == d.LOGOUT || obj == d.HANDLE_PUSH) {
            return true;
        }
        return false;
    }

    public final void j(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        this.f11601a = context;
        this.f11602b = str;
        this.f11603c = str2;
        p();
    }

    public void l(a aVar) {
        try {
            if (this.f11607g) {
                if (aVar != null) {
                    if (this.f11602b == null) {
                        u7.c.f17176a.a("AnalyticsService", "logUserEvent: We don't have brandId yet. Use empty");
                        this.f11602b = "";
                    }
                    e[] eVarArr = new e[2];
                    eVarArr[0] = new e("event_time", Long.valueOf(s9.b.f27857a.b()));
                    String str = this.f11602b;
                    if (str == null) {
                        str = null;
                    }
                    eVarArr[1] = new e("accountID", str);
                    e[] eVarArr2 = (e[]) l.q(eVarArr, aVar.d());
                    u7.c cVar = u7.c.f17176a;
                    cVar.a("AnalyticsService", "logUserEvent: Adding user event " + aVar.b() + " into the list.");
                    this.f11605e.add(new a(aVar.b(), (e[]) Arrays.copyOf(eVarArr2, eVarArr2.length)));
                    cVar.a("AnalyticsService", "logUserEvent: Total events cached: " + this.f11605e.size());
                    if (this.f11605e.size() >= 10 || q(aVar.b())) {
                        m(false);
                        return;
                    }
                    return;
                }
            }
            u7.c.f17176a.a("AnalyticsService", "logUserEvent: Analytics is disabled. Do not log event.");
        } catch (Exception e10) {
            u7.c.f17176a.q("AnalyticsService", "logUserEvent: Failed to log user event: ", e10);
        }
    }

    public final void m(boolean z10) {
        if (this.f11604d.isEmpty()) {
            p();
        }
        if (this.f11607g && !this.f11608h) {
            if ((!this.f11604d.isEmpty()) || !this.f11605e.isEmpty()) {
                this.f11608h = true;
                i.instance.getLoggos().g(this.f11604d, this.f11605e, new C0149b(this, z10));
            }
        }
    }

    public final void n(String str) {
        boolean z10;
        if (str != null) {
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f11602b = str;
            }
        }
    }

    public final void o(boolean z10) {
        this.f11607g = z10;
    }
}
