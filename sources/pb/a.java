package pb;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.liveperson.infra.g;
import com.liveperson.infra.j;
import com.liveperson.infra.k;
import com.liveperson.infra.q;
import com.liveperson.infra.r;
import h7.f;
import java.util.Objects;
import l7.c;
import l7.d;
import s9.k0;
import sa.j0;
import sa.n0;
import y7.i;
import y7.l;

public class a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static String f27646a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static j7.a f27647b = j7.a.f11817a.a();

    /* renamed from: pb.a$a  reason: collision with other inner class name */
    class C0412a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z8.c f27648a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ j f27649b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f f27650c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ long f27651d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f27652e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Context f27653f;

        C0412a(z8.c cVar, j jVar, f fVar, long j10, c cVar2, Context context) {
            this.f27648a = cVar;
            this.f27649b = jVar;
            this.f27650c = fVar;
            this.f27651d = j10;
            this.f27652e = cVar2;
            this.f27653f = context;
        }

        public void a() {
            u7.c cVar = u7.c.f17176a;
            cVar.a("LivePerson", "onInitSucceed: lp_messaging_sdk module version = 5.20.1");
            z8.c cVar2 = this.f27648a;
            if (cVar2 != null) {
                cVar2.c();
            }
            if (this.f27649b.f()) {
                wb.b bVar = wb.b.f28574a;
                if (bVar.d()) {
                    cVar.a("LivePerson", "initialize: Monitoring already initialized. Return success");
                    a.f27647b.e(this.f27650c, this.f27651d, (String) null);
                    this.f27652e.a();
                    return;
                }
                cVar.a("LivePerson", "initialize: initializing monitoring");
                if (bVar.c(new dc.a(this.f27653f, a.f27646a, this.f27649b.e().a()))) {
                    a.f27647b.e(this.f27650c, this.f27651d, (String) null);
                    this.f27652e.a();
                    return;
                }
                a.f27647b.e(this.f27650c, this.f27651d, "Monitoring initialization failed");
                this.f27652e.b(new Exception("Monitoring initialization failed"));
                return;
            }
            a.f27647b.e(this.f27650c, this.f27651d, (String) null);
            this.f27652e.a();
        }

        public void b(Exception exc) {
            z8.c cVar = this.f27648a;
            if (cVar != null) {
                cVar.c();
            }
            a.f27647b.e(this.f27650c, this.f27651d, exc.toString());
            this.f27652e.b(exc);
        }
    }

    class b implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Handler f27654a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ qb.a f27655b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ z8.c f27656c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f27657d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ f f27658e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f27659f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ long f27660g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ String f27661h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ boolean f27662i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ r f27663j;

        b(Handler handler, qb.a aVar, z8.c cVar, String str, f fVar, String str2, long j10, String str3, boolean z10, r rVar) {
            this.f27654a = handler;
            this.f27655b = aVar;
            this.f27656c = cVar;
            this.f27657d = str;
            this.f27658e = fVar;
            this.f27659f = str2;
            this.f27660g = j10;
            this.f27661h = str3;
            this.f27662i = z10;
            this.f27663j = rVar;
        }

        public void a() {
            if (wb.b.f28574a.e()) {
                Handler handler = this.f27654a;
                qb.a aVar = this.f27655b;
                Objects.requireNonNull(aVar);
                handler.post(new b(aVar));
            } else {
                Handler handler2 = this.f27654a;
                qb.a aVar2 = this.f27655b;
                Objects.requireNonNull(aVar2);
                handler2.post(new c(aVar2));
            }
            z8.c cVar = this.f27656c;
            if (cVar != null) {
                cVar.c();
                String str = this.f27657d;
                if (str != null) {
                    z8.b.f18967a.g(str);
                }
            }
            a.f27647b.f(this.f27658e, this.f27659f, this.f27660g, !TextUtils.isEmpty(this.f27661h), this.f27662i, this.f27663j, (String) null);
        }

        public void b(Exception exc) {
            Handler handler = this.f27654a;
            qb.a aVar = this.f27655b;
            Objects.requireNonNull(aVar);
            handler.post(new c(aVar));
            z8.c cVar = this.f27656c;
            if (cVar != null) {
                cVar.b();
            }
            a.f27647b.f(this.f27658e, this.f27659f, this.f27660g, !TextUtils.isEmpty(this.f27661h), this.f27662i, this.f27663j, exc.getMessage());
        }
    }

    @Nullable
    public static Fragment c(k7.a aVar, com.liveperson.infra.d dVar) {
        return d(aVar, dVar, f.VERSION_3);
    }

    @Nullable
    private static Fragment d(k7.a aVar, com.liveperson.infra.d dVar, f fVar) {
        boolean z10;
        u7.c cVar = u7.c.f17176a;
        cVar.i("LivePerson", "Getting Conversation Fragment");
        boolean z11 = true;
        if (!j()) {
            cVar.d("LivePerson", r7.a.ERR_00000119, "SDK is not initialized. Not returning a Conversation Fragment.");
            j7.a aVar2 = f27647b;
            if (dVar.a() != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            aVar2.c(fVar, aVar, z10, true, "SDK is not initialized. Not returning a Conversation Fragment.");
            return null;
        }
        j7.a aVar3 = f27647b;
        if (dVar.a() == null) {
            z11 = false;
        }
        aVar3.c(fVar, aVar, z11, true, (String) null);
        return i.b().a(f27646a, aVar, dVar);
    }

    @NonNull
    public static String e() {
        u7.c.f17176a.i("LivePerson", "Getting SDK Version Name");
        f27647b.d(f27646a, "5.20.1");
        return "5.20.1";
    }

    public static void f(Context context, j jVar) {
        g(context, jVar, f.VERSION_2);
    }

    private static void g(Context context, j jVar, f fVar) {
        j jVar2 = jVar;
        f fVar2 = fVar;
        h(context.getApplicationContext(), jVar2);
        i(jVar.b());
        long b10 = s9.b.f27857a.b();
        Context applicationContext = context.getApplicationContext();
        u7.c cVar = u7.c.f17176a;
        cVar.i("LivePerson", "=== Initializing LivePerson SDK ===");
        cVar.i("LivePerson", cb.d.d(applicationContext, "LivePerson Environment Details", jVar.a()));
        Thread.currentThread().setUncaughtExceptionHandler(k0.b(Thread.currentThread().getUncaughtExceptionHandler()));
        c c10 = jVar.c();
        z8.c a10 = z8.b.f18967a.a(z8.f.INIT_SDK);
        C0412a aVar = r0;
        C0412a aVar2 = new C0412a(a10, jVar, fVar, b10, c10, applicationContext);
        jVar2.h(aVar);
        if (!j.g(jVar)) {
            if (c10 != null) {
                c10.b(new Exception("InitLivePersonProperties not valid or missing parameters."));
            }
            cVar.p("LivePerson", "Invalid InitLivePersonProperties!");
            f27647b.e(fVar, b10, "InitLivePersonProperties not valid or missing parameters.");
            if (a10 != null) {
                a10.b();
                return;
            }
            return;
        }
        f fVar3 = fVar;
        if (!j()) {
            f27646a = jVar.b();
            i b11 = i.b();
            String e10 = e();
            jVar.d();
            b11.d(applicationContext, new l(jVar2, e10, (k) null));
            return;
        }
        f27647b.e(fVar3, b10, (String) null);
        if (a10 != null) {
            a10.c();
        }
        c10.a();
    }

    private static void h(Context context, j jVar) {
        n0.b().d(context, jVar.b(), jVar.a());
    }

    private static void i(String str) {
        z8.b.i(str);
    }

    private static boolean j() {
        boolean f10 = i.b().f();
        boolean isEmpty = TextUtils.isEmpty(f27646a);
        if (f10 && isEmpty) {
            f27646a = i.b().c().e();
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("LivePerson", "isInitialized = " + f10);
        if (!f10 || TextUtils.isEmpty(f27646a)) {
            return false;
        }
        return true;
    }

    public static void k(Context context, String str, String str2, boolean z10, r rVar, qb.a aVar) {
        l(context, str, str2, z10, rVar, aVar, f.VERSION_2);
    }

    private static void l(Context context, String str, String str2, boolean z10, r rVar, qb.a aVar, f fVar) {
        String str3 = str;
        long b10 = s9.b.f27857a.b();
        u7.c.f17176a.i("LivePerson", "Logging out LivePerson SDK and clearing all stored data");
        f27646a = str3;
        Handler handler = new Handler();
        String str4 = str2;
        l lVar = new l(new j(str3, str4, (c) null), e(), (k) null);
        z8.c a10 = z8.b.f18967a.a(z8.f.LOGOUT);
        String i10 = w7.b.e().i("otelDomainConsumerSdk", f27646a, (String) null);
        i.b().g(context, lVar, z10, rVar, new b(handler, aVar, a10, i10, fVar, str3, b10, str4, z10, rVar));
    }

    public static void m(k7.a aVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.i("LivePerson", "Reconnecting");
        if (!j()) {
            f27647b.g(f.VERSION_2, f27646a, aVar, "SDK is not initialized. Cancelling reconnect.");
            cVar.d("LivePerson", r7.a.ERR_0000011C, "SDK is not initialized. Cancelling reconnect.");
            return;
        }
        z8.b.f18967a.k(z8.f.RECONNECT_AFTER_TOKEN_EXPIRED).a(z8.a.LP_ACCOUNT_ID, f27646a);
        f27647b.g(f.VERSION_2, f27646a, aVar, (String) null);
        n0.b().a().y0(f27646a, aVar);
    }

    public static void n(String str, String str2, String str3, k7.a aVar, g<Void, Exception> gVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.i("LivePerson", "Registering for Push Notifications");
        if (!j()) {
            cVar.d("LivePerson", r7.a.ERR_0000011F, "SDK is not initialized. Cancelling registration.");
            f27647b.h(f.VERSION_2, str, q.FCM, aVar, !TextUtils.isEmpty(str3), "SDK is not initialized. Cancelling registration.");
            return;
        }
        j0 a10 = n0.b().a();
        q qVar = q.FCM;
        a10.B0(str, str2, str3, qVar, aVar, gVar);
        f27647b.h(f.VERSION_2, str, qVar, aVar, !TextUtils.isEmpty(str3), (String) null);
    }

    public static void o(z6.a aVar) {
        boolean z10;
        u7.c cVar = u7.c.f17176a;
        cVar.i("LivePerson", "Setting the LivePerson Callback Listener");
        if (aVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!j()) {
            cVar.d("LivePerson", r7.a.ERR_0000012C, "SDK is not initialized. Rejecting callback assignment.");
            f27647b.b(f27646a, z10, "SDK is not initialized. Rejecting callback assignment.", true);
            return;
        }
        n0.b().a().S0(aVar);
        f27647b.b(f27646a, z10, (String) null, true);
    }
}
