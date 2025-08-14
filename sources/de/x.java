package de;

import ae.n0;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.exoplayer2.C;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.pokerstars.casinog.fragments.a0;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.casinog.views.ScalableTabLayout;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfLobbyServiceExt;
import com.pokerstars.mf.MfStarsCRM;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.k2;

public final class x extends h {
    private static int A0 = -1;
    private static boolean B0;
    /* access modifiers changed from: private */
    public static int C0;
    /* access modifiers changed from: private */
    @NotNull
    public static WeakReference<x> D0 = new WeakReference<>((Object) null);
    @NotNull

    /* renamed from: z0  reason: collision with root package name */
    public static final b f25131z0 = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: r0  reason: collision with root package name */
    public n0 f25132r0;
    @NotNull

    /* renamed from: s0  reason: collision with root package name */
    private pe.a f25133s0 = new pe.a();
    @NotNull

    /* renamed from: t0  reason: collision with root package name */
    private ArrayList<pe.b> f25134t0 = new ArrayList<>();

    /* renamed from: u0  reason: collision with root package name */
    private float f25135u0 = 14.0f;

    /* renamed from: v0  reason: collision with root package name */
    private float f25136v0 = 11.0f;
    /* access modifiers changed from: private */

    /* renamed from: w0  reason: collision with root package name */
    public boolean f25137w0;

    /* renamed from: x0  reason: collision with root package name */
    private boolean f25138x0;
    @NotNull

    /* renamed from: y0  reason: collision with root package name */
    private final e f25139y0 = new e(this);

