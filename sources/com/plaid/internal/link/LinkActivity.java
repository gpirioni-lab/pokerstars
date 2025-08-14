package com.plaid.internal.link;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.w;
import androidx.lifecycle.w0;
import androidx.lifecycle.x0;
import com.plaid.internal.ca;
import com.plaid.internal.core.ui_components.PlaidLoadingView;
import com.plaid.internal.ga;
import com.plaid.internal.i7;
import com.plaid.internal.j7;
import com.plaid.internal.k7;
import com.plaid.internal.kh;
import com.plaid.internal.l7;
import com.plaid.internal.le;
import com.plaid.internal.ma;
import com.plaid.internal.n4;
import com.plaid.internal.na;
import com.plaid.internal.nh;
import com.plaid.internal.oa;
import com.plaid.internal.ph;
import com.plaid.internal.qh;
import com.plaid.internal.rb;
import com.plaid.internal.sb;
import com.plaid.internal.u7;
import com.plaid.internal.u8;
import com.plaid.internal.ug;
import com.plaid.internal.x5;
import com.plaid.internal.x8;
import com.plaid.internal.xa;
import com.plaid.internal.xd;
import com.plaid.internal.xg;
import com.plaid.internal.z7;
import com.plaid.link.Plaid;
import com.plaid.link.R;
import com.plaid.link.exception.LinkException;
import com.plaid.link.result.LinkError;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkExitMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/plaid/internal/link/LinkActivity;", "Lcom/plaid/internal/ca;", "Lcom/plaid/internal/qh;", "Lcom/plaid/internal/kh;", "<init>", "()V", "a", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public class LinkActivity extends ca implements qh, kh {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f22781e = new a();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final m f22782c = new w0(n0.b(j7.class), new f(this), new h(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final m f22783d = new w0(n0.b(ma.class), new g(this), new e(this));

    public static final class a {
        @NotNull
        public final Intent a(@NotNull Context context) {
            Intent intent = new Intent(context, LinkActivity.class);
            intent.setFlags(67108864);
            return intent;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.link.LinkActivity$onBackPressed$1", f = "LinkActivity.kt", l = {162}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22784a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ LinkActivity f22785b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(LinkActivity linkActivity, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f22785b = linkActivity;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f22785b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f22785b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22784a;
            if (i10 == 0) {
                u.b(obj);
                LinkActivity linkActivity = this.f22785b;
                a aVar = LinkActivity.f22781e;
                j7 d10 = linkActivity.d();
                this.f22784a = 1;
                obj = d10.a(this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (!((Boolean) obj).booleanValue()) {
                LinkActivity.super.onBackPressed();
            }
            return Unit.f39065a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.link.LinkActivity$onCreate$1", f = "LinkActivity.kt", l = {72}, m = "invokeSuspend")
    public static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22786a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ LinkActivity f22787b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(LinkActivity linkActivity, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f22787b = linkActivity;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f22787b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new c(this.f22787b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22786a;
            boolean z10 = true;
            if (i10 == 0) {
                u.b(obj);
                LinkActivity linkActivity = this.f22787b;
                a aVar = LinkActivity.f22781e;
                j7 d10 = linkActivity.d();
                this.f22786a = 1;
                sb sbVar = d10.f22520e;
                if (sbVar == null) {
                    sbVar = null;
                }
                obj = sbVar.a(this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rb rbVar = (rb) obj;
            if (rbVar != null) {
                LinkActivity linkActivity2 = this.f22787b;
                String str = rbVar.f23226b;
                int i11 = 0;
                if (!(str == null || str.length() == 0)) {
                    z10 = false;
                }
                if (!z10) {
                    try {
                        i11 = Color.parseColor(str);
                    } catch (Exception unused) {
                        throw new RuntimeException("Expecting " + str + " to have the format #RRGGBB");
                    }
                }
                linkActivity2.getWindow().addFlags(Integer.MIN_VALUE);
                linkActivity2.getWindow().setStatusBarColor(i11);
                boolean z11 = rbVar.f23227c;
                a aVar2 = LinkActivity.f22781e;
                if (z11) {
                    linkActivity2.getWindow().setFlags(8192, 8192);
                }
            }
            return Unit.f39065a;
        }
    }

    public /* synthetic */ class d extends p implements Function1<n4, Unit> {
        public d(Object obj) {
            super(1, obj, LinkActivity.class, "navigate", "navigate(Lcom/plaid/internal/workflow/model/Destination;)V", 0);
        }

        public Object invoke(Object obj) {
            LinkError linkError;
            Unit unit;
            n4 n4Var = (n4) obj;
            LinkActivity linkActivity = (LinkActivity) this.receiver;
            a aVar = LinkActivity.f22781e;
            linkActivity.getClass();
            xd.a.a(xd.f23627a, Intrinsics.i("Navigating to ", n4Var), false, 2);
            try {
                if (Intrinsics.a(n4Var, n4.d.f22887a)) {
                    linkActivity.a((Fragment) new u8());
                } else if (n4Var instanceof n4.g) {
                    linkActivity.a((Fragment) ((n4.g) n4Var).f22889a.invoke(((n4.g) n4Var).a()));
                } else if (n4Var instanceof n4.h) {
                    Plaid.INSTANCE.setLinkResultAndFinish$link_sdk_release(linkActivity, 96171, ((n4.h) n4Var).f22906a);
                } else if (n4Var instanceof n4.c) {
                    Plaid.INSTANCE.setLinkResultAndFinish$link_sdk_release(linkActivity, 6148, ((n4.c) n4Var).f22886a);
                } else if (n4Var instanceof n4.e) {
                    linkActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((n4.e) n4Var).f22888a)));
                } else if (n4Var instanceof n4.a) {
                    linkActivity.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(Intrinsics.i("tel:", ((n4.a) n4Var).f22884a))));
                } else if (n4Var instanceof n4.i) {
                    linkActivity.a((Fragment) new ug());
                } else if (n4Var instanceof n4.f) {
                    y1 unused = k.d(w.a(linkActivity), (CoroutineContext) null, (o0) null, new x5(linkActivity, (kotlin.coroutines.d<? super x5>) null), 3, (Object) null);
                } else if (n4Var instanceof n4.b) {
                    ma maVar = (ma) linkActivity.f22783d.getValue();
                    boolean z10 = ((n4.b) n4Var).f22885a;
                    maVar.getClass();
                    if (z10) {
                        y1 unused2 = k.d(v0.a(maVar), (CoroutineContext) null, (o0) null, new na(maVar, (kotlin.coroutines.d<? super na>) null), 3, (Object) null);
                    }
                    if (maVar.f22833j == null) {
                        unit = null;
                    } else {
                        maVar.a().f22634c = true;
                        unit = Unit.f39065a;
                    }
                    if (unit == null) {
                        y1 unused3 = k.d(v0.a(maVar), (CoroutineContext) null, (o0) null, new oa(maVar, (kotlin.coroutines.d<? super oa>) null), 3, (Object) null);
                    }
                }
            } catch (Exception e10) {
                xd.a aVar2 = xd.f23627a;
                xd.a.b(aVar2, (Throwable) e10, Intrinsics.i("Error occurred while trying to render: ", n4Var), false, 4);
                if (e10 instanceof u7) {
                    xd.a.a(aVar2, (Throwable) e10, false, 2);
                    linkError = LinkError.Companion.fromException$link_sdk_release(new LinkException("Link has exited unexpectedly please report this to support via https://dashboard.plaid.com/support with the session id if it persists"));
                } else {
                    linkError = LinkError.Companion.fromException$link_sdk_release(e10);
                }
                Plaid.INSTANCE.setLinkResultAndFinish$link_sdk_release(linkActivity, 6148, new LinkExit(linkError, (LinkExitMetadata) null, 2, (DefaultConstructorMarker) null));
            }
            return Unit.f39065a;
        }
    }

    public static final class e extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ LinkActivity f22788a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(LinkActivity linkActivity) {
            super(0);
            this.f22788a = linkActivity;
        }

        public Object invoke() {
            return new ga(this.f22788a.d().f22516a);
        }
    }

    public static final class f extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f22789a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(ComponentActivity componentActivity) {
            super(0);
            this.f22789a = componentActivity;
        }

        public Object invoke() {
            return this.f22789a.getViewModelStore();
        }
    }

    public static final class g extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f22790a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(ComponentActivity componentActivity) {
            super(0);
            this.f22790a = componentActivity;
        }

        public Object invoke() {
            return this.f22790a.getViewModelStore();
        }
    }

    public static final class h extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ LinkActivity f22791a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(LinkActivity linkActivity) {
            super(0);
            this.f22791a = linkActivity;
        }

        public Object invoke() {
            LinkActivity linkActivity = this.f22791a;
            linkActivity.getClass();
            return new l7(Plaid.INSTANCE.providePlaidComponent$link_sdk_release(linkActivity.getApplication()));
        }
    }

    public static final ma a(LinkActivity linkActivity) {
        return (ma) linkActivity.f22783d.getValue();
    }

    @NotNull
    public x0.b c() {
        return new x8(d().f22516a);
    }

    public final j7 d() {
        return (j7) this.f22782c.getValue();
    }

    public void onBackPressed() {
        y1 unused = k.d(v0.a(d()), (CoroutineContext) null, (o0) null, new b(this, (kotlin.coroutines.d<? super b>) null), 3, (Object) null);
    }

    public void onCreate(Bundle bundle) {
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        z7 z7Var = null;
        y1 unused = k.d(v0.a(d()), (CoroutineContext) null, (o0) null, new c(this, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
        setContentView(R.layout.plaid_activity_link);
        j7 d10 = d();
        d dVar = new d(this);
        d10.getClass();
        z7 z7Var2 = d10.f22517b;
        if (z7Var2 != null) {
            z7Var = z7Var2;
        }
        z7Var.f23679a.observe(this, new k7(dVar));
        super.onCreate(bundle);
    }

    public void a(Intent intent) {
        le leVar;
        Exception exc;
        xd.a.a(xd.f23627a, "onIntentReady", false, 2);
        j7 d10 = d();
        if (intent != null) {
            if (intent.getBooleanExtra("redirect_error", false)) {
                Serializable serializableExtra = intent.getSerializableExtra("redirect_error_exception");
                if (serializableExtra != null) {
                    exc = (Exception) serializableExtra;
                } else {
                    exc = new RuntimeException("Unknown oauth redirect exception");
                }
                leVar = new le.d(exc);
            } else if (intent.hasExtra("link_oauth_redirect") || intent.hasExtra("link_out_of_process_complete_redirect") || intent.hasExtra("link_out_of_process_closed_redirect_uri")) {
                if (intent.hasExtra("link_out_of_process_closed_redirect_uri")) {
                    leVar = new le.c();
                } else {
                    String stringExtra = intent.getStringExtra("link_oauth_received_redirect_uri");
                    if (stringExtra == null) {
                        String stringExtra2 = intent.getStringExtra("link_out_of_process_complete_redirect_uri");
                        if (stringExtra2 == null) {
                            leVar = new le.d(new RuntimeException("Redirect uri cannot be null"));
                        } else {
                            leVar = new le.b(stringExtra2);
                        }
                    } else {
                        leVar = new le.a(stringExtra);
                    }
                }
            }
            d10.getClass();
            y1 unused = k.d(v0.a(d10), (CoroutineContext) null, (o0) null, new i7(leVar, d10, (kotlin.coroutines.d<? super i7>) null), 3, (Object) null);
        }
        leVar = null;
        d10.getClass();
        y1 unused2 = k.d(v0.a(d10), (CoroutineContext) null, (o0) null, new i7(leVar, d10, (kotlin.coroutines.d<? super i7>) null), 3, (Object) null);
    }

    public PlaidLoadingView b() {
        return (PlaidLoadingView) findViewById(R.id.plaid_rising_tide);
    }

    public void a(@NotNull Fragment fragment) {
        s0 q10 = getSupportFragmentManager().q();
        q10.q(R.id.fragment_container, fragment);
        q10.j();
    }

    @NotNull
    public x0.b a(@NotNull Function1<? super xa, ? extends nh> function1) {
        return new ph(function1, d().f22516a);
    }

    @NotNull
    public x0.b a() {
        return new xg(d().f22516a);
    }
}
