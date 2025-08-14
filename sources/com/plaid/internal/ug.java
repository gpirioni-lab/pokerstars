package com.plaid.internal;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.lifecycle.b1;
import androidx.lifecycle.v0;
import androidx.lifecycle.w;
import androidx.lifecycle.x0;
import b0.g;
import com.plaid.core.webview.PlaidWebview;
import com.plaid.link.R;
import id.f0;
import id.g0;
import id.h0;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.o0;
import ln.y1;
import on.b0;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.i;
import sk.m;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/ug;", "Landroidx/fragment/app/Fragment;", "Lcom/plaid/internal/bb;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class ug extends Fragment implements bb {

    /* renamed from: a  reason: collision with root package name */
    public wd f23397a;

    /* renamed from: b  reason: collision with root package name */
    public vg f23398b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final m f23399c = o.a(new a(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f23400d = new AtomicBoolean(false);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public Function0<Unit> f23401e = e.f23413a;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public Function0<Unit> f23402f = d.f23412a;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final androidx.activity.result.c<String> f23403g = registerForActivityResult(new g(), new g0(this));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final androidx.activity.result.c<String> f23404h = registerForActivityResult(new b0.b(), new h0(this));

    /* renamed from: i  reason: collision with root package name */
    public androidx.activity.result.c<Unit> f23405i;

    public static final class a extends t implements Function0<ec> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ug f23406a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(ug ugVar) {
            super(0);
            this.f23406a = ugVar;
        }

        public Object invoke() {
            vg vgVar = this.f23406a.f23398b;
            if (vgVar == null) {
                vgVar = null;
            }
            return vgVar.c();
        }
    }

    @f(c = "com.plaid.internal.workflow.webview.WebviewFragment$onCreateView$2", f = "WebviewFragment.kt", l = {73}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23407a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ug f23408b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(ug ugVar, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f23408b = ugVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f23408b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f23408b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23407a;
            wd wdVar = null;
            if (i10 == 0) {
                u.b(obj);
                vg vgVar = this.f23408b.f23398b;
                if (vgVar == null) {
                    vgVar = null;
                }
                this.f23407a = 1;
                he heVar = vgVar.f23480f;
                if (heVar == null) {
                    heVar = null;
                }
                obj = heVar.b(this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (((Boolean) obj).booleanValue()) {
                wd wdVar2 = this.f23408b.f23397a;
                if (wdVar2 != null) {
                    wdVar = wdVar2;
                }
                wdVar.f23537b.setBackgroundColor(androidx.core.content.a.getColor(this.f23408b.requireContext(), R.color.plaid_black_1000_opacity_50));
            } else {
                wd wdVar3 = this.f23408b.f23397a;
                if (wdVar3 != null) {
                    wdVar = wdVar3;
                }
                wdVar.f23537b.setBackgroundColor(-1);
            }
            return Unit.f39065a;
        }
    }

    @f(c = "com.plaid.internal.workflow.webview.WebviewFragment$onCreateView$3", f = "WebviewFragment.kt", l = {89}, m = "invokeSuspend")
    public static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23409a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ug f23410b;

        public static final class a<T> implements on.g {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ug f23411a;

            public a(ug ugVar) {
                this.f23411a = ugVar;
            }

            public Object emit(Object obj, kotlin.coroutines.d dVar) {
                String str = (String) obj;
                if (!this.f23411a.f23400d.get()) {
                    vg vgVar = this.f23411a.f23398b;
                    wd wdVar = null;
                    if (vgVar == null) {
                        vgVar = null;
                    }
                    vgVar.getClass();
                    y1 unused = k.d(v0.a(vgVar), (CoroutineContext) null, (o0) null, new wg(vgVar, (kotlin.coroutines.d<? super wg>) null), 3, (Object) null);
                    wd wdVar2 = this.f23411a.f23397a;
                    if (wdVar2 != null) {
                        wdVar = wdVar2;
                    }
                    wdVar.f23537b.loadUrl(str);
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(ug ugVar, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f23410b = ugVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f23410b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new c(this.f23410b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23409a;
            if (i10 == 0) {
                u.b(obj);
                vg vgVar = this.f23410b.f23398b;
                if (vgVar == null) {
                    vgVar = null;
                }
                b0<String> a10 = h.a(vgVar.f23483i);
                a aVar = new a(this.f23410b);
                this.f23409a = 1;
                if (a10.collect(aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                u.b(obj);
            }
            throw new i();
        }
    }

    public static final class d extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f23412a = new d();

        public d() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            return Unit.f39065a;
        }
    }

    public static final class e extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public static final e f23413a = new e();

        public e() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            return Unit.f39065a;
        }
    }

    public static final void a(ug ugVar, Boolean bool) {
        if (bool.booleanValue()) {
            ugVar.f23401e.invoke();
            return;
        }
        Toast.makeText(ugVar.getContext(), ugVar.getResources().getString(R.string.grant_camera_permission_to_continue), 0).show();
        ugVar.f23402f.invoke();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        s activity = getActivity();
        if (activity != null) {
            this.f23398b = (vg) new x0((b1) this, ((qh) activity).a()).a(vg.class);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.plaid.internal.workflow.panes.WorkflowViewModelFactoryProvider");
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        WebViewClient webViewClient;
        View inflate = layoutInflater.inflate(R.layout.plaid_webview_fragment, viewGroup, false);
        if (inflate != null) {
            PlaidWebview plaidWebview = (PlaidWebview) inflate;
            this.f23397a = new wd(plaidWebview, plaidWebview);
            this.f23405i = registerForActivityResult(new of((ec) this.f23399c.getValue()), new f0(this));
            wd wdVar = null;
            y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new b(this, (kotlin.coroutines.d<? super b>) null), 3, (Object) null);
            wd wdVar2 = this.f23397a;
            if (wdVar2 == null) {
                wdVar2 = null;
            }
            PlaidWebview plaidWebview2 = wdVar2.f23537b;
            vg vgVar = this.f23398b;
            if (vgVar == null) {
                vgVar = null;
            }
            androidx.activity.result.c<String> cVar = this.f23404h;
            androidx.activity.result.c<Unit> cVar2 = this.f23405i;
            if (cVar2 == null) {
                cVar2 = null;
            }
            plaidWebview2.getClass();
            plaidWebview2.setListener(vgVar);
            if (Build.VERSION.SDK_INT >= 24) {
                webViewClient = new vd(vgVar);
            } else {
                webViewClient = new eb(vgVar);
            }
            plaidWebview2.setWebViewClient(webViewClient);
            plaidWebview2.setWebChromeClient(new qb(cVar, cVar2, vgVar, this));
            plaidWebview2.getSettings().setJavaScriptEnabled(true);
            plaidWebview2.getSettings().setDomStorageEnabled(true);
            plaidWebview2.getSettings().setCacheMode(2);
            plaidWebview2.getSettings().setMediaPlaybackRequiresUserGesture(false);
            y1 unused2 = k.d(w.a(this), (CoroutineContext) null, (o0) null, new c(this, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
            wd wdVar3 = this.f23397a;
            if (wdVar3 != null) {
                wdVar = wdVar3;
            }
            return wdVar.f23536a;
        }
        throw new NullPointerException("rootView");
    }

    public void onDestroyView() {
        if (!this.f23400d.getAndSet(true)) {
            wd wdVar = this.f23397a;
            if (wdVar == null) {
                wdVar = null;
            }
            wdVar.f23537b.destroy();
        }
        super.onDestroyView();
    }

    public static final void a(ug ugVar, List list) {
        vg vgVar = ugVar.f23398b;
        if (vgVar == null) {
            vgVar = null;
        }
        vgVar.a((Collection<? extends Uri>) list);
    }

    public static final void a(ug ugVar, Uri uri) {
        vg vgVar = ugVar.f23398b;
        if (vgVar == null) {
            vgVar = null;
        }
        vgVar.a((Collection<? extends Uri>) q.e(uri));
    }

    public boolean a() {
        return androidx.core.content.l.b(requireContext(), "android.permission.CAMERA") == 0;
    }

    public void a(@NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02) {
        this.f23401e = function0;
        this.f23402f = function02;
        this.f23403g.a("android.permission.CAMERA");
    }
}