    public static abstract class a implements AppBarLayout.OnOffsetChangedListener {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final C0358a f25140a = new C0358a((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static b f25141b = b.EXPANDED;

        /* renamed from: de.x$a$a  reason: collision with other inner class name */
        public static final class C0358a {
            private C0358a() {
            }

            public /* synthetic */ C0358a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public enum b {
            EXPANDED,
            COLLAPSED
        }

        public abstract void a(@NotNull AppBarLayout appBarLayout, @NotNull b bVar);

        public void onOffsetChanged(@NotNull AppBarLayout appBarLayout, int i10) {
            b bVar;
            b bVar2;
            if (i10 == 0 && f25141b != (bVar2 = b.EXPANDED)) {
                a(appBarLayout, bVar2);
                f25141b = bVar2;
            } else if (Math.abs(i10) >= appBarLayout.getTotalScrollRange() && f25141b != (bVar = b.COLLAPSED)) {
                a(appBarLayout, bVar);
                f25141b = bVar;
            }
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final x a() {
            return new x();
        }

        public final x b() {
            return (x) x.D0.get();
        }
    }

    public static final class c extends FragmentStateAdapter {
        @NotNull

        /* renamed from: o  reason: collision with root package name */
        private ArrayList<pe.b> f25142o;
        @NotNull

        /* renamed from: p  reason: collision with root package name */
        private final String f25143p = "sn.lobby-bar-";
        @NotNull

        /* renamed from: q  reason: collision with root package name */
        private final ArrayList<q> f25144q = new ArrayList<>();

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f25145l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ int f25146m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String str, int i10) {
                super(0);
                this.f25145l = str;
                this.f25146m = i10;
            }

            @NotNull
            public final String invoke() {
                String str = this.f25145l;
                int i10 = this.f25146m;
                return "Create fragment for category: " + str + " at position: " + i10;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f25147l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f25148m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(String str, String str2) {
                super(0);
                this.f25147l = str;
                this.f25148m = str2;
            }

            @NotNull
            public final String invoke() {
                String str = this.f25147l;
                String str2 = this.f25148m;
                return "CasinoCategoryFragment show categoryId=" + str + "  tags= " + str2;
            }
        }

        public c(@NotNull Fragment fragment, @NotNull ArrayList<pe.b> arrayList) {
            super(fragment);
            this.f25142o = arrayList;
        }

        private final long a0(pe.b bVar) {
            return (long) (bVar.b().hashCode() + bVar.a().hashCode());
        }

        public boolean F(long j10) {
            boolean z10 = false;
            for (pe.b a02 : this.f25142o) {
                if (a0(a02) == j10) {
                    z10 = true;
                }
            }
            return z10;
        }

        @NotNull
        public Fragment G(int i10) {
            le.e eVar;
            boolean z10;
            boolean z11;
            String str;
            Fragment fragment;
            boolean z12;
            boolean z13;
            boolean z14;
            int i11 = i10;
            String a10 = this.f25142o.get(i11).a();
            a3 a3Var = a3.f30956a;
            com.pokerstars.mf.f fVar = com.pokerstars.mf.f.LOBBIES;
            a3.v(a3Var, a3Var, fVar, com.pokerstars.mf.e.SUCCESS, (com.pokerstars.mf.f[]) null, new a(a10, i11), 4, (Object) null);
            String X0 = MfLobbyService.n1().X0("live_casino_tile_design");
            if (X0 == null) {
                X0 = "";
            }
            if (Intrinsics.a(a10, "live_dealer")) {
                eVar = le.e.Companion.a(X0);
            } else {
                eVar = le.e.DEFAULT;
            }
            le.e eVar2 = eVar;
            String b10 = this.f25142o.get(i11).b();
            if (this.f25142o.get(i11).c().length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                str = this.f25142o.get(i11).c();
            } else {
                if (a10.length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    str = this.f25143p + a10;
                } else {
                    str = "sn.casino.lobbybar";
                }
            }
            String str2 = str;
            if (i11 == 0) {
                if (b10.length() == 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    if (a10.length() == 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        fragment = a0.f24935z0.c(str2);
                        this.f25144q.add(i11, fragment);
                        return fragment;
                    }
                }
            }
            String str3 = str2;
            a3.f(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(a10, b10), 6, (Object) null);
            if (b10.length() == 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                fragment = a0.a.c(a0.f23828h0, a10, "", true, str3, eVar2, false, 32, (Object) null);
            } else {
                fragment = a0.a.d(a0.f23828h0, a10, r.f(b10), true, str3, eVar2, false, 32, (Object) null);
            }
            this.f25144q.add(i11, fragment);
            return fragment;
        }

        @NotNull
        public final String Y(int i10) {
            if (i10 < this.f25142o.size()) {
                return this.f25142o.get(i10).a();
            }
            return "";
        }

        public final int Z(@NotNull String str) {
            boolean z10;
            int i10 = 0;
            if (str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return 0;
            }
            for (T next : this.f25142o) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                if (Intrinsics.a(((pe.b) next).a(), str)) {
                    return i10;
                }
                i10 = i11;
            }
            return -1;
        }

        public final void b0(int i10) {
            int i11 = 0;
            for (T next : this.f25144q) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.t();
                }
                q qVar = (q) next;
                if (i11 == i10) {
                    qVar.onFragmentFocusChanged(true);
                } else {
                    qVar.onFragmentFocusChanged(false);
                }
                i11 = i12;
            }
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final void c0(@NotNull ArrayList<pe.b> arrayList) {
            this.f25142o = arrayList;
            notifyDataSetChanged();
        }

        public int getItemCount() {
            return this.f25142o.size();
        }

        public long getItemId(int i10) {
            return a0(this.f25142o.get(i10));
        }
    }

    public static final class d implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f25149a;

        d(x xVar) {
            this.f25149a = xVar;
        }

