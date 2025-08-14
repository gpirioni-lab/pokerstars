package com.liveperson.infra;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import i9.d;
import i9.e;
import n7.f;
import o7.h;
import s9.c0;
import s9.s0;
import x8.o;

public enum i {
    instance;
    
    private static final String FILE_PROVIDER_AUTHORITY_PREFIX = "com.liveperson.infra.provider.";
    public static final String KEY_AUTH_KEY = "auth_key";
    public static final String KEY_BRAND_ID = "brand_id";
    public static final String KEY_READ_ONLY = "read_only";
    public static final String KEY_VIEW_PARAMS = "view_params";
    public static final String SDK_VERSION = "SDK_VERSION";
    private static final String TAG = "Infra";
    private h7.b analyticsService;
    private w7.a consumerManager;
    private f dbEncryptionService;
    private s7.b eventManagerService;
    private Context mAppContext;
    private Handler mAppHandler;
    private l mConnectionService;
    private String mHostVersion;
    private v7.a mLoggos;
    private m7.c mLptagEnvironment;
    d9.b stateMachine;

    class a extends i9.c {

        /* renamed from: a  reason: collision with root package name */
        private final Context f10753a;

        /* renamed from: b  reason: collision with root package name */
        private final f9.a f10754b;

        /* renamed from: c  reason: collision with root package name */
        private final i9.c f10755c;

        a(Context context, f9.a aVar, i9.c cVar) {
            this.f10753a = context;
            this.f10754b = aVar;
            this.f10755c = cVar;
        }

        public l7.c a() {
            return this.f10755c.a();
        }

        public void b() {
            u7.c.f17176a.a(i.TAG, "Initializing!");
            i.this.initInfra(this.f10753a, this.f10754b);
            this.f10755c.b();
        }
    }

    class b extends d {

        /* renamed from: a  reason: collision with root package name */
        private final Context f10757a;

        /* renamed from: b  reason: collision with root package name */
        private final d f10758b;

        /* renamed from: c  reason: collision with root package name */
        private final f9.a f10759c;

        class a implements g9.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g9.a f10761a;

            a(g9.a aVar) {
                this.f10761a = aVar;
            }

            public void a() {
                this.f10761a.a();
            }

            public void b(Exception exc) {
                this.f10761a.b(exc);
            }
        }

        /* renamed from: com.liveperson.infra.i$b$b  reason: collision with other inner class name */
        class C0136b implements h9.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h9.a f10763a;

            C0136b(h9.a aVar) {
                this.f10763a = aVar;
            }

