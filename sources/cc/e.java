package cc;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import bc.c;
import bc.d;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.sumsub.sentry.q;
import dc.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import z8.f;

@Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u0018B;\u0012\u0006\u0010!\u001a\u00020 \u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b#\u0010$J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\u0004H\u0014J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0014J \u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010H\u0014J\"\u0010\u0018\u001a\u00020\u00022\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014R\u001c\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006%"}, d2 = {"Lcc/e;", "Lcc/b;", "Lorg/json/JSONObject;", "p", "", "engagementResponse", "", "r", "Lv8/e;", "j", "k", "response", "m", "Lfc/c;", "monitoringErrorType", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "c", "", "Lbc/c;", "identities", "Ldc/b;", "monitoringParams", "a", "i", "Ljava/util/List;", "Lfc/a;", "Lfc/a;", "getCallback", "()Lfc/a;", "callback", "Landroid/content/Context;", "context", "authToken", "<init>", "(Landroid/content/Context;Ljava/util/List;Ldc/b;Ljava/lang/String;Lfc/a;)V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class e extends b {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f20712k = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    private final List<c> f20713i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final fc.a f20714j;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcc/e$a;", "", "", "DEVICE_FAMILY_MOBILE", "Ljava/lang/String;", "KEY_APP_VERSION", "KEY_CLIENT_PROPERTIES", "KEY_DEVICE_FAMILY", "KEY_OS", "KEY_OS_VERSION", "OS_ANDROID", "TAG", "<init>", "()V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public e(@NotNull Context context, List<c> list, b bVar, String str, @NotNull fc.a aVar) {
        super(context, list, bVar, str);
        this.f20713i = list;
        this.f20714j = aVar;
    }

    private final JSONObject p() {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(q.f32953g, "ANDROID");
        jSONObject.put("osVersion", Build.VERSION.RELEASE);
        try {
            str = f().getPackageManager().getPackageInfo(f().getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "Unavailable";
        }
        jSONObject.put(RemoteConfigConstants.RequestFieldKey.APP_VERSION, str);
        jSONObject.put("deviceFamily", "MOBILE");
        return jSONObject;
    }

    /* access modifiers changed from: private */
    public static final void q(e eVar, fc.c cVar, Exception exc) {
        eVar.f20714j.c(cVar, exc);
    }

    private final void r(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(str).getJSONArray(d.f20602d).get(0).toString());
            new a(jSONObject.getString(d.f20603e), jSONObject.getString(d.f20604f), jSONObject.getString(d.f20605g)).a();
        } catch (Exception e10) {
            u7.c.f17176a.e("GetEngagementRequest", r7.a.ERR_00000053, "Failed to parse engagement details.", e10);
        }
    }

    /* access modifiers changed from: private */
    public static final void s(e eVar, bc.b bVar) {
        eVar.f20714j.b(new gc.a(bVar));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public JSONObject a(List<c> list, b bVar) {
        JSONObject a10 = super.a(list, bVar);
        a10.put("clientProperties", p());
        return a10;
    }

    /* access modifiers changed from: protected */
    public void c(@NotNull fc.c cVar, Exception exc) {
        wb.b.f28574a.b().g(new c(this, cVar, exc));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public v8.e j() {
        return new v8.c(b(), f.SHARK_GET_ENGAGEMENT_REQ);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String k() {
        return f().getResources().getString(q8.a.get_engagement_url);
    }

    /* access modifiers changed from: protected */
    public void m(@NotNull String str) {
        xb.a i10;
        bc.b a10 = bc.b.f20592e.a(str);
        xb.a i11 = i();
        if (i11 != null) {
            i11.r(a10.c());
        }
        xb.a i12 = i();
        if (i12 != null) {
            i12.s(a10.d());
        }
        try {
            boolean z10 = false;
            bc.a aVar = a10.a().get(0);
            xb.a i13 = i();
            if (i13 != null) {
                i13.n(aVar.b());
            }
            List<c> list = this.f20713i;
            if (list == null || list.isEmpty()) {
                z10 = true;
            }
            if (!z10 && (i10 = i()) != null) {
                i10.p(new ArrayList(this.f20713i));
            }
            wb.b.f28574a.b().g(new d(this, a10));
            r(str);
        } catch (NullPointerException unused) {
            c(fc.c.PARAMETER_MISSING, new IllegalArgumentException("No connectorId because EngagementDetails is null"));
        }
    }
}