        public boolean onPreDraw() {
            MfWebView mfWebView;
            MfWebView mfWebView2;
            ViewTreeObserver viewTreeObserver;
            n0 M1 = this.f25149a.f25132r0;
            if (!(M1 == null || (mfWebView2 = M1.f19891d) == null || (viewTreeObserver = mfWebView2.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            n0 M12 = this.f25149a.f25132r0;
            if (M12 == null || (mfWebView = M12.f19891d) == null) {
                return false;
            }
            mfWebView.getLayoutParams().height = -2;
            mfWebView.requestLayout();
            return false;
        }
    }

    public static final class e extends a {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ x f25150c;

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f25151a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    de.x$a$b[] r0 = de.x.a.b.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    de.x$a$b r1 = de.x.a.b.COLLAPSED     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    de.x$a$b r1 = de.x.a.b.EXPANDED     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f25151a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: de.x.e.a.<clinit>():void");
            }
        }

        e(x xVar) {
            this.f25150c = xVar;
        }

        public void a(@NotNull AppBarLayout appBarLayout, @NotNull a.b bVar) {
            boolean z10;
            MfWebView mfWebView;
            n0 M1 = this.f25150c.f25132r0;
            if (M1 == null || (mfWebView = M1.f19891d) == null || mfWebView.getVisibility() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (x.C0 != 0 && z10) {
                int i10 = a.f25151a[bVar.ordinal()];
                if (i10 == 1) {
                    this.f25150c.m2(false);
                    this.f25150c.b2(true);
                } else if (i10 == 2) {
                    this.f25150c.m2(true);
                    x.c2(this.f25150c, false, 1, (Object) null);
                }
            }
        }
    }

    public static final class f extends ViewPager2.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f25152a;

        f(x xVar) {
            this.f25152a = xVar;
        }

        public void onPageSelected(int i10) {
            boolean z10;
            super.onPageSelected(i10);
            n0 M1 = this.f25152a.f25132r0;
            if (M1 != null) {
                x xVar = this.f25152a;
                ViewPager2 viewPager2 = M1.f19892e;
                if (i10 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                viewPager2.setUserInputEnabled(z10);
                c cVar = (c) M1.f19892e.getAdapter();
                if (cVar != null) {
                    cVar.b0(i10);
                    if (xVar.f25137w0) {
                        sd.c cVar2 = sd.c.f28159a;
                        String Y = cVar.Y(i10);
                        if (r.E(Y)) {
                            Y = "my_casino";
                        }
                        cVar2.q(Y);
                    } else {
                        xVar.f25137w0 = true;
                    }
                }
            }
            this.f25152a.g2(i10);
        }
    }

    public static final class g extends TypeToken<ArrayList<pe.b>> {
        g() {
        }
    }

    public static final class i implements MfWebView.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f25155a;

        i(x xVar) {
            this.f25155a = xVar;
        }

        public void a() {
            n0 M1 = this.f25155a.f25132r0;
            MfWebView mfWebView = M1 != null ? M1.f19891d : null;
            if (mfWebView != null) {
                mfWebView.setVisibility(8);
            }
        }
    }