            public void a() {
                u7.c.f17176a.a(i.TAG, "Shutting down for logout...");
                i.this.infraShutDown();
                this.f10763a.a();
            }
        }

        b(Context context, f9.a aVar, d dVar) {
            this.f10757a = context;
            this.f10758b = dVar;
            this.f10759c = aVar;
        }

        public l7.d a() {
            return this.f10758b.a();
        }

        public void b() {
            i.this.initInfra(this.f10757a, this.f10759c);
            this.f10758b.b();
        }

        public void c() {
            this.f10758b.c();
            i.this.clear();
            c0.b().a();
        }

        public void d(g9.a aVar) {
            this.f10758b.d(new a(aVar));
        }

        public void e(h9.a aVar) {
            this.f10758b.e(new C0136b(aVar));
        }
    }

    private class c extends e {

        /* renamed from: a  reason: collision with root package name */
        private final e f10765a;

        class a implements h9.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h9.a f10767a;

            a(h9.a aVar) {
                this.f10767a = aVar;
            }

            public void a() {
                u7.c.f17176a.a(i.TAG, "Shutting down...");
                i.this.infraShutDown();
                this.f10767a.a();
            }
        }

        c(e eVar) {
            this.f10765a = eVar;
        }

        public void a(h9.a aVar) {
            this.f10765a.a(new a(aVar));
        }
    }

    public static String getFileProviderAuthorityPrefix() {
        return FILE_PROVIDER_AUTHORITY_PREFIX;
    }

    /* access modifiers changed from: private */
    public void infraShutDown() {
        e.b().g();
        o.c().l();
        s0.e();
        h.f().h();
        this.mConnectionService.c();
        this.mAppHandler.removeCallbacksAndMessages((Object) null);
        this.mHostVersion = null;
    }

    /* access modifiers changed from: private */
    public void initInfra(Context context, f9.a aVar) {
        String str;
        setContext(context);
        if (aVar != null) {
            str = aVar.c();
        } else {
            str = null;
        }
        initSDKVersion(str);
        if (this.mLoggos == null) {
            this.mLoggos = new v7.a();
        }
        this.mLptagEnvironment = new m7.c();
        if (this.dbEncryptionService == null) {
            this.dbEncryptionService = new f();
        }
        this.mConnectionService = new l();
        if (aVar != null) {
            this.consumerManager = new w7.a(context, aVar.a());
            getEventManagerService().m(this.consumerManager);
        }
        c9.d.f17408a.n(context);
    }

    private void initSDKVersion(String str) {
        if (TextUtils.isEmpty(str)) {
            String i10 = w7.b.e().i(SDK_VERSION, "", "");
            this.mHostVersion = i10;
            if (TextUtils.isEmpty(i10)) {
                throw new IllegalStateException("must have a value for sdk-version!");
            }
            return;
        }
        this.mHostVersion = str;
        w7.b.e().n(SDK_VERSION, "", this.mHostVersion);
    }

    private void initStateMachine() {
        if (this.stateMachine == null) {
            d9.b bVar = new d9.b();
            this.stateMachine = bVar;
            bVar.k(new i9.f(bVar.g(), this.stateMachine));
        }
    }

    public void clear() {
        if (this.mAppContext != null) {
            w7.b.e().b();
            c9.d.f17408a.c();
            getEventManagerService().f();
            m7.b.a();
            getConsumerManager().e();
            h.f().c();
            o.g();
            this.dbEncryptionService.d();
            this.dbEncryptionService = null;
        }
    }

    public h7.b getAnalyticsService() {
        if (this.analyticsService == null) {
            this.analyticsService = new h7.b();
        }
        return this.analyticsService;
    }

    public Context getApplicationContext() {
        return this.mAppContext;
    }

    public Handler getApplicationHandler() {
        return this.mAppHandler;
    }

    public w7.a getConsumerManager() {
        return this.consumerManager;
    }

    public f getDBEncryptionService() {
        if (this.dbEncryptionService == null) {
            this.dbEncryptionService = new f();
        }
        return this.dbEncryptionService;
    }

    public s7.b getEventManagerService() {
        if (this.eventManagerService == null) {
            this.eventManagerService = new s7.b();
        }
        return this.eventManagerService;
    }

    public String getHostVersion() {
        return this.mHostVersion;
    }

    public v7.a getLoggos() {
        if (this.mLoggos == null) {
            this.mLoggos = new v7.a();
        }
        return this.mLoggos;
    }

    public m7.c getLptagEnvironment() {
        return this.mLptagEnvironment;
    }

    public void init(Context context, f9.a aVar, i9.c cVar) {
        a aVar2 = new a(context, aVar, cVar);
        boolean z10 = context.getResources().getBoolean(s.lp_interceptors_enabled);
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a(TAG, "init: Interceptors enabled: " + z10);
        if (z10) {
            aVar.b();
        }
        this.stateMachine.r(aVar2);
    }

    public void initAnalyticsService(Context context, String str, String str2) {
        getAnalyticsService().j(context, str, str2);
        getEventManagerService().g(context, str, str2);
    }

    public boolean isInitialized() {
        d9.b bVar = this.stateMachine;
        return bVar != null && bVar.s();
    }

    public void liteLogout() {
        h.f().d();
    }

    public void logout(Context context, f9.a aVar, d dVar) {
        this.stateMachine.t(new b(context, aVar, dVar));
    }

    public void postOnMainThread(Runnable runnable) {
        Handler handler = this.mAppHandler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public void registerToNetworkChanges() {
        l lVar = this.mConnectionService;
        if (lVar != null) {
            lVar.b();
        }
    }

    public void resetDBEncryptionService() {
        getDBEncryptionService().s();
    }

    @VisibleForTesting
    public void setApplicationHandler(Handler handler) {
        this.mAppHandler = handler;
    }

    public void setContext(Context context) {
        if (context != null) {
            this.mAppContext = context.getApplicationContext();
        } else {
            u7.c.f17176a.d(TAG, r7.a.ERR_0000004F, "setContext: The context cannot be null!");
        }
    }

    public void shutDown(e eVar) {
        this.stateMachine.u(new c(eVar));
    }

    public void unregisterToNetworkChanges() {
        l lVar = this.mConnectionService;
        if (lVar != null) {
            lVar.d();
        }
    }
}
