package com.ngapp.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.m;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.InstallState;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.activities.MainActivity;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.r8;
import com.pokerstars.mf.s8;
import com.pokerstars.mf.v;
import com.pokerstars.mf.w;
import com.pokerstars.mf.x8;
import com.pokerstars.mpsrv.Configuration;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.f;
import retrofit2.u;
import retrofit2.v;
import se.o1;
import uk.pokerstars.casino.R;
import we.c2;
import we.g0;
import we.o0;
import we.q0;

public final class UpdaterActivity extends androidx.appcompat.app.d {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f21159j = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public long f21160f = -1;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public JsonObject f21161g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f21162h;

    /* renamed from: i  reason: collision with root package name */
    private int f21163i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class b extends t implements Function1<AppUpdateInfo, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ AppUpdateManager f21164l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ UpdaterActivity f21165m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(AppUpdateManager appUpdateManager, UpdaterActivity updaterActivity) {
            super(1);
            this.f21164l = appUpdateManager;
            this.f21165m = updaterActivity;
        }

        /* access modifiers changed from: private */
        public static final void c(UpdaterActivity updaterActivity, InstallState installState) {
            int installStatus = installState.installStatus();
            if (installStatus != 10) {
                if (installStatus != 11) {
                    switch (installStatus) {
                        case 0:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            break;
                        case 1:
                            sd.a.g("PYR_179327_app_update", "required_app_update_cta_clicked", Configuration.getCurrentNetworkConnectionType(), 0, 8, (Object) null);
                            updaterActivity.f21160f = -1;
                            return;
                        case 2:
                            if (updaterActivity.f21160f == -1) {
                                updaterActivity.f21160f = System.currentTimeMillis();
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                } else {
                    if (updaterActivity.f21160f != -1) {
                        sd.a.f("PYR_179327_app_update", "required_app_update_downloaded", Configuration.getCurrentNetworkConnectionType(), System.currentTimeMillis() - updaterActivity.f21160f);
                    }
                    updaterActivity.f21160f = -1;
                    return;
                }
            }
            updaterActivity.f21160f = -1;
        }

        public final void b(@NotNull AppUpdateInfo appUpdateInfo) {
            if (appUpdateInfo.updateAvailability() != 2 || !appUpdateInfo.isUpdateTypeAllowed(1)) {
                this.f21165m.L();
                return;
            }
            try {
                w.a aVar = w.f31748c;
                if (aVar.s()) {
                    this.f21164l.registerListener(new a(this.f21165m));
                }
                this.f21164l.startUpdateFlowForResult(appUpdateInfo, 1, (Activity) this.f21165m, 1001);
                if (aVar.s()) {
                    sd.a.g("PYR_179327_app_update", "required_app_update_displayed", Configuration.getCurrentNetworkConnectionType(), 0, 8, (Object) null);
                }
            } catch (IntentSender.SendIntentException e10) {
                d1.f(e10);
                this.f21165m.J();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((AppUpdateInfo) obj);
            return Unit.f39065a;
        }
    }

    public static final class c implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UpdaterActivity f21166a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ OkHttpClient f21167b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f.a f21168c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ArrayList<String> f21169d;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Throwable f21170l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Throwable th2) {
                super(0);
                this.f21170l = th2;
            }

            @NotNull
            public final String invoke() {
                String message = this.f21170l.getMessage();
                return "onFailure: " + message;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ u<JsonObject> f21171l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(u<JsonObject> uVar) {
                super(0);
                this.f21171l = uVar;
            }

            @NotNull
            public final String invoke() {
                ResponseBody d10 = this.f21171l.d();
                return "error response: " + d10;
            }
        }

        c(UpdaterActivity updaterActivity, OkHttpClient okHttpClient, f.a aVar, ArrayList<String> arrayList) {
            this.f21166a = updaterActivity;
            this.f21167b = okHttpClient;
            this.f21168c = aVar;
            this.f21169d = arrayList;
        }

        public void onFailure(@NotNull retrofit2.b<JsonObject> bVar, @NotNull Throwable th2) {
            if (!this.f21166a.isFinishing()) {
                a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(th2), 7, (Object) null);
                this.f21166a.G(this.f21167b, this.f21168c, this.f21169d);
            }
        }

        public void onResponse(@NotNull retrofit2.b<JsonObject> bVar, @NotNull u<JsonObject> uVar) {
            if (this.f21166a.isFinishing()) {
                return;
            }
            if (uVar.f()) {
                JsonObject a10 = uVar.a();
                if (a10 != null) {
                    this.f21166a.f21161g = a10;
                    this.f21166a.I();
                    return;
                }
                this.f21166a.G(this.f21167b, this.f21168c, this.f21169d);
                return;
            }
            a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(uVar), 7, (Object) null);
            this.f21166a.G(this.f21167b, this.f21168c, this.f21169d);
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ int f21172l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(int i10) {
            super(0);
            this.f21172l = i10;
        }

