package wb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import yb.c;

@Metadata(bv = {}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 =2\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b;\u0010<J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J<\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\"\u0010%\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010+\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010'\u001a\u0004\b\u001f\u0010(\"\u0004\b)\u0010*R$\u00102\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00107\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u00103\u001a\u0004\b\u0019\u00104\"\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u00109¨\u0006>"}, d2 = {"Lwb/a;", "", "Ldc/a;", "monitoringInternalInitParams", "", "d", "f", "e", "Landroid/content/Context;", "context", "", "Lbc/c;", "identities", "Ldc/b;", "monitoringParams", "Lk7/a;", "lpAuthenticationParams", "Lfc/a;", "callback", "", "b", "Ljava/lang/Runnable;", "runnable", "g", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "appHandler", "Lac/a;", "Lac/a;", "requestManager", "c", "Z", "getInitialized", "()Z", "setInitialized", "(Z)V", "initialized", "Lxb/a;", "Lxb/a;", "()Lxb/a;", "setParamsCache", "(Lxb/a;)V", "paramsCache", "", "Ljava/lang/String;", "getBrandId", "()Ljava/lang/String;", "setBrandId", "(Ljava/lang/String;)V", "brandId", "Landroid/content/Context;", "()Landroid/content/Context;", "setApplicationContext", "(Landroid/content/Context;)V", "applicationContext", "Lyb/c;", "Lyb/c;", "monitoringTasksExecutor", "<init>", "()V", "h", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public class a {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final C0434a f28566h = new C0434a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Handler f28567a;

    /* renamed from: b  reason: collision with root package name */
    private ac.a f28568b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f28569c;

    /* renamed from: d  reason: collision with root package name */
    private xb.a f28570d;

    /* renamed from: e  reason: collision with root package name */
    private String f28571e;

    /* renamed from: f  reason: collision with root package name */
    private Context f28572f;

    /* renamed from: g  reason: collision with root package name */
    private c f28573g;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lwb/a$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: wb.a$a  reason: collision with other inner class name */
    public static final class C0434a {
        private C0434a() {
        }

        public /* synthetic */ C0434a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final Context a() {
        return this.f28572f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0050  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(@org.jetbrains.annotations.NotNull android.content.Context r5, java.util.List<bc.c> r6, dc.b r7, k7.a r8, @org.jetbrains.annotations.NotNull fc.a r9) {
        /*
            r4 = this;
            u7.c r5 = u7.c.f17176a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "GetEngagement. LPMonitoringIdentity: "
            r0.append(r1)
            r1 = 0
            if (r6 == 0) goto L_0x0024
            boolean r2 = r6.isEmpty()
            r2 = r2 ^ 1
            if (r2 == 0) goto L_0x0019
            r2 = r6
            goto L_0x001a
        L_0x0019:
            r2 = r1
        L_0x001a:
            if (r2 == 0) goto L_0x0024
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            bc.c r2 = (bc.c) r2
            goto L_0x0025
        L_0x0024:
            r2 = r1
        L_0x0025:
            java.lang.String r2 = r5.m(r2)
            r0.append(r2)
            java.lang.String r2 = ", SDE: "
            r0.append(r2)
            java.lang.String r2 = r5.m(r7)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "Monitoring"
            r5.a(r2, r0)
            boolean r0 = r4.f28569c
            if (r0 != 0) goto L_0x0050
            java.lang.String r6 = "Not initialized"
            r5.p(r2, r6)
            fc.c r5 = fc.c.NOT_INITIALIZED
            r9.c(r5, r1)
            return
        L_0x0050:
            boolean r0 = com.liveperson.infra.l.a()
            if (r0 != 0) goto L_0x0061
            java.lang.String r6 = "No network. calling callback.onError"
            r5.a(r2, r6)
            fc.c r5 = fc.c.NO_NETWORK
            r9.c(r5, r1)
            return
        L_0x0061:
            yb.c r5 = r4.f28573g
            if (r5 == 0) goto L_0x0068
            r5.a(r8, r6, r7, r9)
        L_0x0068:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wb.a.b(android.content.Context, java.util.List, dc.b, k7.a, fc.a):void");
    }

    public final xb.a c() {
        return this.f28570d;
    }

    public final boolean d(@NotNull dc.a aVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Monitoring", "init: Monitoring module version = 5.20.1");
        cVar.a("Monitoring", "Initializing Monitoring SDK. MonitoringInternalInitParams: " + aVar);
        this.f28567a = new Handler(Looper.getMainLooper());
        this.f28572f = aVar.c();
        String a10 = aVar.a();
        this.f28571e = a10;
        if (TextUtils.isEmpty(a10)) {
            cVar.p("Monitoring", "BrandId is empty. Aborting");
            return false;
        }
        String str = this.f28571e;
        if (str != null) {
            this.f28570d = new xb.a(str);
        }
        xb.a aVar2 = this.f28570d;
        if (aVar2 == null) {
            return false;
        }
        if (aVar2 != null) {
            aVar2.m(aVar.b());
        }
        if (aVar2 != null) {
            this.f28568b = new ac.a(this.f28571e, aVar2);
        }
        this.f28573g = new c(this.f28571e, this.f28572f, this.f28570d);
        this.f28569c = true;
        return true;
    }

    public boolean e() {
        return this.f28569c;
    }

    public boolean f() {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Monitoring", "Logging out...");
        if (!this.f28569c) {
            cVar.p("Monitoring", "Not initialized");
            return true;
        }
        xb.a aVar = this.f28570d;
        if (aVar != null) {
            aVar.a();
        }
        this.f28570d = null;
        this.f28571e = null;
        this.f28572f = null;
        this.f28569c = false;
        return true;
    }

    public final void g(@NotNull Runnable runnable) {
        Handler handler = this.f28567a;
        if (handler != null) {
            handler.post(runnable);
        }
    }
}