    public static final class j implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f25156a;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f25157l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "Mf - Zone not resolved";
            }
        }

        j(x xVar) {
            this.f25156a = xVar;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            MfWebView mfWebView;
            if (error != null) {
                return;
            }
            if (obj2 instanceof String) {
                n0 M1 = this.f25156a.f25132r0;
                if (M1 == null || (mfWebView = M1.f19891d) == null) {
                    str = null;
                } else {
                    str = mfWebView.getUrl();
                }
                if (!Intrinsics.a(obj2, str)) {
                    this.f25156a.U1((String) obj2);
                    return;
                }
                return;
            }
            a3.k(a3.f30956a, this, com.pokerstars.mf.f.LOBBIES, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a.f25157l, 6, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void U1(String str) {
        ViewTreeObserver viewTreeObserver;
        MfWebView mfWebView;
        MfWebView mfWebView2;
        n0 n0Var = this.f25132r0;
        if (n0Var == null || (mfWebView2 = n0Var.f19891d) == null) {
            viewTreeObserver = null;
        } else {
            viewTreeObserver = mfWebView2.getViewTreeObserver();
        }
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnPreDrawListener(new d(this));
        }
        n0 n0Var2 = this.f25132r0;
        if (n0Var2 != null && (mfWebView = n0Var2.f19891d) != null) {
            mfWebView.loadUrl(str);
        }
    }

    private final void V1() {
        AppBarLayout appBarLayout;
        n0 n0Var = this.f25132r0;
        if (!(n0Var == null || (appBarLayout = n0Var.f19889b) == null)) {
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.f25139y0);
        }
        this.f25138x0 = true;
    }

    private final void W1() {
        AppBarLayout appBarLayout;
        n0 n0Var = this.f25132r0;
        if (!(n0Var == null || (appBarLayout = n0Var.f19889b) == null)) {
            appBarLayout.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.f25139y0);
        }
        this.f25138x0 = false;
    }

    /* access modifiers changed from: private */
    public final void X1() {
        if (!B0) {
            B0 = true;
            f0.M.postDelayed(new v(this), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }

    /* access modifiers changed from: private */
    public static final void Y1(x xVar) {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{0, com.plaid.internal.f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_SEARCH_VALUE, 0});
        ofInt.setDuration(800);
        ofInt.addUpdateListener(new w(xVar));
        ofInt.start();
    }

    /* access modifiers changed from: private */
    public static final void Z1(x xVar, ValueAnimator valueAnimator) {
        ScalableTabLayout scalableTabLayout;
        n0 n0Var = xVar.f25132r0;
        if (n0Var != null && (scalableTabLayout = n0Var.f19894g) != null) {
            scalableTabLayout.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* access modifiers changed from: private */
    public final void b2(boolean z10) {
        ViewGroup.LayoutParams layoutParams;
        ScalableTabLayout scalableTabLayout;
        ViewGroup.LayoutParams layoutParams2;
        int i10;
        ViewGroup.LayoutParams layoutParams3;
        Toolbar toolbar;
        MfWebView mfWebView;
        Toolbar toolbar2;
        Toolbar toolbar3;
        int i11;
        Toolbar toolbar4;
        ScalableTabLayout scalableTabLayout2;
        Toolbar toolbar5;
        n0 n0Var = this.f25132r0;
        if (!(n0Var == null || (toolbar5 = n0Var.f19895h) == null)) {
            toolbar5.measure(1, 1);
        }
        n0 n0Var2 = this.f25132r0;
        MfWebView mfWebView2 = null;
        if (n0Var2 == null || (scalableTabLayout2 = n0Var2.f19894g) == null) {
            layoutParams = null;
        } else {
            layoutParams = scalableTabLayout2.getLayoutParams();
        }
        int i12 = 0;
        if (A0 <= 0) {
            n0 n0Var3 = this.f25132r0;
            if (n0Var3 == null || (toolbar4 = n0Var3.f19895h) == null) {
                i11 = 0;
            } else {
                i11 = toolbar4.getMeasuredHeight();
            }
            A0 = i11;
        }
        int i13 = A0;
        if (z10) {
            i13 /= 2;
        }
        if (layoutParams != null) {
            layoutParams.height = i13;
        }
        n0 n0Var4 = this.f25132r0;
        if (n0Var4 != null) {
            scalableTabLayout = n0Var4.f19894g;
        } else {
            scalableTabLayout = null;
        }
        if (scalableTabLayout != null) {
            scalableTabLayout.setLayoutParams(layoutParams);
        }
        n0 n0Var5 = this.f25132r0;
        if (n0Var5 == null || (toolbar3 = n0Var5.f19895h) == null) {
            layoutParams2 = null;
        } else {
            layoutParams2 = toolbar3.getLayoutParams();
        }
        int[] iArr = new int[2];
        if (layoutParams2 != null) {
            i10 = layoutParams2.height;
        } else {
            i10 = 0;
        }
        iArr[0] = i10;
        iArr[1] = i13;
        ValueAnimator ofInt = ValueAnimator.ofInt(iArr);
        if (z10) {
            ofInt.setDuration(250);
            ofInt.addUpdateListener(new s(layoutParams2, this));
            ofInt.start();
        } else {
            if (layoutParams2 != null) {
                layoutParams2.height = i13;
            }
            n0 n0Var6 = this.f25132r0;
            if (n0Var6 != null) {
                toolbar2 = n0Var6.f19895h;
            } else {
                toolbar2 = null;
            }
            if (toolbar2 != null) {
                toolbar2.setLayoutParams(layoutParams2);
            }
        }
        n0 n0Var7 = this.f25132r0;
        if (n0Var7 == null || (mfWebView = n0Var7.f19891d) == null) {
            layoutParams3 = null;
        } else {
            layoutParams3 = mfWebView.getLayoutParams();
        }
        CollapsingToolbarLayout.LayoutParams layoutParams4 = (CollapsingToolbarLayout.LayoutParams) layoutParams3;
        if (layoutParams4 != null) {
            n0 n0Var8 = this.f25132r0;
            if (!(n0Var8 == null || (toolbar = n0Var8.f19895h) == null)) {
                i12 = toolbar.getMeasuredHeight();
            }
            layoutParams4.bottomMargin = i12;
        }
        n0 n0Var9 = this.f25132r0;
        if (n0Var9 != null) {
            mfWebView2 = n0Var9.f19891d;
        }
        if (mfWebView2 != null) {
            mfWebView2.setLayoutParams(layoutParams4);
        }
    }

    static /* synthetic */ void c2(x xVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        xVar.b2(z10);
    }

    /* access modifiers changed from: private */
    public static final void d2(ViewGroup.LayoutParams layoutParams, x xVar, ValueAnimator valueAnimator) {
        Toolbar toolbar;
        if (layoutParams != null) {
            layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        }
        n0 n0Var = xVar.f25132r0;
        if (n0Var != null) {
            toolbar = n0Var.f19895h;
        } else {
            toolbar = null;
        }
        if (toolbar != null) {
            toolbar.setLayoutParams(layoutParams);
        }
    }

    @NotNull
    public static final x e2() {
        return f25131z0.a();
    }

    /* access modifiers changed from: private */
    public final void g2(int i10) {
        ScalableTabLayout scalableTabLayout;
        int tabCount;
        View view;
        boolean z10;
        n0 n0Var = this.f25132r0;
        if (n0Var != null && (scalableTabLayout = n0Var.f19894g) != null && (tabCount = scalableTabLayout.getTabCount()) >= 0) {
            int i11 = 0;
            while (true) {
                TabLayout.Tab tabAt = scalableTabLayout.getTabAt(i11);
                if (tabAt != null) {
                    view = tabAt.getCustomView();
                } else {
                    view = null;
                }
                if (i11 == i10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                j2(view, (String) null, (Drawable) null, z10);
                if (i11 != tabCount) {
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    private final void h2(pe.a aVar) {
        MfWebView mfWebView;
        String str;
        int i10;
        int i11;
        MfWebView mfWebView2;
        MfWebView mfWebView3;
        MfWebView mfWebView4;
        WebSettings settings;
        boolean b10 = ag.g.b(aVar.c(), true);
        JsonObject L = w1.L(y7.e().h(aVar.b()));
        u uVar = new u(this);
        n0 n0Var = this.f25132r0;
        if (n0Var != null && (mfWebView = n0Var.f19891d) != null) {
            mfWebView.setWebViewClient(new h(this, uVar, i0()));
            mfWebView.setWebViewCrashListener(new i(this));
            mfWebView.setWebChromeClient(new WebChromeClient());
            mfWebView.getSettings().setJavaScriptEnabled(true);
            WebSettings settings2 = mfWebView.getSettings();
            n0 n0Var2 = this.f25132r0;
            MfWebView mfWebView5 = null;
            if (n0Var2 == null || (mfWebView4 = n0Var2.f19891d) == null || (settings = mfWebView4.getSettings()) == null) {
                str = null;
            } else {
                str = settings.getUserAgentString();
            }
            if (str == null) {
                str = "";
            }
            settings2.setUserAgentString(str + " (PSMobile3) (PSWebCashierEmbedded)");
            mfWebView.measure(1, 1);
            n0 n0Var3 = this.f25132r0;
            int i12 = 0;
            if (n0Var3 == null || (mfWebView3 = n0Var3.f19891d) == null) {
                i10 = 0;
            } else {
                i10 = mfWebView3.getMeasuredWidth();
            }
            int G = g0.G(i10);
            n0 n0Var4 = this.f25132r0;
            if (n0Var4 == null || (mfWebView2 = n0Var4.f19891d) == null) {
                i11 = 0;
            } else {
                i11 = mfWebView2.getMeasuredHeight();
            }
            MfStarsCRM.o().C(aVar.a().a(), new Point(G, g0.G(i11)), new j(this));
            if (!b10) {
                i12 = 8;
            }
            mfWebView.setVisibility(i12);
            n0 n0Var5 = this.f25132r0;
            if (n0Var5 != null) {
                mfWebView5 = n0Var5.f19891d;
            }
            com.pokerstars.casinog.views.d.h(mfWebView5, L);
        }
    }

    /* access modifiers changed from: private */
    public static final void i2(x xVar, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i13 > 0) {
            C0 = i13;
        }
        if (i13 > 0 && !xVar.f25138x0) {
            xVar.V1();
        } else if (i13 == 0 && xVar.f25138x0) {
            xVar.b2(false);
            xVar.m2(true);
            xVar.W1();
        }
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void j2(android.view.View r3, java.lang.String r4, android.graphics.drawable.Drawable r5, boolean r6) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L_0x000c
            int r1 = ld.m1.tab_label
            android.view.View r1 = r3.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            goto L_0x000d
        L_0x000c:
            r1 = r0
        L_0x000d:
            if (r3 == 0) goto L_0x0018
            int r0 = ld.m1.tab_icon
            android.view.View r3 = r3.findViewById(r0)
            r0 = r3
            android.widget.ImageView r0 = (android.widget.ImageView) r0
        L_0x0018:
            android.content.Context r3 = r2.requireContext()
            if (r6 == 0) goto L_0x0021
            int r6 = ld.j1.colorAccentTheme
            goto L_0x0023
        L_0x0021:
            int r6 = ld.j1.drawableBackground
        L_0x0023:
            int r3 = androidx.core.content.a.getColor(r3, r6)
            if (r1 == 0) goto L_0x0031
            if (r4 == 0) goto L_0x002e
            r1.setText(r4)
        L_0x002e:
            r1.setTextColor(r3)
        L_0x0031:
            if (r0 == 0) goto L_0x003b
            if (r5 == 0) goto L_0x0038
            r0.setImageDrawable(r5)
        L_0x0038:
            r0.setColorFilter(r3)
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: de.x.j2(android.view.View, java.lang.String, android.graphics.drawable.Drawable, boolean):void");
    }

    private final void k2(ArrayList<pe.b> arrayList) {
        RecyclerView.h hVar;
        RecyclerView.h hVar2;
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        ViewPager2 viewPager23;
        ArrayList arrayList2 = new ArrayList();
        for (pe.b bVar : arrayList) {
            if (ag.g.b(bVar.g(), false)) {
                arrayList2.add(bVar);
            }
        }
        n0 n0Var = this.f25132r0;
        if (n0Var == null || (viewPager23 = n0Var.f19892e) == null) {
            hVar = null;
        } else {
            hVar = viewPager23.getAdapter();
        }
        if (hVar == null) {
            n0 n0Var2 = this.f25132r0;
            if (n0Var2 != null) {
                viewPager22 = n0Var2.f19892e;
            } else {
                viewPager22 = null;
            }
            if (viewPager22 != null) {
                viewPager22.setAdapter(new c(this, arrayList2));
            }
        } else {
            n0 n0Var3 = this.f25132r0;
            if (n0Var3 == null || (viewPager2 = n0Var3.f19892e) == null) {
                hVar2 = null;
            } else {
                hVar2 = viewPager2.getAdapter();
            }
            ((c) hVar2).c0(arrayList2);
        }
        n0 n0Var4 = this.f25132r0;
        if (n0Var4 != null) {
            n0Var4.f19892e.setOffscreenPageLimit(arrayList2.size() + 1);
            new TabLayoutMediator(n0Var4.f19894g, n0Var4.f19892e, new t(arrayList2, this, n0Var4)).attach();
        }
        c2(this, false, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void l2(ArrayList arrayList, x xVar, n0 n0Var, TabLayout.Tab tab, int i10) {
        boolean z10;
        if (i10 < arrayList.size()) {
            View inflate = xVar.getLayoutInflater().inflate(o1.fragment_lobby_bar_tab, (ViewGroup) null);
            Drawable h10 = g0.f28667a.h(((pe.b) arrayList.get(i10)).d());
            JsonObject L = w1.L(y7.e().h(((pe.b) arrayList.get(i10)).e()));
            String f10 = ((pe.b) arrayList.get(i10)).f();
            if (i10 == n0Var.f19892e.getCurrentItem()) {
                z10 = true;
            } else {
                z10 = false;
            }
            xVar.j2(inflate, f10, h10, z10);
            com.pokerstars.casinog.views.d.K(inflate, L);
            tab.setCustomView(inflate);
        }
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [android.view.View] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m2(boolean r9) {
        /*
            r8 = this;
            ae.n0 r0 = r8.f25132r0
            if (r0 == 0) goto L_0x0052
            com.pokerstars.casinog.views.ScalableTabLayout r0 = r0.f19894g
            if (r0 == 0) goto L_0x0052
            int r1 = r0.getTabCount()
            if (r1 < 0) goto L_0x0052
            r2 = 0
            r3 = 0
        L_0x0010:
            com.google.android.material.tabs.TabLayout$Tab r4 = r0.getTabAt(r3)
            r5 = 0
            if (r4 == 0) goto L_0x001c
            android.view.View r4 = r4.getCustomView()
            goto L_0x001d
        L_0x001c:
            r4 = r5
        L_0x001d:
            if (r4 == 0) goto L_0x0028
            int r6 = ld.m1.tab_icon
            android.view.View r6 = r4.findViewById(r6)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            goto L_0x0029
        L_0x0028:
            r6 = r5
        L_0x0029:
            if (r6 != 0) goto L_0x002c
            goto L_0x0035
        L_0x002c:
            if (r9 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = 8
        L_0x0032:
            r6.setVisibility(r7)
        L_0x0035:
            if (r4 == 0) goto L_0x0040
            int r5 = ld.m1.tab_label
            android.view.View r4 = r4.findViewById(r5)
            r5 = r4
            android.widget.TextView r5 = (android.widget.TextView) r5
        L_0x0040:
            if (r5 != 0) goto L_0x0043
            goto L_0x004d
        L_0x0043:
            if (r9 == 0) goto L_0x0048
            float r4 = r8.f25136v0
            goto L_0x004a
        L_0x0048:
            float r4 = r8.f25135u0
        L_0x004a:
            r5.setTextSize(r4)
        L_0x004d:
            if (r3 == r1) goto L_0x0052
            int r3 = r3 + 1
            goto L_0x0010
        L_0x0052:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: de.x.m2(boolean):void");
    }

    public static final x n2() {
        return f25131z0.b();
    }

    public boolean C1() {
        return false;
    }

    @NotNull
    public final String a2() {
        int i10;
        RecyclerView.h hVar;
        String Y;
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        n0 n0Var = this.f25132r0;
        if (n0Var == null || (viewPager22 = n0Var.f19892e) == null) {
            i10 = 0;
        } else {
            i10 = viewPager22.getCurrentItem();
        }
        n0 n0Var2 = this.f25132r0;
        if (n0Var2 == null || (viewPager2 = n0Var2.f19892e) == null) {
            hVar = null;
        } else {
            hVar = viewPager2.getAdapter();
        }
        c cVar = (c) hVar;
        if (cVar == null || (Y = cVar.Y(i10)) == null) {
            return "";
        }
        return Y;
    }

    public final boolean f2(@NotNull String str) {
        c cVar;
        Integer num;
        n0 n0Var = this.f25132r0;
        if (n0Var != null) {
            RecyclerView.h adapter = n0Var.f19892e.getAdapter();
            if (adapter instanceof c) {
                cVar = (c) adapter;
            } else {
                cVar = null;
            }
            if (cVar != null) {
                num = Integer.valueOf(cVar.Z(str));
            } else {
                num = null;
            }
            if (num == null || num.intValue() == -1) {
                we.h.x("CatID is invalid or the category is not present : " + str, i0(), (String) null, 4, (Object) null);
                return false;
            }
            num.intValue();
            n0Var.f19892e.j(num.intValue(), true);
        }
        return true;
    }

    @NotNull
    public String i0() {
        return "sn.casino.lobbybar";
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String o1() {
        return "lobbybar-menu";
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h2(this.f25133s0);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        n0 c10 = n0.c(layoutInflater, viewGroup, false);
        this.f25132r0 = c10;
        if (c10 != null) {
            return c10.b();
        }
        return null;
    }

    public void onDestroyView() {
        MfWebView mfWebView;
        n0 n0Var = this.f25132r0;
        if (!(n0Var == null || (mfWebView = n0Var.f19891d) == null)) {
            mfWebView.stopLoading();
        }
        this.f25132r0 = null;
        D0 = new WeakReference<>((Object) null);
        this.f25137w0 = false;
        super.onDestroyView();
    }

    public void onResume() {
        int i10;
        MfWebView mfWebView;
        super.onResume();
        if (k1.LOAD_LOBBIES_WHEN_PRESENTED.on()) {
            MfLobbyServiceExt mfLobbyServiceExt = MfLobbyServiceExt.f30774a;
            if (!mfLobbyServiceExt.i(n1())) {
                mfLobbyServiceExt.k(n1());
                y1(true);
            }
        }
        n0 n0Var = this.f25132r0;
        if (n0Var == null || (mfWebView = n0Var.f19891d) == null) {
            i10 = 0;
        } else {
            i10 = mfWebView.getHeight();
        }
        if (i10 == 0) {
            W1();
            m2(true);
            b2(false);
            h2(this.f25133s0);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        ViewPager2 viewPager2;
        super.onViewCreated(view, bundle);
        D0 = new WeakReference<>(this);
        n0 n0Var = this.f25132r0;
        if (n0Var != null && (viewPager2 = n0Var.f19892e) != null) {
            viewPager2.setSaveEnabled(false);
            viewPager2.g(new f(this));
        }
    }

    /* access modifiers changed from: protected */
    public boolean r1() {
        return MfLobbyServiceExt.f30774a.i(n1());
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"MissingSuperCall"})
    public void y1(boolean z10) {
        if (p1().size() > 1 && !o8.v()) {
            Type type = new g().getType();
            this.f25133s0 = (pe.a) new Gson().fromJson(p1().get(0), pe.a.class);
            this.f25134t0 = (ArrayList) new Gson().fromJson((JsonElement) w1.n(p1().get(1), "navigation_items"), type);
            h2(this.f25133s0);
            if (k1.LOAD_LOBBIES_WHEN_PRESENTED.off() || MfLobbyServiceExt.f30774a.i(n1())) {
                k2(this.f25134t0);
                c2(this, false, 1, (Object) null);
            }
        }
    }

    public static final class h extends com.pokerstars.casinog.views.c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ x f25153d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View.OnLayoutChangeListener f25154e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(x xVar, View.OnLayoutChangeListener onLayoutChangeListener, String str) {
            super(str);
            this.f25153d = xVar;
            this.f25154e = onLayoutChangeListener;
        }

        public void onPageFinished(WebView webView, String str) {
            MfWebView mfWebView;
            try {
                this.f25153d.X1();
                n0 M1 = this.f25153d.f25132r0;
                if (!(M1 == null || (mfWebView = M1.f19891d) == null)) {
                    mfWebView.addOnLayoutChangeListener(this.f25154e);
                }
                super.onPageFinished(webView, str);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "CasinoLobbyBarFragment.onPageFinished()");
            }
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            MfWebView mfWebView;
            try {
                n0 M1 = this.f25153d.f25132r0;
                if (!(M1 == null || (mfWebView = M1.f19891d) == null)) {
                    mfWebView.removeOnLayoutChangeListener(this.f25154e);
                }
                super.onPageStarted(webView, str, bitmap);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "CasinoLobbyBarFragment.onPageStarted()");
            }
        }

        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return k2.f28709a.b(webView, webResourceRequest != null ? webResourceRequest.getUrl() : null, this.f25153d) || super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return k2.f28709a.b(webView, UrlUtils.safeParseUri("WebUtils.shouldOverrideUrlLoading()", str), this.f25153d) || super.shouldOverrideUrlLoading(webView, str);
        }
    }
}