        @NotNull
        public final String invoke() {
            int i10 = this.f21172l;
            return "Update flow failed! Result code: " + i10;
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f21173l = new e();

        e() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "The app is released with incorrectly configured updater URLs!";
        }
    }

    public static final class f extends x8.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UpdaterActivity f21174a;

        f(UpdaterActivity updaterActivity) {
            this.f21174a = updaterActivity;
        }

        public void a(@NotNull v vVar) {
            this.f21174a.L();
        }
    }

    private final void D() {
        if (!q0.d() || !w.f31748c.r()) {
            L();
            return;
        }
        AppUpdateManager create = AppUpdateManagerFactory.create(this);
        create.getAppUpdateInfo().addOnSuccessListener(new jc.c(new b(create, this))).addOnFailureListener(new jc.d(this));
    }

    /* access modifiers changed from: private */
    public static final void E(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void F(UpdaterActivity updaterActivity, Exception exc) {
        d1.f(exc);
        updaterActivity.L();
    }

    /* access modifiers changed from: private */
    public final void G(OkHttpClient okHttpClient, f.a aVar, ArrayList<String> arrayList) {
        if (!arrayList.isEmpty()) {
            v.b b10 = new v.b().g(okHttpClient).b(aVar);
            ((o1) b10.c(arrayList.remove(0)).e().b(o1.class)).a(w.f31748c.i(), UUID.randomUUID().toString()).enqueue(new c(this, okHttpClient, aVar, arrayList));
            return;
        }
        L();
    }

    /* access modifiers changed from: private */
    public static final void H(UpdaterActivity updaterActivity) {
        View findViewById;
        if (updaterActivity.getLifecycle().b().isAtLeast(m.b.RESUMED) && (findViewById = updaterActivity.findViewById(R.id.reconnecting_progress)) != null) {
            findViewById.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public final void I() {
        Unit unit;
        JsonObject jsonObject = this.f21161g;
        if (jsonObject != null) {
            s8.f(this, jsonObject);
            r8.h(jsonObject);
            int b10 = r8.b(jsonObject);
            if (b10 != 0) {
                w.a aVar = w.f31748c;
                if (!aVar.k()) {
                    List<URL> e10 = r8.e(jsonObject);
                    boolean z10 = true;
                    if (!e10.isEmpty()) {
                        if (b10 != 1) {
                            z10 = false;
                        }
                        x8 x8Var = new x8(this, z10, e10, new f(this));
                        x8Var.show();
                        x8Var.s();
                        if (aVar.s()) {
                            sd.a.g("PYR_179327_app_update", "required_app_update_displayed", Configuration.getCurrentNetworkConnectionType(), 0, 8, (Object) null);
                        }
                    } else {
                        L();
                    }
                    unit = Unit.f39065a;
                }
            }
            L();
            unit = Unit.f39065a;
        } else {
            unit = null;
        }
        if (unit == null) {
            L();
        }
    }

    /* access modifiers changed from: private */
    public final void J() {
        q0.g(this);
        TextView textView = (TextView) findViewById(R.id.main_reconnecting_msg);
        if (textView != null) {
            textView.setText(R.string.We_have_made_improvements_to_t_ELL);
            textView.setOnClickListener(new jc.a(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void K(UpdaterActivity updaterActivity, View view) {
        q0.g(updaterActivity);
    }

    /* access modifiers changed from: private */
    public final void L() {
        Uri data = getIntent().getData();
        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        intent.setData(data);
        startActivity(intent);
        finish();
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 != 1001) {
            super.onActivityResult(i10, i11, intent);
        } else if (i11 == -1) {
            L();
        } else if (i11 != 0 || !w.f31748c.k()) {
            a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new d(i11), 7, (Object) null);
            if (this.f21163i < 5) {
                D();
            } else {
                J();
            }
            this.f21163i++;
        } else {
            L();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        int i10 = 1;
        if (!(intent == null || !Intrinsics.a("android.intent.action.VIEW", intent.getAction()) || intent.getData() == null)) {
            f0.A0().C1(true);
        }
        try {
            if (g0.F()) {
                i10 = 4;
            }
            setRequestedOrientation(i10);
        } catch (Exception unused) {
        }
        setContentView((int) R.layout.activity_main);
        c2.d(this);
        if (w.f31748c.p()) {
            OkHttpClient build = new OkHttpClient.Builder().build();
            uo.a g10 = uo.a.g(new Gson());
            ArrayList<String> c10 = c2.c(this);
            if (c2.a(c10)) {
                G(build, g10, c10);
            } else {
                a3.J(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, e.f21173l, 7, (Object) null);
                L();
            }
        } else {
            D();
        }
        ImageView imageView = (ImageView) findViewById(R.id.app_image);
        if (imageView != null) {
            imageView.setImageResource(o0.o("&logo_psc_compacted"));
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (w.f31748c.r() && this.f21162h) {
            L();
        }
        f0.M.postDelayed(new jc.b(this), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }
}
