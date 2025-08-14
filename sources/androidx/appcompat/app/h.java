package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.b;
import androidx.appcompat.view.b;
import androidx.appcompat.view.f;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.h1;
import androidx.appcompat.widget.i2;
import androidx.appcompat.widget.t2;
import androidx.appcompat.widget.u2;
import androidx.core.content.res.h;
import androidx.core.view.f;
import androidx.core.view.h0;
import androidx.core.view.n0;
import androidx.core.view.p2;
import androidx.core.view.q2;
import androidx.core.view.r2;
import androidx.core.view.x2;
import androidx.lifecycle.m;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.material.internal.ViewUtils;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

class h extends g implements g.a, LayoutInflater.Factory2 {

    /* renamed from: u0  reason: collision with root package name */
    private static final androidx.collection.g<String, Integer> f586u0 = new androidx.collection.g<>();

    /* renamed from: v0  reason: collision with root package name */
    private static final boolean f587v0 = false;

    /* renamed from: w0  reason: collision with root package name */
    private static final int[] f588w0 = {16842836};

    /* renamed from: x0  reason: collision with root package name */
    private static final boolean f589x0 = (!"robolectric".equals(Build.FINGERPRINT));

    /* renamed from: y0  reason: collision with root package name */
    private static final boolean f590y0 = true;
    private boolean A;
    private boolean B;
    ViewGroup C;
    private TextView D;
    private View E;
    private boolean F;
    private boolean G;
    boolean H;
    boolean I;
    boolean K;
    boolean L;
    boolean O;
    private boolean P;
    private u[] Q;
    private u R;
    private boolean S;
    private boolean T;
    private boolean X;
    boolean Y;
    private Configuration Z;

    /* renamed from: a0  reason: collision with root package name */
    private int f591a0;

    /* renamed from: f0  reason: collision with root package name */
    private int f592f0;

    /* renamed from: g0  reason: collision with root package name */
    private int f593g0;

    /* renamed from: h0  reason: collision with root package name */
    private boolean f594h0;

    /* renamed from: i0  reason: collision with root package name */
    private q f595i0;

    /* renamed from: j0  reason: collision with root package name */
    private q f596j0;

    /* renamed from: k  reason: collision with root package name */
    final Object f597k;

    /* renamed from: k0  reason: collision with root package name */
    boolean f598k0;

    /* renamed from: l  reason: collision with root package name */
    final Context f599l;

    /* renamed from: l0  reason: collision with root package name */
    int f600l0;

    /* renamed from: m  reason: collision with root package name */
    Window f601m;

    /* renamed from: m0  reason: collision with root package name */
    private final Runnable f602m0;

    /* renamed from: n  reason: collision with root package name */
    private o f603n;

    /* renamed from: n0  reason: collision with root package name */
    private boolean f604n0;

    /* renamed from: o  reason: collision with root package name */
    final e f605o;

    /* renamed from: o0  reason: collision with root package name */
    private Rect f606o0;

    /* renamed from: p  reason: collision with root package name */
    a f607p;

    /* renamed from: p0  reason: collision with root package name */
    private Rect f608p0;

    /* renamed from: q  reason: collision with root package name */
    MenuInflater f609q;

    /* renamed from: q0  reason: collision with root package name */
    private o f610q0;

    /* renamed from: r  reason: collision with root package name */
    private CharSequence f611r;

    /* renamed from: r0  reason: collision with root package name */
    private s f612r0;

    /* renamed from: s  reason: collision with root package name */
    private h1 f613s;

    /* renamed from: s0  reason: collision with root package name */
    private OnBackInvokedDispatcher f614s0;

    /* renamed from: t  reason: collision with root package name */
    private C0015h f615t;

    /* renamed from: t0  reason: collision with root package name */
    private OnBackInvokedCallback f616t0;

    /* renamed from: u  reason: collision with root package name */
    private v f617u;

    /* renamed from: v  reason: collision with root package name */
    androidx.appcompat.view.b f618v;

    /* renamed from: w  reason: collision with root package name */
    ActionBarContextView f619w;

    /* renamed from: x  reason: collision with root package name */
    PopupWindow f620x;

    /* renamed from: y  reason: collision with root package name */
    Runnable f621y;

    /* renamed from: z  reason: collision with root package name */
    p2 f622z;

    class a implements Runnable {
        a() {
        }

        public void run() {
            h hVar = h.this;
            if ((hVar.f600l0 & 1) != 0) {
                hVar.h0(0);
            }
            h hVar2 = h.this;
            if ((hVar2.f600l0 & 4096) != 0) {
                hVar2.h0(108);
            }
            h hVar3 = h.this;
            hVar3.f598k0 = false;
            hVar3.f600l0 = 0;
        }
    }

    class b implements h0 {
        b() {
        }

        public x2 onApplyWindowInsets(View view, x2 x2Var) {
            int l10 = x2Var.l();
            int d12 = h.this.d1(x2Var, (Rect) null);
            if (l10 != d12) {
                x2Var = x2Var.q(x2Var.j(), d12, x2Var.k(), x2Var.i());
            }
            return n0.h0(view, x2Var);
        }
    }

    class c implements ContentFrameLayout.a {
        c() {
        }

        public void a() {
        }

        public void onDetachedFromWindow() {
            h.this.f0();
        }
    }

    class d implements Runnable {

        class a extends r2 {
            a() {
            }

            public void b(View view) {
                h.this.f619w.setAlpha(1.0f);
                h.this.f622z.h((q2) null);
                h.this.f622z = null;
            }

            public void c(View view) {
                h.this.f619w.setVisibility(0);
            }
        }

        d() {
        }

        public void run() {
            h hVar = h.this;
            hVar.f620x.showAtLocation(hVar.f619w, 55, 0, 0);
            h.this.i0();
            if (h.this.T0()) {
                h.this.f619w.setAlpha(0.0f);
                h hVar2 = h.this;
                hVar2.f622z = n0.e(hVar2.f619w).b(1.0f);
                h.this.f622z.h(new a());
                return;
            }
            h.this.f619w.setAlpha(1.0f);
            h.this.f619w.setVisibility(0);
        }
    }

    class e extends r2 {
        e() {
        }

        public void b(View view) {
            h.this.f619w.setAlpha(1.0f);
            h.this.f622z.h((q2) null);
            h.this.f622z = null;
        }

        public void c(View view) {
            h.this.f619w.setVisibility(0);
            if (h.this.f619w.getParent() instanceof View) {
                n0.s0((View) h.this.f619w.getParent());
            }
        }
    }

    private class f implements b.C0014b {
        f() {
        }

        public Context a() {
            return h.this.n0();
        }

        public boolean b() {
            a q10 = h.this.q();
            if (q10 == null || (q10.i() & 4) == 0) {
                return false;
            }
            return true;
        }

        public void c(Drawable drawable, int i10) {
            a q10 = h.this.q();
            if (q10 != null) {
                q10.u(drawable);
                q10.t(i10);
            }
        }

        public Drawable d() {
            i2 u10 = i2.u(a(), (AttributeSet) null, new int[]{c0.a.E});
            Drawable g10 = u10.g(0);
            u10.w();
            return g10;
        }

        public void e(int i10) {
            a q10 = h.this.q();
            if (q10 != null) {
                q10.t(i10);
            }
        }
    }

    interface g {
        boolean a(int i10);

        @Nullable
        View onCreatePanelView(int i10);
    }

    /* renamed from: androidx.appcompat.app.h$h  reason: collision with other inner class name */
    private final class C0015h implements m.a {
        C0015h() {
        }

        public boolean a(@NonNull androidx.appcompat.view.menu.g gVar) {
            Window.Callback u02 = h.this.u0();
            if (u02 == null) {
                return true;
            }
            u02.onMenuOpened(108, gVar);
            return true;
        }

        public void onCloseMenu(@NonNull androidx.appcompat.view.menu.g gVar, boolean z10) {
            h.this.Y(gVar);
        }
    }

    class i implements b.a {

        /* renamed from: a  reason: collision with root package name */
        private b.a f631a;

        class a extends r2 {
            a() {
            }

            public void b(View view) {
                h.this.f619w.setVisibility(8);
                h hVar = h.this;
                PopupWindow popupWindow = hVar.f620x;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (hVar.f619w.getParent() instanceof View) {
                    n0.s0((View) h.this.f619w.getParent());
                }
                h.this.f619w.k();
                h.this.f622z.h((q2) null);
                h hVar2 = h.this;
                hVar2.f622z = null;
                n0.s0(hVar2.C);
            }
        }

        public i(b.a aVar) {
            this.f631a = aVar;
        }

        public void a(androidx.appcompat.view.b bVar) {
            this.f631a.a(bVar);
            h hVar = h.this;
            if (hVar.f620x != null) {
                hVar.f601m.getDecorView().removeCallbacks(h.this.f621y);
            }
            h hVar2 = h.this;
            if (hVar2.f619w != null) {
                hVar2.i0();
                h hVar3 = h.this;
                hVar3.f622z = n0.e(hVar3.f619w).b(0.0f);
                h.this.f622z.h(new a());
            }
            h hVar4 = h.this;
            e eVar = hVar4.f605o;
            if (eVar != null) {
                eVar.onSupportActionModeFinished(hVar4.f618v);
            }
            h hVar5 = h.this;
            hVar5.f618v = null;
            n0.s0(hVar5.C);
            h.this.b1();
        }

        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f631a.b(bVar, menu);
        }

        public boolean c(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f631a.c(bVar, menuItem);
        }

        public boolean d(androidx.appcompat.view.b bVar, Menu menu) {
            n0.s0(h.this.C);
            return this.f631a.d(bVar, menu);
        }
    }

    @RequiresApi
    static class j {
        static Context a(@NonNull Context context, @NonNull Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            int i10 = configuration.densityDpi;
            int i11 = configuration2.densityDpi;
            if (i10 != i11) {
                configuration3.densityDpi = i11;
            }
        }

        static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    @RequiresApi
    static class k {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    @RequiresApi
    static class l {
        static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList a10 = configuration.getLocales();
            LocaleList a11 = configuration2.getLocales();
            if (!a10.equals(a11)) {
                configuration3.setLocales(a11);
                configuration3.locale = configuration2.locale;
            }
        }

        static androidx.core.os.k b(Configuration configuration) {
            return androidx.core.os.k.c(configuration.getLocales().toLanguageTags());
        }

        public static void c(androidx.core.os.k kVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(kVar.i()));
        }

        static void d(Configuration configuration, androidx.core.os.k kVar) {
            configuration.setLocales(LocaleList.forLanguageTags(kVar.i()));
        }
    }

    @RequiresApi
    static class m {
        static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            int i10 = configuration.colorMode & 3;
            int i11 = configuration2.colorMode;
            if (i10 != (i11 & 3)) {
                configuration3.colorMode |= i11 & 3;
            }
            int i12 = configuration.colorMode & 12;
            int i13 = configuration2.colorMode;
            if (i12 != (i13 & 12)) {
                configuration3.colorMode |= i13 & 12;
            }
        }
    }

    @RequiresApi
    static class n {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, h hVar) {
            Objects.requireNonNull(hVar);
            k kVar = new k(hVar);
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(PlaybackException.CUSTOM_ERROR_CODE_BASE, kVar);
            return kVar;
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    private class p extends q {

        /* renamed from: c  reason: collision with root package name */
        private final PowerManager f639c;

        p(@NonNull Context context) {
            super();
            this.f639c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        /* access modifiers changed from: package-private */
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        public int c() {
            return k.a(this.f639c) ? 2 : 1;
        }

        public void d() {
            h.this.S();
        }
    }

    @VisibleForTesting
    abstract class q {

        /* renamed from: a  reason: collision with root package name */
        private BroadcastReceiver f641a;

        class a extends BroadcastReceiver {
            a() {
            }

            public void onReceive(Context context, Intent intent) {
                q.this.d();
            }
        }

        q() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            BroadcastReceiver broadcastReceiver = this.f641a;
            if (broadcastReceiver != null) {
                try {
                    h.this.f599l.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f641a = null;
            }
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public abstract IntentFilter b();

        /* access modifiers changed from: package-private */
        public abstract int c();

        /* access modifiers changed from: package-private */
        public abstract void d();

        /* access modifiers changed from: package-private */
        public void e() {
            a();
            IntentFilter b10 = b();
            if (b10 != null && b10.countActions() != 0) {
                if (this.f641a == null) {
                    this.f641a = new a();
                }
                h.this.f599l.registerReceiver(this.f641a, b10);
            }
        }
    }

    private class r extends q {

        /* renamed from: c  reason: collision with root package name */
        private final x f644c;

        r(@NonNull x xVar) {
            super();
            this.f644c = xVar;
        }

        /* access modifiers changed from: package-private */
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        public int c() {
            return this.f644c.d() ? 2 : 1;
        }

        public void d() {
            h.this.S();
        }
    }

    @RequiresApi
    private static class s {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    private class t extends ContentFrameLayout {
        public t(Context context) {
            super(context);
        }

        private boolean b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (h.this.g0(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
                return true;
            }
            return false;
        }

        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            h.this.a0(0);
            return true;
        }

        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(d0.a.b(getContext(), i10));
        }
    }

    protected static final class u {

        /* renamed from: a  reason: collision with root package name */
        int f647a;

        /* renamed from: b  reason: collision with root package name */
        int f648b;

        /* renamed from: c  reason: collision with root package name */
        int f649c;

        /* renamed from: d  reason: collision with root package name */
        int f650d;

        /* renamed from: e  reason: collision with root package name */
        int f651e;

        /* renamed from: f  reason: collision with root package name */
        int f652f;

        /* renamed from: g  reason: collision with root package name */
        ViewGroup f653g;

        /* renamed from: h  reason: collision with root package name */
        View f654h;

        /* renamed from: i  reason: collision with root package name */
        View f655i;

        /* renamed from: j  reason: collision with root package name */
        androidx.appcompat.view.menu.g f656j;

        /* renamed from: k  reason: collision with root package name */
        androidx.appcompat.view.menu.e f657k;

        /* renamed from: l  reason: collision with root package name */
        Context f658l;

        /* renamed from: m  reason: collision with root package name */
        boolean f659m;

        /* renamed from: n  reason: collision with root package name */
        boolean f660n;

        /* renamed from: o  reason: collision with root package name */
        boolean f661o;

        /* renamed from: p  reason: collision with root package name */
        public boolean f662p;

        /* renamed from: q  reason: collision with root package name */
        boolean f663q = false;

        /* renamed from: r  reason: collision with root package name */
        boolean f664r;

        /* renamed from: s  reason: collision with root package name */
        Bundle f665s;

        u(int i10) {
            this.f647a = i10;
        }

        /* access modifiers changed from: package-private */
        public androidx.appcompat.view.menu.n a(m.a aVar) {
            if (this.f656j == null) {
                return null;
            }
            if (this.f657k == null) {
                androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(this.f658l, c0.g.f8320j);
                this.f657k = eVar;
                eVar.setCallback(aVar);
                this.f656j.addMenuPresenter(this.f657k);
            }
            return this.f657k.b(this.f653g);
        }

        public boolean b() {
            if (this.f654h == null) {
                return false;
            }
            if (this.f655i == null && this.f657k.a().getCount() <= 0) {
                return false;
            }
            return true;
        }

        /* access modifiers changed from: package-private */
        public void c(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.e eVar;
            androidx.appcompat.view.menu.g gVar2 = this.f656j;
            if (gVar != gVar2) {
                if (gVar2 != null) {
                    gVar2.removeMenuPresenter(this.f657k);
                }
                this.f656j = gVar;
                if (gVar != null && (eVar = this.f657k) != null) {
                    gVar.addMenuPresenter(eVar);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(c0.a.f8209a, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                newTheme.applyStyle(i10, true);
            }
            newTheme.resolveAttribute(c0.a.I, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                newTheme.applyStyle(i11, true);
            } else {
                newTheme.applyStyle(c0.i.f8348d, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.f658l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(c0.j.f8474y0);
            this.f648b = obtainStyledAttributes.getResourceId(c0.j.B0, 0);
            this.f652f = obtainStyledAttributes.getResourceId(c0.j.A0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    private final class v implements m.a {
        v() {
        }

        public boolean a(@NonNull androidx.appcompat.view.menu.g gVar) {
            Window.Callback u02;
            if (gVar != gVar.getRootMenu()) {
                return true;
            }
            h hVar = h.this;
            if (!hVar.H || (u02 = hVar.u0()) == null || h.this.Y) {
                return true;
            }
            u02.onMenuOpened(108, gVar);
            return true;
        }

        public void onCloseMenu(@NonNull androidx.appcompat.view.menu.g gVar, boolean z10) {
            boolean z11;
            androidx.appcompat.view.menu.g rootMenu = gVar.getRootMenu();
            if (rootMenu != gVar) {
                z11 = true;
            } else {
                z11 = false;
            }
            h hVar = h.this;
            if (z11) {
                gVar = rootMenu;
            }
            u l02 = hVar.l0(gVar);
            if (l02 == null) {
                return;
            }
            if (z11) {
                h.this.X(l02.f647a, l02, rootMenu);
                h.this.b0(l02, true);
                return;
            }
            h.this.b0(l02, z10);
        }
    }

    h(Activity activity, e eVar) {
        this(activity, (Window) null, eVar, activity);
    }

    private boolean E0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        u s02 = s0(i10, true);
        if (!s02.f661o) {
            return O0(s02, keyEvent);
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x006a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean H0(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            androidx.appcompat.view.b r0 = r4.f618v
            r1 = 0
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            r0 = 1
            androidx.appcompat.app.h$u r2 = r4.s0(r5, r0)
            if (r5 != 0) goto L_0x0043
            androidx.appcompat.widget.h1 r5 = r4.f613s
            if (r5 == 0) goto L_0x0043
            boolean r5 = r5.a()
            if (r5 == 0) goto L_0x0043
            android.content.Context r5 = r4.f599l
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L_0x0043
            androidx.appcompat.widget.h1 r5 = r4.f613s
            boolean r5 = r5.e()
            if (r5 != 0) goto L_0x003c
            boolean r5 = r4.Y
            if (r5 != 0) goto L_0x0062
            boolean r5 = r4.O0(r2, r6)
            if (r5 == 0) goto L_0x0062
            androidx.appcompat.widget.h1 r5 = r4.f613s
            boolean r0 = r5.c()
            goto L_0x0068
        L_0x003c:
            androidx.appcompat.widget.h1 r5 = r4.f613s
            boolean r0 = r5.b()
            goto L_0x0068
        L_0x0043:
            boolean r5 = r2.f661o
            if (r5 != 0) goto L_0x0064
            boolean r3 = r2.f660n
            if (r3 == 0) goto L_0x004c
            goto L_0x0064
        L_0x004c:
            boolean r5 = r2.f659m
            if (r5 == 0) goto L_0x0062
            boolean r5 = r2.f664r
            if (r5 == 0) goto L_0x005b
            r2.f659m = r1
            boolean r5 = r4.O0(r2, r6)
            goto L_0x005c
        L_0x005b:
            r5 = 1
        L_0x005c:
            if (r5 == 0) goto L_0x0062
            r4.L0(r2, r6)
            goto L_0x0068
        L_0x0062:
            r0 = 0
            goto L_0x0068
        L_0x0064:
            r4.b0(r2, r0)
            r0 = r5
        L_0x0068:
            if (r0 == 0) goto L_0x0085
            android.content.Context r5 = r4.f599l
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r6 = "audio"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L_0x007e
            r5.playSoundEffect(r1)
            goto L_0x0085
        L_0x007e:
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r6 = "Couldn't get audio manager"
            android.util.Log.w(r5, r6)
        L_0x0085:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.H0(int, android.view.KeyEvent):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:61:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void L0(androidx.appcompat.app.h.u r14, android.view.KeyEvent r15) {
        /*
            r13 = this;
            boolean r0 = r14.f661o
            if (r0 != 0) goto L_0x00f8
            boolean r0 = r13.Y
            if (r0 == 0) goto L_0x000a
            goto L_0x00f8
        L_0x000a:
            int r0 = r14.f647a
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x0027
            android.content.Context r0 = r13.f599l
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.screenLayout
            r0 = r0 & 15
            r3 = 4
            if (r0 != r3) goto L_0x0023
            r0 = 1
            goto L_0x0024
        L_0x0023:
            r0 = 0
        L_0x0024:
            if (r0 == 0) goto L_0x0027
            return
        L_0x0027:
            android.view.Window$Callback r0 = r13.u0()
            if (r0 == 0) goto L_0x003b
            int r3 = r14.f647a
            androidx.appcompat.view.menu.g r4 = r14.f656j
            boolean r0 = r0.onMenuOpened(r3, r4)
            if (r0 != 0) goto L_0x003b
            r13.b0(r14, r2)
            return
        L_0x003b:
            android.content.Context r0 = r13.f599l
            java.lang.String r3 = "window"
            java.lang.Object r0 = r0.getSystemService(r3)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            if (r0 != 0) goto L_0x0048
            return
        L_0x0048:
            boolean r15 = r13.O0(r14, r15)
            if (r15 != 0) goto L_0x004f
            return
        L_0x004f:
            android.view.ViewGroup r15 = r14.f653g
            r3 = -1
            r4 = -2
            if (r15 == 0) goto L_0x006a
            boolean r5 = r14.f663q
            if (r5 == 0) goto L_0x005a
            goto L_0x006a
        L_0x005a:
            android.view.View r15 = r14.f655i
            if (r15 == 0) goto L_0x00cc
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            if (r15 == 0) goto L_0x00cc
            int r15 = r15.width
            if (r15 != r3) goto L_0x00cc
            r6 = -1
            goto L_0x00cd
        L_0x006a:
            if (r15 != 0) goto L_0x0077
            boolean r15 = r13.x0(r14)
            if (r15 == 0) goto L_0x0076
            android.view.ViewGroup r15 = r14.f653g
            if (r15 != 0) goto L_0x0086
        L_0x0076:
            return
        L_0x0077:
            boolean r3 = r14.f663q
            if (r3 == 0) goto L_0x0086
            int r15 = r15.getChildCount()
            if (r15 <= 0) goto L_0x0086
            android.view.ViewGroup r15 = r14.f653g
            r15.removeAllViews()
        L_0x0086:
            boolean r15 = r13.w0(r14)
            if (r15 == 0) goto L_0x00f6
            boolean r15 = r14.b()
            if (r15 != 0) goto L_0x0093
            goto L_0x00f6
        L_0x0093:
            android.view.View r15 = r14.f654h
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            if (r15 != 0) goto L_0x00a0
            android.view.ViewGroup$LayoutParams r15 = new android.view.ViewGroup$LayoutParams
            r15.<init>(r4, r4)
        L_0x00a0:
            int r3 = r14.f648b
            android.view.ViewGroup r5 = r14.f653g
            r5.setBackgroundResource(r3)
            android.view.View r3 = r14.f654h
            android.view.ViewParent r3 = r3.getParent()
            boolean r5 = r3 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x00b8
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            android.view.View r5 = r14.f654h
            r3.removeView(r5)
        L_0x00b8:
            android.view.ViewGroup r3 = r14.f653g
            android.view.View r5 = r14.f654h
            r3.addView(r5, r15)
            android.view.View r15 = r14.f654h
            boolean r15 = r15.hasFocus()
            if (r15 != 0) goto L_0x00cc
            android.view.View r15 = r14.f654h
            r15.requestFocus()
        L_0x00cc:
            r6 = -2
        L_0x00cd:
            r14.f660n = r1
            android.view.WindowManager$LayoutParams r15 = new android.view.WindowManager$LayoutParams
            r7 = -2
            int r8 = r14.f650d
            int r9 = r14.f651e
            r10 = 1002(0x3ea, float:1.404E-42)
            r11 = 8519680(0x820000, float:1.1938615E-38)
            r12 = -3
            r5 = r15
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            int r1 = r14.f649c
            r15.gravity = r1
            int r1 = r14.f652f
            r15.windowAnimations = r1
            android.view.ViewGroup r1 = r14.f653g
            r0.addView(r1, r15)
            r14.f661o = r2
            int r14 = r14.f647a
            if (r14 != 0) goto L_0x00f5
            r13.b1()
        L_0x00f5:
            return
        L_0x00f6:
            r14.f663q = r2
        L_0x00f8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.L0(androidx.appcompat.app.h$u, android.view.KeyEvent):void");
    }

    private boolean N0(u uVar, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.g gVar;
        boolean z10 = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((uVar.f659m || O0(uVar, keyEvent)) && (gVar = uVar.f656j) != null) {
            z10 = gVar.performShortcut(i10, keyEvent, i11);
        }
        if (z10 && (i11 & 1) == 0 && this.f613s == null) {
            b0(uVar, true);
        }
        return z10;
    }

    private boolean O0(u uVar, KeyEvent keyEvent) {
        boolean z10;
        int i10;
        boolean z11;
        h1 h1Var;
        h1 h1Var2;
        h1 h1Var3;
        if (this.Y) {
            return false;
        }
        if (uVar.f659m) {
            return true;
        }
        u uVar2 = this.R;
        if (!(uVar2 == null || uVar2 == uVar)) {
            b0(uVar2, false);
        }
        Window.Callback u02 = u0();
        if (u02 != null) {
            uVar.f655i = u02.onCreatePanelView(uVar.f647a);
        }
        int i11 = uVar.f647a;
        if (i11 == 0 || i11 == 108) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && (h1Var3 = this.f613s) != null) {
            h1Var3.f();
        }
        if (uVar.f655i == null && (!z10 || !(M0() instanceof v))) {
            androidx.appcompat.view.menu.g gVar = uVar.f656j;
            if (gVar == null || uVar.f664r) {
                if (gVar == null && (!y0(uVar) || uVar.f656j == null)) {
                    return false;
                }
                if (z10 && this.f613s != null) {
                    if (this.f615t == null) {
                        this.f615t = new C0015h();
                    }
                    this.f613s.d(uVar.f656j, this.f615t);
                }
                uVar.f656j.stopDispatchingItemsChanged();
                if (!u02.onCreatePanelMenu(uVar.f647a, uVar.f656j)) {
                    uVar.c((androidx.appcompat.view.menu.g) null);
                    if (z10 && (h1Var2 = this.f613s) != null) {
                        h1Var2.d((Menu) null, this.f615t);
                    }
                    return false;
                }
                uVar.f664r = false;
            }
            uVar.f656j.stopDispatchingItemsChanged();
            Bundle bundle = uVar.f665s;
            if (bundle != null) {
                uVar.f656j.restoreActionViewStates(bundle);
                uVar.f665s = null;
            }
            if (!u02.onPreparePanel(0, uVar.f655i, uVar.f656j)) {
                if (z10 && (h1Var = this.f613s) != null) {
                    h1Var.d((Menu) null, this.f615t);
                }
                uVar.f656j.startDispatchingItemsChanged();
                return false;
            }
            if (keyEvent != null) {
                i10 = keyEvent.getDeviceId();
            } else {
                i10 = -1;
            }
            if (KeyCharacterMap.load(i10).getKeyboardType() != 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            uVar.f662p = z11;
            uVar.f656j.setQwertyMode(z11);
            uVar.f656j.startDispatchingItemsChanged();
        }
        uVar.f659m = true;
        uVar.f660n = false;
        this.R = uVar;
        return true;
    }

    private void P0(boolean z10) {
        h1 h1Var = this.f613s;
        if (h1Var == null || !h1Var.a() || (ViewConfiguration.get(this.f599l).hasPermanentMenuKey() && !this.f613s.g())) {
            u s02 = s0(0, true);
            s02.f663q = true;
            b0(s02, false);
            L0(s02, (KeyEvent) null);
            return;
        }
        Window.Callback u02 = u0();
        if (this.f613s.e() && z10) {
            this.f613s.b();
            if (!this.Y) {
                u02.onPanelClosed(108, s0(0, true).f656j);
            }
        } else if (u02 != null && !this.Y) {
            if (this.f598k0 && (this.f600l0 & 1) != 0) {
                this.f601m.getDecorView().removeCallbacks(this.f602m0);
                this.f602m0.run();
            }
            u s03 = s0(0, true);
            androidx.appcompat.view.menu.g gVar = s03.f656j;
            if (gVar != null && !s03.f664r && u02.onPreparePanel(0, s03.f655i, gVar)) {
                u02.onMenuOpened(108, s03.f656j);
                this.f613s.c();
            }
        }
    }

    private boolean Q(boolean z10) {
        return R(z10, true);
    }

    private int Q0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        } else if (i10 != 9) {
            return i10;
        } else {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            return 109;
        }
    }

    private boolean R(boolean z10, boolean z11) {
        if (this.Y) {
            return false;
        }
        int W = W();
        int B0 = B0(this.f599l, W);
        androidx.core.os.k kVar = null;
        if (Build.VERSION.SDK_INT < 33) {
            kVar = V(this.f599l);
        }
        if (!z11 && kVar != null) {
            kVar = r0(this.f599l.getResources().getConfiguration());
        }
        boolean a12 = a1(B0, kVar, z10);
        if (W == 0) {
            q0(this.f599l).e();
        } else {
            q qVar = this.f595i0;
            if (qVar != null) {
                qVar.a();
            }
        }
        if (W == 3) {
            p0(this.f599l).e();
        } else {
            q qVar2 = this.f596j0;
            if (qVar2 != null) {
                qVar2.a();
            }
        }
        return a12;
    }

    private void T() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.C.findViewById(16908290);
        View decorView = this.f601m.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f599l.obtainStyledAttributes(c0.j.f8474y0);
        obtainStyledAttributes.getValue(c0.j.K0, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(c0.j.L0, contentFrameLayout.getMinWidthMinor());
        int i10 = c0.j.I0;
        if (obtainStyledAttributes.hasValue(i10)) {
            obtainStyledAttributes.getValue(i10, contentFrameLayout.getFixedWidthMajor());
        }
        int i11 = c0.j.J0;
        if (obtainStyledAttributes.hasValue(i11)) {
            obtainStyledAttributes.getValue(i11, contentFrameLayout.getFixedWidthMinor());
        }
        int i12 = c0.j.G0;
        if (obtainStyledAttributes.hasValue(i12)) {
            obtainStyledAttributes.getValue(i12, contentFrameLayout.getFixedHeightMajor());
        }
        int i13 = c0.j.H0;
        if (obtainStyledAttributes.hasValue(i13)) {
            obtainStyledAttributes.getValue(i13, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void U(@NonNull Window window) {
        if (this.f601m == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof o)) {
                o oVar = new o(callback);
                this.f603n = oVar;
                window.setCallback(oVar);
                i2 u10 = i2.u(this.f599l, (AttributeSet) null, f588w0);
                Drawable h10 = u10.h(0);
                if (h10 != null) {
                    window.setBackgroundDrawable(h10);
                }
                u10.w();
                this.f601m = window;
                if (Build.VERSION.SDK_INT >= 33 && this.f614s0 == null) {
                    K((OnBackInvokedDispatcher) null);
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    private boolean U0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f601m.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || n0.Y((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int W() {
        int i10 = this.f591a0;
        return i10 != -100 ? i10 : g.k();
    }

    private void X0() {
        if (this.B) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Nullable
    private d Y0() {
        Context context = this.f599l;
        while (context != null) {
            if (!(context instanceof d)) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                return (d) context;
            }
        }
        return null;
    }

    private void Z() {
        q qVar = this.f595i0;
        if (qVar != null) {
            qVar.a();
        }
        q qVar2 = this.f596j0;
        if (qVar2 != null) {
            qVar2.a();
        }
    }

    private void Z0(Configuration configuration) {
        Activity activity = (Activity) this.f597k;
        if (activity instanceof androidx.lifecycle.v) {
            if (((androidx.lifecycle.v) activity).getLifecycle().b().isAtLeast(m.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else if (this.X && !this.Y) {
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0082  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean a1(int r9, @androidx.annotation.Nullable androidx.core.os.k r10, boolean r11) {
        /*
            r8 = this;
            android.content.Context r1 = r8.f599l
            r4 = 0
            r5 = 0
            r0 = r8
            r2 = r9
            r3 = r10
            android.content.res.Configuration r0 = r0.c0(r1, r2, r3, r4, r5)
            android.content.Context r1 = r8.f599l
            int r1 = r8.o0(r1)
            android.content.res.Configuration r2 = r8.Z
            if (r2 != 0) goto L_0x001f
            android.content.Context r2 = r8.f599l
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
        L_0x001f:
            int r3 = r2.uiMode
            r3 = r3 & 48
            int r4 = r0.uiMode
            r4 = r4 & 48
            androidx.core.os.k r2 = r8.r0(r2)
            r5 = 0
            if (r10 != 0) goto L_0x0030
            r0 = r5
            goto L_0x0034
        L_0x0030:
            androidx.core.os.k r0 = r8.r0(r0)
        L_0x0034:
            r6 = 0
            if (r3 == r4) goto L_0x003a
            r3 = 512(0x200, float:7.175E-43)
            goto L_0x003b
        L_0x003a:
            r3 = 0
        L_0x003b:
            if (r0 == 0) goto L_0x0047
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0047
            r2 = r3 | 4
            r3 = r2 | 8192(0x2000, float:1.14794E-41)
        L_0x0047:
            int r2 = ~r1
            r2 = r2 & r3
            r7 = 1
            if (r2 == 0) goto L_0x0071
            if (r11 == 0) goto L_0x0071
            boolean r11 = r8.T
            if (r11 == 0) goto L_0x0071
            boolean r11 = f589x0
            if (r11 != 0) goto L_0x005a
            boolean r11 = r8.X
            if (r11 == 0) goto L_0x0071
        L_0x005a:
            java.lang.Object r11 = r8.f597k
            boolean r2 = r11 instanceof android.app.Activity
            if (r2 == 0) goto L_0x0071
            android.app.Activity r11 = (android.app.Activity) r11
            boolean r11 = r11.isChild()
            if (r11 != 0) goto L_0x0071
            java.lang.Object r11 = r8.f597k
            android.app.Activity r11 = (android.app.Activity) r11
            androidx.core.app.b.f(r11)
            r11 = 1
            goto L_0x0072
        L_0x0071:
            r11 = 0
        L_0x0072:
            if (r11 != 0) goto L_0x007f
            if (r3 == 0) goto L_0x007f
            r11 = r3 & r1
            if (r11 != r3) goto L_0x007b
            r6 = 1
        L_0x007b:
            r8.c1(r4, r0, r6, r5)
            goto L_0x0080
        L_0x007f:
            r7 = r11
        L_0x0080:
            if (r7 == 0) goto L_0x009c
            java.lang.Object r11 = r8.f597k
            boolean r1 = r11 instanceof androidx.appcompat.app.d
            if (r1 == 0) goto L_0x009c
            r1 = r3 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0091
            androidx.appcompat.app.d r11 = (androidx.appcompat.app.d) r11
            r11.onNightModeChanged(r9)
        L_0x0091:
            r9 = r3 & 4
            if (r9 == 0) goto L_0x009c
            java.lang.Object r9 = r8.f597k
            androidx.appcompat.app.d r9 = (androidx.appcompat.app.d) r9
            r9.onLocalesChanged(r10)
        L_0x009c:
            if (r7 == 0) goto L_0x00b1
            if (r0 == 0) goto L_0x00b1
            android.content.Context r9 = r8.f599l
            android.content.res.Resources r9 = r9.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
            androidx.core.os.k r9 = r8.r0(r9)
            r8.S0(r9)
        L_0x00b1:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.a1(int, androidx.core.os.k, boolean):boolean");
    }

    @NonNull
    private Configuration c0(@NonNull Context context, int i10, @Nullable androidx.core.os.k kVar, @Nullable Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 == 2) {
            i11 = 32;
        } else if (z10) {
            i11 = 0;
        } else {
            i11 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & -49);
        if (kVar != null) {
            R0(configuration2, kVar);
        }
        return configuration2;
    }

    private void c1(int i10, @Nullable androidx.core.os.k kVar, boolean z10, @Nullable Configuration configuration) {
        Resources resources = this.f599l.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & -49);
        if (kVar != null) {
            R0(configuration2, kVar);
        }
        resources.updateConfiguration(configuration2, (DisplayMetrics) null);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 26) {
            u.a(resources);
        }
        int i12 = this.f592f0;
        if (i12 != 0) {
            this.f599l.setTheme(i12);
            if (i11 >= 23) {
                this.f599l.getTheme().applyStyle(this.f592f0, true);
            }
        }
        if (z10 && (this.f597k instanceof Activity)) {
            Z0(configuration2);
        }
    }

    private ViewGroup d0() {
        ViewGroup viewGroup;
        Context context;
        TypedArray obtainStyledAttributes = this.f599l.obtainStyledAttributes(c0.j.f8474y0);
        int i10 = c0.j.D0;
        if (obtainStyledAttributes.hasValue(i10)) {
            if (obtainStyledAttributes.getBoolean(c0.j.M0, false)) {
                F(1);
            } else if (obtainStyledAttributes.getBoolean(i10, false)) {
                F(108);
            }
            if (obtainStyledAttributes.getBoolean(c0.j.E0, false)) {
                F(109);
            }
            if (obtainStyledAttributes.getBoolean(c0.j.F0, false)) {
                F(10);
            }
            this.L = obtainStyledAttributes.getBoolean(c0.j.f8479z0, false);
            obtainStyledAttributes.recycle();
            k0();
            this.f601m.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.f599l);
            if (this.O) {
                viewGroup = this.K ? (ViewGroup) from.inflate(c0.g.f8325o, (ViewGroup) null) : (ViewGroup) from.inflate(c0.g.f8324n, (ViewGroup) null);
            } else if (this.L) {
                viewGroup = (ViewGroup) from.inflate(c0.g.f8316f, (ViewGroup) null);
                this.I = false;
                this.H = false;
            } else if (this.H) {
                TypedValue typedValue = new TypedValue();
                this.f599l.getTheme().resolveAttribute(c0.a.f8214f, typedValue, true);
                if (typedValue.resourceId != 0) {
                    context = new androidx.appcompat.view.d(this.f599l, typedValue.resourceId);
                } else {
                    context = this.f599l;
                }
                viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(c0.g.f8326p, (ViewGroup) null);
                h1 h1Var = (h1) viewGroup.findViewById(c0.f.f8300p);
                this.f613s = h1Var;
                h1Var.setWindowCallback(u0());
                if (this.I) {
                    this.f613s.h(109);
                }
                if (this.F) {
                    this.f613s.h(2);
                }
                if (this.G) {
                    this.f613s.h(5);
                }
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                n0.J0(viewGroup, new b());
                if (this.f613s == null) {
                    this.D = (TextView) viewGroup.findViewById(c0.f.M);
                }
                u2.c(viewGroup);
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(c0.f.f8286b);
                ViewGroup viewGroup2 = (ViewGroup) this.f601m.findViewById(16908290);
                if (viewGroup2 != null) {
                    while (viewGroup2.getChildCount() > 0) {
                        View childAt = viewGroup2.getChildAt(0);
                        viewGroup2.removeViewAt(0);
                        contentFrameLayout.addView(childAt);
                    }
                    viewGroup2.setId(-1);
                    contentFrameLayout.setId(16908290);
                    if (viewGroup2 instanceof FrameLayout) {
                        ((FrameLayout) viewGroup2).setForeground((Drawable) null);
                    }
                }
                this.f601m.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new c());
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.H + ", windowActionBarOverlay: " + this.I + ", android:windowIsFloating: " + this.L + ", windowActionModeOverlay: " + this.K + ", windowNoTitle: " + this.O + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    private void e1(View view) {
        boolean z10;
        int i10;
        if ((n0.R(view) & 8192) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 = androidx.core.content.a.getColor(this.f599l, c0.c.f8237b);
        } else {
            i10 = androidx.core.content.a.getColor(this.f599l, c0.c.f8236a);
        }
        view.setBackgroundColor(i10);
    }

    private void j0() {
        if (!this.B) {
            this.C = d0();
            CharSequence t02 = t0();
            if (!TextUtils.isEmpty(t02)) {
                h1 h1Var = this.f613s;
                if (h1Var != null) {
                    h1Var.setWindowTitle(t02);
                } else if (M0() != null) {
                    M0().x(t02);
                } else {
                    TextView textView = this.D;
                    if (textView != null) {
                        textView.setText(t02);
                    }
                }
            }
            T();
            K0(this.C);
            this.B = true;
            u s02 = s0(0, false);
            if (this.Y) {
                return;
            }
            if (s02 == null || s02.f656j == null) {
                z0(108);
            }
        }
    }

    private void k0() {
        if (this.f601m == null) {
            Object obj = this.f597k;
            if (obj instanceof Activity) {
                U(((Activity) obj).getWindow());
            }
        }
        if (this.f601m == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @NonNull
    private static Configuration m0(@NonNull Configuration configuration, @Nullable Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (!(configuration2 == null || configuration.diff(configuration2) == 0)) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 24) {
                l.a(configuration, configuration2, configuration3);
            } else if (!androidx.core.util.c.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i15 = configuration.touchscreen;
            int i16 = configuration2.touchscreen;
            if (i15 != i16) {
                configuration3.touchscreen = i16;
            }
            int i17 = configuration.keyboard;
            int i18 = configuration2.keyboard;
            if (i17 != i18) {
                configuration3.keyboard = i18;
            }
            int i19 = configuration.keyboardHidden;
            int i20 = configuration2.keyboardHidden;
            if (i19 != i20) {
                configuration3.keyboardHidden = i20;
            }
            int i21 = configuration.navigation;
            int i22 = configuration2.navigation;
            if (i21 != i22) {
                configuration3.navigation = i22;
            }
            int i23 = configuration.navigationHidden;
            int i24 = configuration2.navigationHidden;
            if (i23 != i24) {
                configuration3.navigationHidden = i24;
            }
            int i25 = configuration.orientation;
            int i26 = configuration2.orientation;
            if (i25 != i26) {
                configuration3.orientation = i26;
            }
            int i27 = configuration.screenLayout & 15;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 15)) {
                configuration3.screenLayout |= i28 & 15;
            }
            int i29 = configuration.screenLayout & 192;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 192)) {
                configuration3.screenLayout |= i30 & 192;
            }
            int i31 = configuration.screenLayout & 48;
            int i32 = configuration2.screenLayout;
            if (i31 != (i32 & 48)) {
                configuration3.screenLayout |= i32 & 48;
            }
            int i33 = configuration.screenLayout & ViewUtils.EDGE_TO_EDGE_FLAGS;
            int i34 = configuration2.screenLayout;
            if (i33 != (i34 & ViewUtils.EDGE_TO_EDGE_FLAGS)) {
                configuration3.screenLayout |= i34 & ViewUtils.EDGE_TO_EDGE_FLAGS;
            }
            if (i14 >= 26) {
                m.a(configuration, configuration2, configuration3);
            }
            int i35 = configuration.uiMode & 15;
            int i36 = configuration2.uiMode;
            if (i35 != (i36 & 15)) {
                configuration3.uiMode |= i36 & 15;
            }
            int i37 = configuration.uiMode & 48;
            int i38 = configuration2.uiMode;
            if (i37 != (i38 & 48)) {
                configuration3.uiMode |= i38 & 48;
            }
            int i39 = configuration.screenWidthDp;
            int i40 = configuration2.screenWidthDp;
            if (i39 != i40) {
                configuration3.screenWidthDp = i40;
            }
            int i41 = configuration.screenHeightDp;
            int i42 = configuration2.screenHeightDp;
            if (i41 != i42) {
                configuration3.screenHeightDp = i42;
            }
            int i43 = configuration.smallestScreenWidthDp;
            int i44 = configuration2.smallestScreenWidthDp;
            if (i43 != i44) {
                configuration3.smallestScreenWidthDp = i44;
            }
            j.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int o0(Context context) {
        int i10;
        if (!this.f594h0 && (this.f597k instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 29) {
                    i10 = 269221888;
                } else if (i11 >= 24) {
                    i10 = 786432;
                } else {
                    i10 = 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f597k.getClass()), i10);
                if (activityInfo != null) {
                    this.f593g0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.f593g0 = 0;
            }
        }
        this.f594h0 = true;
        return this.f593g0;
    }

    private q p0(@NonNull Context context) {
        if (this.f596j0 == null) {
            this.f596j0 = new p(context);
        }
        return this.f596j0;
    }

    private q q0(@NonNull Context context) {
        if (this.f595i0 == null) {
            this.f595i0 = new r(x.a(context));
        }
        return this.f595i0;
    }

    private void v0() {
        j0();
        if (this.H && this.f607p == null) {
            Object obj = this.f597k;
            if (obj instanceof Activity) {
                this.f607p = new y((Activity) this.f597k, this.I);
            } else if (obj instanceof Dialog) {
                this.f607p = new y((Dialog) this.f597k);
            }
            a aVar = this.f607p;
            if (aVar != null) {
                aVar.q(this.f604n0);
            }
        }
    }

    private boolean w0(u uVar) {
        View view = uVar.f655i;
        if (view != null) {
            uVar.f654h = view;
            return true;
        } else if (uVar.f656j == null) {
            return false;
        } else {
            if (this.f617u == null) {
                this.f617u = new v();
            }
            View view2 = (View) uVar.a(this.f617u);
            uVar.f654h = view2;
            if (view2 != null) {
                return true;
            }
            return false;
        }
    }

    private boolean x0(u uVar) {
        uVar.d(n0());
        uVar.f653g = new t(uVar.f658l);
        uVar.f649c = 81;
        return true;
    }

    private boolean y0(u uVar) {
        Context context = this.f599l;
        int i10 = uVar.f647a;
        if ((i10 == 0 || i10 == 108) && this.f613s != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(c0.a.f8214f, typedValue, true);
            Resources.Theme theme2 = null;
            if (typedValue.resourceId != 0) {
                theme2 = context.getResources().newTheme();
                theme2.setTo(theme);
                theme2.applyStyle(typedValue.resourceId, true);
                theme2.resolveAttribute(c0.a.f8215g, typedValue, true);
            } else {
                theme.resolveAttribute(c0.a.f8215g, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (theme2 == null) {
                    theme2 = context.getResources().newTheme();
                    theme2.setTo(theme);
                }
                theme2.applyStyle(typedValue.resourceId, true);
            }
            if (theme2 != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(theme2);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        gVar.setCallback(this);
        uVar.c(gVar);
        return true;
    }

    private void z0(int i10) {
        this.f600l0 = (1 << i10) | this.f600l0;
        if (!this.f598k0) {
            n0.n0(this.f601m.getDecorView(), this.f602m0);
            this.f598k0 = true;
        }
    }

    public void A(Bundle bundle) {
    }

    public boolean A0() {
        return this.A;
    }

    public void B() {
        R(true, false);
    }

    /* access modifiers changed from: package-private */
    public int B0(@NonNull Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 != 0) {
                if (!(i10 == 1 || i10 == 2)) {
                    if (i10 == 3) {
                        return p0(context).c();
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                return q0(context).c();
            } else {
                return -1;
            }
        }
        return i10;
    }

    public void C() {
        a q10 = q();
        if (q10 != null) {
            q10.w(false);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean C0() {
        boolean z10 = this.S;
        this.S = false;
        u s02 = s0(0, false);
        if (s02 == null || !s02.f661o) {
            androidx.appcompat.view.b bVar = this.f618v;
            if (bVar != null) {
                bVar.a();
                return true;
            }
            a q10 = q();
            if (q10 == null || !q10.g()) {
                return false;
            }
            return true;
        }
        if (!z10) {
            b0(s02, true);
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean D0(int i10, KeyEvent keyEvent) {
        boolean z10 = true;
        if (i10 == 4) {
            if ((keyEvent.getFlags() & 128) == 0) {
                z10 = false;
            }
            this.S = z10;
        } else if (i10 == 82) {
            E0(0, keyEvent);
            return true;
        }
        return false;
    }

    public boolean F(int i10) {
        int Q0 = Q0(i10);
        if (this.O && Q0 == 108) {
            return false;
        }
        if (this.H && Q0 == 1) {
            this.H = false;
        }
        if (Q0 == 1) {
            X0();
            this.O = true;
            return true;
        } else if (Q0 == 2) {
            X0();
            this.F = true;
            return true;
        } else if (Q0 == 5) {
            X0();
            this.G = true;
            return true;
        } else if (Q0 == 10) {
            X0();
            this.K = true;
            return true;
        } else if (Q0 == 108) {
            X0();
            this.H = true;
            return true;
        } else if (Q0 != 109) {
            return this.f601m.requestFeature(Q0);
        } else {
            X0();
            this.I = true;
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean F0(int i10, KeyEvent keyEvent) {
        a q10 = q();
        if (q10 != null && q10.n(i10, keyEvent)) {
            return true;
        }
        u uVar = this.R;
        if (uVar == null || !N0(uVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            if (this.R == null) {
                u s02 = s0(0, true);
                O0(s02, keyEvent);
                boolean N0 = N0(s02, keyEvent.getKeyCode(), keyEvent, 1);
                s02.f659m = false;
                if (N0) {
                    return true;
                }
            }
            return false;
        }
        u uVar2 = this.R;
        if (uVar2 != null) {
            uVar2.f660n = true;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean G0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                H0(0, keyEvent);
                return true;
            }
        } else if (C0()) {
            return true;
        }
        return false;
    }

    public void H(int i10) {
        j0();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f599l).inflate(i10, viewGroup);
        this.f603n.c(this.f601m.getCallback());
    }

    public void I(View view) {
        j0();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f603n.c(this.f601m.getCallback());
    }

    /* access modifiers changed from: package-private */
    public void I0(int i10) {
        a q10;
        if (i10 == 108 && (q10 = q()) != null) {
            q10.h(true);
        }
    }

    public void J(View view, ViewGroup.LayoutParams layoutParams) {
        j0();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f603n.c(this.f601m.getCallback());
    }

    /* access modifiers changed from: package-private */
    public void J0(int i10) {
        if (i10 == 108) {
            a q10 = q();
            if (q10 != null) {
                q10.h(false);
            }
        } else if (i10 == 0) {
            u s02 = s0(i10, true);
            if (s02.f661o) {
                b0(s02, false);
            }
        }
    }

    @RequiresApi
    public void K(@Nullable OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.K(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f614s0;
        if (!(onBackInvokedDispatcher2 == null || (onBackInvokedCallback = this.f616t0) == null)) {
            n.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f616t0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f597k;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                this.f614s0 = n.a((Activity) this.f597k);
                b1();
            }
        }
        this.f614s0 = onBackInvokedDispatcher;
        b1();
    }

    /* access modifiers changed from: package-private */
    public void K0(ViewGroup viewGroup) {
    }

    public void L(Toolbar toolbar) {
        if (this.f597k instanceof Activity) {
            a q10 = q();
            if (!(q10 instanceof y)) {
                this.f609q = null;
                if (q10 != null) {
                    q10.m();
                }
                this.f607p = null;
                if (toolbar != null) {
                    v vVar = new v(toolbar, t0(), this.f603n);
                    this.f607p = vVar;
                    this.f603n.e(vVar.f690c);
                    toolbar.setBackInvokedCallbackEnabled(true);
                } else {
                    this.f603n.e((g) null);
                }
                s();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    public void M(int i10) {
        this.f592f0 = i10;
    }

    /* access modifiers changed from: package-private */
    public final a M0() {
        return this.f607p;
    }

    public final void N(CharSequence charSequence) {
        this.f611r = charSequence;
        h1 h1Var = this.f613s;
        if (h1Var != null) {
            h1Var.setWindowTitle(charSequence);
        } else if (M0() != null) {
            M0().x(charSequence);
        } else {
            TextView textView = this.D;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
    }

    public androidx.appcompat.view.b O(@NonNull b.a aVar) {
        e eVar;
        if (aVar != null) {
            androidx.appcompat.view.b bVar = this.f618v;
            if (bVar != null) {
                bVar.a();
            }
            i iVar = new i(aVar);
            a q10 = q();
            if (q10 != null) {
                androidx.appcompat.view.b y10 = q10.y(iVar);
                this.f618v = y10;
                if (!(y10 == null || (eVar = this.f605o) == null)) {
                    eVar.onSupportActionModeStarted(y10);
                }
            }
            if (this.f618v == null) {
                this.f618v = W0(iVar);
            }
            b1();
            return this.f618v;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    /* access modifiers changed from: package-private */
    public void R0(Configuration configuration, @NonNull androidx.core.os.k kVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            l.d(configuration, kVar);
            return;
        }
        j.d(configuration, kVar.d(0));
        j.c(configuration, kVar.d(0));
    }

    public boolean S() {
        return Q(true);
    }

    /* access modifiers changed from: package-private */
    public void S0(androidx.core.os.k kVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            l.c(kVar);
        } else {
            Locale.setDefault(kVar.d(0));
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.C;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean T0() {
        /*
            r1 = this;
            boolean r0 = r1.B
            if (r0 == 0) goto L_0x0010
            android.view.ViewGroup r0 = r1.C
            if (r0 == 0) goto L_0x0010
            boolean r0 = androidx.core.view.n0.Z(r0)
            if (r0 == 0) goto L_0x0010
            r0 = 1
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.T0():boolean");
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public androidx.core.os.k V(@NonNull Context context) {
        androidx.core.os.k p10;
        androidx.core.os.k kVar;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 || (p10 = g.p()) == null) {
            return null;
        }
        androidx.core.os.k r02 = r0(context.getApplicationContext().getResources().getConfiguration());
        if (i10 >= 24) {
            kVar = t.b(p10, r02);
        } else if (p10.g()) {
            kVar = androidx.core.os.k.e();
        } else {
            kVar = androidx.core.os.k.c(p10.d(0).toString());
        }
        if (kVar.g()) {
            return r02;
        }
        return kVar;
    }

    /* access modifiers changed from: package-private */
    public boolean V0() {
        if (this.f614s0 == null) {
            return false;
        }
        u s02 = s0(0, false);
        if ((s02 == null || !s02.f661o) && this.f618v == null) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.appcompat.view.b W0(@androidx.annotation.NonNull androidx.appcompat.view.b.a r8) {
        /*
            r7 = this;
            r7.i0()
            androidx.appcompat.view.b r0 = r7.f618v
            if (r0 == 0) goto L_0x000a
            r0.a()
        L_0x000a:
            boolean r0 = r8 instanceof androidx.appcompat.app.h.i
            if (r0 != 0) goto L_0x0014
            androidx.appcompat.app.h$i r0 = new androidx.appcompat.app.h$i
            r0.<init>(r8)
            r8 = r0
        L_0x0014:
            androidx.appcompat.app.e r0 = r7.f605o
            r1 = 0
            if (r0 == 0) goto L_0x0023
            boolean r2 = r7.Y
            if (r2 != 0) goto L_0x0023
            androidx.appcompat.view.b r0 = r0.onWindowStartingSupportActionMode(r8)     // Catch:{ AbstractMethodError -> 0x0022 }
            goto L_0x0024
        L_0x0022:
        L_0x0023:
            r0 = r1
        L_0x0024:
            if (r0 == 0) goto L_0x002a
            r7.f618v = r0
            goto L_0x015c
        L_0x002a:
            androidx.appcompat.widget.ActionBarContextView r0 = r7.f619w
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L_0x00d5
            boolean r0 = r7.L
            if (r0 == 0) goto L_0x00b6
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.Context r4 = r7.f599l
            android.content.res.Resources$Theme r4 = r4.getTheme()
            int r5 = c0.a.f8214f
            r4.resolveAttribute(r5, r0, r3)
            int r5 = r0.resourceId
            if (r5 == 0) goto L_0x0069
            android.content.Context r5 = r7.f599l
            android.content.res.Resources r5 = r5.getResources()
            android.content.res.Resources$Theme r5 = r5.newTheme()
            r5.setTo(r4)
            int r4 = r0.resourceId
            r5.applyStyle(r4, r3)
            androidx.appcompat.view.d r4 = new androidx.appcompat.view.d
            android.content.Context r6 = r7.f599l
            r4.<init>((android.content.Context) r6, (int) r2)
            android.content.res.Resources$Theme r6 = r4.getTheme()
            r6.setTo(r5)
            goto L_0x006b
        L_0x0069:
            android.content.Context r4 = r7.f599l
        L_0x006b:
            androidx.appcompat.widget.ActionBarContextView r5 = new androidx.appcompat.widget.ActionBarContextView
            r5.<init>(r4)
            r7.f619w = r5
            android.widget.PopupWindow r5 = new android.widget.PopupWindow
            int r6 = c0.a.f8217i
            r5.<init>(r4, r1, r6)
            r7.f620x = r5
            r6 = 2
            androidx.core.widget.n.b(r5, r6)
            android.widget.PopupWindow r5 = r7.f620x
            androidx.appcompat.widget.ActionBarContextView r6 = r7.f619w
            r5.setContentView(r6)
            android.widget.PopupWindow r5 = r7.f620x
            r6 = -1
            r5.setWidth(r6)
            android.content.res.Resources$Theme r5 = r4.getTheme()
            int r6 = c0.a.f8210b
            r5.resolveAttribute(r6, r0, r3)
            int r0 = r0.data
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r0 = android.util.TypedValue.complexToDimensionPixelSize(r0, r4)
            androidx.appcompat.widget.ActionBarContextView r4 = r7.f619w
            r4.setContentHeight(r0)
            android.widget.PopupWindow r0 = r7.f620x
            r4 = -2
            r0.setHeight(r4)
            androidx.appcompat.app.h$d r0 = new androidx.appcompat.app.h$d
            r0.<init>()
            r7.f621y = r0
            goto L_0x00d5
        L_0x00b6:
            android.view.ViewGroup r0 = r7.C
            int r4 = c0.f.f8292h
            android.view.View r0 = r0.findViewById(r4)
            androidx.appcompat.widget.ViewStubCompat r0 = (androidx.appcompat.widget.ViewStubCompat) r0
            if (r0 == 0) goto L_0x00d5
            android.content.Context r4 = r7.n0()
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            r0.setLayoutInflater(r4)
            android.view.View r0 = r0.a()
            androidx.appcompat.widget.ActionBarContextView r0 = (androidx.appcompat.widget.ActionBarContextView) r0
            r7.f619w = r0
        L_0x00d5:
            androidx.appcompat.widget.ActionBarContextView r0 = r7.f619w
            if (r0 == 0) goto L_0x015c
            r7.i0()
            androidx.appcompat.widget.ActionBarContextView r0 = r7.f619w
            r0.k()
            androidx.appcompat.view.e r0 = new androidx.appcompat.view.e
            androidx.appcompat.widget.ActionBarContextView r4 = r7.f619w
            android.content.Context r4 = r4.getContext()
            androidx.appcompat.widget.ActionBarContextView r5 = r7.f619w
            android.widget.PopupWindow r6 = r7.f620x
            if (r6 != 0) goto L_0x00f0
            goto L_0x00f1
        L_0x00f0:
            r3 = 0
        L_0x00f1:
            r0.<init>(r4, r5, r8, r3)
            android.view.Menu r3 = r0.c()
            boolean r8 = r8.b(r0, r3)
            if (r8 == 0) goto L_0x015a
            r0.i()
            androidx.appcompat.widget.ActionBarContextView r8 = r7.f619w
            r8.h(r0)
            r7.f618v = r0
            boolean r8 = r7.T0()
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r8 == 0) goto L_0x012b
            androidx.appcompat.widget.ActionBarContextView r8 = r7.f619w
            r1 = 0
            r8.setAlpha(r1)
            androidx.appcompat.widget.ActionBarContextView r8 = r7.f619w
            androidx.core.view.p2 r8 = androidx.core.view.n0.e(r8)
            androidx.core.view.p2 r8 = r8.b(r0)
            r7.f622z = r8
            androidx.appcompat.app.h$e r0 = new androidx.appcompat.app.h$e
            r0.<init>()
            r8.h(r0)
            goto L_0x014a
        L_0x012b:
            androidx.appcompat.widget.ActionBarContextView r8 = r7.f619w
            r8.setAlpha(r0)
            androidx.appcompat.widget.ActionBarContextView r8 = r7.f619w
            r8.setVisibility(r2)
            androidx.appcompat.widget.ActionBarContextView r8 = r7.f619w
            android.view.ViewParent r8 = r8.getParent()
            boolean r8 = r8 instanceof android.view.View
            if (r8 == 0) goto L_0x014a
            androidx.appcompat.widget.ActionBarContextView r8 = r7.f619w
            android.view.ViewParent r8 = r8.getParent()
            android.view.View r8 = (android.view.View) r8
            androidx.core.view.n0.s0(r8)
        L_0x014a:
            android.widget.PopupWindow r8 = r7.f620x
            if (r8 == 0) goto L_0x015c
            android.view.Window r8 = r7.f601m
            android.view.View r8 = r8.getDecorView()
            java.lang.Runnable r0 = r7.f621y
            r8.post(r0)
            goto L_0x015c
        L_0x015a:
            r7.f618v = r1
        L_0x015c:
            androidx.appcompat.view.b r8 = r7.f618v
            if (r8 == 0) goto L_0x0167
            androidx.appcompat.app.e r0 = r7.f605o
            if (r0 == 0) goto L_0x0167
            r0.onSupportActionModeStarted(r8)
        L_0x0167:
            r7.b1()
            androidx.appcompat.view.b r8 = r7.f618v
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.W0(androidx.appcompat.view.b$a):androidx.appcompat.view.b");
    }

    /* access modifiers changed from: package-private */
    public void X(int i10, u uVar, Menu menu) {
        if (menu == null) {
            if (uVar == null && i10 >= 0) {
                u[] uVarArr = this.Q;
                if (i10 < uVarArr.length) {
                    uVar = uVarArr[i10];
                }
            }
            if (uVar != null) {
                menu = uVar.f656j;
            }
        }
        if ((uVar == null || uVar.f661o) && !this.Y) {
            this.f603n.d(this.f601m.getCallback(), i10, menu);
        }
    }

    /* access modifiers changed from: package-private */
    public void Y(@NonNull androidx.appcompat.view.menu.g gVar) {
        if (!this.P) {
            this.P = true;
            this.f613s.i();
            Window.Callback u02 = u0();
            if (u02 != null && !this.Y) {
                u02.onPanelClosed(108, gVar);
            }
            this.P = false;
        }
    }

    /* access modifiers changed from: package-private */
    public void a0(int i10) {
        b0(s0(i10, true), true);
    }

    /* access modifiers changed from: package-private */
    public void b0(u uVar, boolean z10) {
        ViewGroup viewGroup;
        h1 h1Var;
        if (!z10 || uVar.f647a != 0 || (h1Var = this.f613s) == null || !h1Var.e()) {
            WindowManager windowManager = (WindowManager) this.f599l.getSystemService("window");
            if (!(windowManager == null || !uVar.f661o || (viewGroup = uVar.f653g) == null)) {
                windowManager.removeView(viewGroup);
                if (z10) {
                    X(uVar.f647a, uVar, (Menu) null);
                }
            }
            uVar.f659m = false;
            uVar.f660n = false;
            uVar.f661o = false;
            uVar.f654h = null;
            uVar.f663q = true;
            if (this.R == uVar) {
                this.R = null;
            }
            if (uVar.f647a == 0) {
                b1();
                return;
            }
            return;
        }
        Y(uVar.f656j);
    }

    /* access modifiers changed from: package-private */
    public void b1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean V0 = V0();
            if (V0 && this.f616t0 == null) {
                this.f616t0 = n.b(this.f614s0, this);
            } else if (!V0 && (onBackInvokedCallback = this.f616t0) != null) {
                n.c(this.f614s0, onBackInvokedCallback);
            }
        }
    }

    public void c(View view, ViewGroup.LayoutParams layoutParams) {
        j0();
        ((ViewGroup) this.C.findViewById(16908290)).addView(view, layoutParams);
        this.f603n.c(this.f601m.getCallback());
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00bf, code lost:
        r11 = (android.view.ViewGroup.MarginLayoutParams) r11.getLayoutParams();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d1(@androidx.annotation.Nullable androidx.core.view.x2 r11, @androidx.annotation.Nullable android.graphics.Rect r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L_0x0008
            int r1 = r11.l()
            goto L_0x000e
        L_0x0008:
            if (r12 == 0) goto L_0x000d
            int r1 = r12.top
            goto L_0x000e
        L_0x000d:
            r1 = 0
        L_0x000e:
            androidx.appcompat.widget.ActionBarContextView r2 = r10.f619w
            r3 = 8
            if (r2 == 0) goto L_0x010d
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r2 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r2 == 0) goto L_0x010d
            androidx.appcompat.widget.ActionBarContextView r2 = r10.f619w
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            androidx.appcompat.widget.ActionBarContextView r4 = r10.f619w
            boolean r4 = r4.isShown()
            r5 = 1
            if (r4 == 0) goto L_0x00fb
            android.graphics.Rect r4 = r10.f606o0
            if (r4 != 0) goto L_0x003f
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r10.f606o0 = r4
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r10.f608p0 = r4
        L_0x003f:
            android.graphics.Rect r4 = r10.f606o0
            android.graphics.Rect r6 = r10.f608p0
            if (r11 != 0) goto L_0x0049
            r4.set(r12)
            goto L_0x005c
        L_0x0049:
            int r12 = r11.j()
            int r7 = r11.l()
            int r8 = r11.k()
            int r11 = r11.i()
            r4.set(r12, r7, r8, r11)
        L_0x005c:
            android.view.ViewGroup r11 = r10.C
            androidx.appcompat.widget.u2.a(r11, r4, r6)
            int r11 = r4.top
            int r12 = r4.left
            int r4 = r4.right
            android.view.ViewGroup r6 = r10.C
            androidx.core.view.x2 r6 = androidx.core.view.n0.M(r6)
            if (r6 != 0) goto L_0x0071
            r7 = 0
            goto L_0x0075
        L_0x0071:
            int r7 = r6.j()
        L_0x0075:
            if (r6 != 0) goto L_0x0079
            r6 = 0
            goto L_0x007d
        L_0x0079:
            int r6 = r6.k()
        L_0x007d:
            int r8 = r2.topMargin
            if (r8 != r11) goto L_0x008c
            int r8 = r2.leftMargin
            if (r8 != r12) goto L_0x008c
            int r8 = r2.rightMargin
            if (r8 == r4) goto L_0x008a
            goto L_0x008c
        L_0x008a:
            r12 = 0
            goto L_0x0093
        L_0x008c:
            r2.topMargin = r11
            r2.leftMargin = r12
            r2.rightMargin = r4
            r12 = 1
        L_0x0093:
            if (r11 <= 0) goto L_0x00bb
            android.view.View r11 = r10.E
            if (r11 != 0) goto L_0x00bb
            android.view.View r11 = new android.view.View
            android.content.Context r4 = r10.f599l
            r11.<init>(r4)
            r10.E = r11
            r11.setVisibility(r3)
            android.widget.FrameLayout$LayoutParams r11 = new android.widget.FrameLayout$LayoutParams
            int r4 = r2.topMargin
            r8 = 51
            r9 = -1
            r11.<init>(r9, r4, r8)
            r11.leftMargin = r7
            r11.rightMargin = r6
            android.view.ViewGroup r4 = r10.C
            android.view.View r6 = r10.E
            r4.addView(r6, r9, r11)
            goto L_0x00de
        L_0x00bb:
            android.view.View r11 = r10.E
            if (r11 == 0) goto L_0x00de
            android.view.ViewGroup$LayoutParams r11 = r11.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r11 = (android.view.ViewGroup.MarginLayoutParams) r11
            int r4 = r11.height
            int r8 = r2.topMargin
            if (r4 != r8) goto L_0x00d3
            int r4 = r11.leftMargin
            if (r4 != r7) goto L_0x00d3
            int r4 = r11.rightMargin
            if (r4 == r6) goto L_0x00de
        L_0x00d3:
            r11.height = r8
            r11.leftMargin = r7
            r11.rightMargin = r6
            android.view.View r4 = r10.E
            r4.setLayoutParams(r11)
        L_0x00de:
            android.view.View r11 = r10.E
            if (r11 == 0) goto L_0x00e3
            goto L_0x00e4
        L_0x00e3:
            r5 = 0
        L_0x00e4:
            if (r5 == 0) goto L_0x00f1
            int r11 = r11.getVisibility()
            if (r11 == 0) goto L_0x00f1
            android.view.View r11 = r10.E
            r10.e1(r11)
        L_0x00f1:
            boolean r11 = r10.K
            if (r11 != 0) goto L_0x00f8
            if (r5 == 0) goto L_0x00f8
            r1 = 0
        L_0x00f8:
            r11 = r5
            r5 = r12
            goto L_0x0105
        L_0x00fb:
            int r11 = r2.topMargin
            if (r11 == 0) goto L_0x0103
            r2.topMargin = r0
            r11 = 0
            goto L_0x0105
        L_0x0103:
            r11 = 0
            r5 = 0
        L_0x0105:
            if (r5 == 0) goto L_0x010e
            androidx.appcompat.widget.ActionBarContextView r12 = r10.f619w
            r12.setLayoutParams(r2)
            goto L_0x010e
        L_0x010d:
            r11 = 0
        L_0x010e:
            android.view.View r12 = r10.E
            if (r12 == 0) goto L_0x011a
            if (r11 == 0) goto L_0x0115
            goto L_0x0117
        L_0x0115:
            r0 = 8
        L_0x0117:
            r12.setVisibility(r0)
        L_0x011a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.d1(androidx.core.view.x2, android.graphics.Rect):int");
    }

    @NonNull
    public Context e(@NonNull Context context) {
        boolean z10 = true;
        this.T = true;
        int B0 = B0(context, W());
        if (g.t(context)) {
            g.P(context);
        }
        androidx.core.os.k V = V(context);
        if (f590y0 && (context instanceof ContextThemeWrapper)) {
            try {
                s.a((ContextThemeWrapper) context, c0(context, B0, V, (Configuration) null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context).a(c0(context, B0, V, (Configuration) null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f589x0) {
            return super.e(context);
        }
        Configuration configuration = null;
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = j.a(context, configuration2).getResources().getConfiguration();
        Configuration configuration4 = context.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (!configuration3.equals(configuration4)) {
            configuration = m0(configuration3, configuration4);
        }
        Configuration c02 = c0(context, B0, V, configuration, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, c0.i.f8349e);
        dVar.a(c02);
        boolean z11 = false;
        try {
            if (context.getTheme() == null) {
                z10 = false;
            }
            z11 = z10;
        } catch (NullPointerException unused3) {
        }
        if (z11) {
            h.f.a(dVar.getTheme());
        }
        return super.e(dVar);
    }

    public View e0(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean z10;
        boolean z11 = false;
        if (this.f610q0 == null) {
            String string = this.f599l.obtainStyledAttributes(c0.j.f8474y0).getString(c0.j.C0);
            if (string == null) {
                this.f610q0 = new o();
            } else {
                try {
                    this.f610q0 = (o) this.f599l.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th2) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th2);
                    this.f610q0 = new o();
                }
            }
        }
        boolean z12 = f587v0;
        if (z12) {
            if (this.f612r0 == null) {
                this.f612r0 = new s();
            }
            if (this.f612r0.a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    z11 = U0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    z11 = true;
                }
                z10 = z11;
            }
        } else {
            z10 = false;
        }
        return this.f610q0.createView(view, str, context, attributeSet, z10, z12, true, t2.d());
    }

    /* access modifiers changed from: package-private */
    public void f0() {
        androidx.appcompat.view.menu.g gVar;
        h1 h1Var = this.f613s;
        if (h1Var != null) {
            h1Var.i();
        }
        if (this.f620x != null) {
            this.f601m.getDecorView().removeCallbacks(this.f621y);
            if (this.f620x.isShowing()) {
                try {
                    this.f620x.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f620x = null;
        }
        i0();
        u s02 = s0(0, false);
        if (s02 != null && (gVar = s02.f656j) != null) {
            gVar.close();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean g0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f597k;
        boolean z10 = true;
        if (((obj instanceof f.a) || (obj instanceof m)) && (decorView = this.f601m.getDecorView()) != null && androidx.core.view.f.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f603n.b(this.f601m.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            z10 = false;
        }
        if (z10) {
            return D0(keyCode, keyEvent);
        }
        return G0(keyCode, keyEvent);
    }

    @Nullable
    public <T extends View> T h(int i10) {
        j0();
        return this.f601m.findViewById(i10);
    }

    /* access modifiers changed from: package-private */
    public void h0(int i10) {
        u s02;
        u s03 = s0(i10, true);
        if (s03.f656j != null) {
            Bundle bundle = new Bundle();
            s03.f656j.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                s03.f665s = bundle;
            }
            s03.f656j.stopDispatchingItemsChanged();
            s03.f656j.clear();
        }
        s03.f664r = true;
        s03.f663q = true;
        if ((i10 == 108 || i10 == 0) && this.f613s != null && (s02 = s0(0, false)) != null) {
            s02.f659m = false;
            O0(s02, (KeyEvent) null);
        }
    }

    /* access modifiers changed from: package-private */
    public void i0() {
        p2 p2Var = this.f622z;
        if (p2Var != null) {
            p2Var.c();
        }
    }

    public Context j() {
        return this.f599l;
    }

    public final b.C0014b l() {
        return new f();
    }

    /* access modifiers changed from: package-private */
    public u l0(Menu menu) {
        int i10;
        u[] uVarArr = this.Q;
        if (uVarArr != null) {
            i10 = uVarArr.length;
        } else {
            i10 = 0;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            u uVar = uVarArr[i11];
            if (uVar != null && uVar.f656j == menu) {
                return uVar;
            }
        }
        return null;
    }

    public int m() {
        return this.f591a0;
    }

    /* access modifiers changed from: package-private */
    public final Context n0() {
        Context context;
        a q10 = q();
        if (q10 != null) {
            context = q10.j();
        } else {
            context = null;
        }
        if (context == null) {
            return this.f599l;
        }
        return context;
    }

    public MenuInflater o() {
        Context context;
        if (this.f609q == null) {
            v0();
            a aVar = this.f607p;
            if (aVar != null) {
                context = aVar.j();
            } else {
                context = this.f599l;
            }
            this.f609q = new androidx.appcompat.view.g(context);
        }
        return this.f609q;
    }

    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return e0(view, str, context, attributeSet);
    }

    public boolean onMenuItemSelected(@NonNull androidx.appcompat.view.menu.g gVar, @NonNull MenuItem menuItem) {
        u l02;
        Window.Callback u02 = u0();
        if (u02 == null || this.Y || (l02 = l0(gVar.getRootMenu())) == null) {
            return false;
        }
        return u02.onMenuItemSelected(l02.f647a, menuItem);
    }

    public void onMenuModeChange(@NonNull androidx.appcompat.view.menu.g gVar) {
        P0(true);
    }

    public a q() {
        v0();
        return this.f607p;
    }

    public void r() {
        LayoutInflater from = LayoutInflater.from(this.f599l);
        if (from.getFactory() == null) {
            androidx.core.view.g.a(from, this);
        } else if (!(from.getFactory2() instanceof h)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* access modifiers changed from: package-private */
    public androidx.core.os.k r0(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return l.b(configuration);
        }
        return androidx.core.os.k.c(k.b(configuration.locale));
    }

    public void s() {
        if (M0() != null && !q().k()) {
            z0(0);
        }
    }

    /* access modifiers changed from: protected */
    public u s0(int i10, boolean z10) {
        u[] uVarArr = this.Q;
        if (uVarArr == null || uVarArr.length <= i10) {
            u[] uVarArr2 = new u[(i10 + 1)];
            if (uVarArr != null) {
                System.arraycopy(uVarArr, 0, uVarArr2, 0, uVarArr.length);
            }
            this.Q = uVarArr2;
            uVarArr = uVarArr2;
        }
        u uVar = uVarArr[i10];
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(i10);
        uVarArr[i10] = uVar2;
        return uVar2;
    }

    /* access modifiers changed from: package-private */
    public final CharSequence t0() {
        Object obj = this.f597k;
        if (obj instanceof Activity) {
            return ((Activity) obj).getTitle();
        }
        return this.f611r;
    }

    /* access modifiers changed from: package-private */
    public final Window.Callback u0() {
        return this.f601m.getCallback();
    }

    public void v(Configuration configuration) {
        a q10;
        if (this.H && this.B && (q10 = q()) != null) {
            q10.l(configuration);
        }
        androidx.appcompat.widget.j.b().g(this.f599l);
        this.Z = new Configuration(this.f599l.getResources().getConfiguration());
        R(false, false);
    }

    public void w(Bundle bundle) {
        this.T = true;
        Q(false);
        k0();
        Object obj = this.f597k;
        if (obj instanceof Activity) {
            String str = null;
            try {
                str = androidx.core.app.s.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                a M0 = M0();
                if (M0 == null) {
                    this.f604n0 = true;
                } else {
                    M0.q(true);
                }
            }
            g.b(this);
        }
        this.Z = new Configuration(this.f599l.getResources().getConfiguration());
        this.X = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0058  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void x() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f597k
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L_0x0009
            androidx.appcompat.app.g.D(r3)
        L_0x0009:
            boolean r0 = r3.f598k0
            if (r0 == 0) goto L_0x0018
            android.view.Window r0 = r3.f601m
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f602m0
            r0.removeCallbacks(r1)
        L_0x0018:
            r0 = 1
            r3.Y = r0
            int r0 = r3.f591a0
            r1 = -100
            if (r0 == r1) goto L_0x0045
            java.lang.Object r0 = r3.f597k
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x0045
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L_0x0045
            androidx.collection.g<java.lang.String, java.lang.Integer> r0 = f586u0
            java.lang.Object r1 = r3.f597k
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f591a0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L_0x0054
        L_0x0045:
            androidx.collection.g<java.lang.String, java.lang.Integer> r0 = f586u0
            java.lang.Object r1 = r3.f597k
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L_0x0054:
            androidx.appcompat.app.a r0 = r3.f607p
            if (r0 == 0) goto L_0x005b
            r0.m()
        L_0x005b:
            r3.Z()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.x():void");
    }

    public void y(Bundle bundle) {
        j0();
    }

    public void z() {
        a q10 = q();
        if (q10 != null) {
            q10.w(true);
        }
    }

    h(Dialog dialog, e eVar) {
        this(dialog.getContext(), dialog.getWindow(), eVar, dialog);
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0036, code lost:
        r3 = f586u0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private h(android.content.Context r3, android.view.Window r4, androidx.appcompat.app.e r5, java.lang.Object r6) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f622z = r0
            r0 = 1
            r2.A = r0
            r0 = -100
            r2.f591a0 = r0
            androidx.appcompat.app.h$a r1 = new androidx.appcompat.app.h$a
            r1.<init>()
            r2.f602m0 = r1
            r2.f599l = r3
            r2.f605o = r5
            r2.f597k = r6
            int r3 = r2.f591a0
            if (r3 != r0) goto L_0x0032
            boolean r3 = r6 instanceof android.app.Dialog
            if (r3 == 0) goto L_0x0032
            androidx.appcompat.app.d r3 = r2.Y0()
            if (r3 == 0) goto L_0x0032
            androidx.appcompat.app.g r3 = r3.getDelegate()
            int r3 = r3.m()
            r2.f591a0 = r3
        L_0x0032:
            int r3 = r2.f591a0
            if (r3 != r0) goto L_0x0059
            androidx.collection.g<java.lang.String, java.lang.Integer> r3 = f586u0
            java.lang.Class r5 = r6.getClass()
            java.lang.String r5 = r5.getName()
            java.lang.Object r5 = r3.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L_0x0059
            int r5 = r5.intValue()
            r2.f591a0 = r5
            java.lang.Class r5 = r6.getClass()
            java.lang.String r5 = r5.getName()
            r3.remove(r5)
        L_0x0059:
            if (r4 == 0) goto L_0x005e
            r2.U(r4)
        L_0x005e:
            androidx.appcompat.widget.j.h()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.<init>(android.content.Context, android.view.Window, androidx.appcompat.app.e, java.lang.Object):void");
    }

    class o extends androidx.appcompat.view.k {

        /* renamed from: b  reason: collision with root package name */
        private g f634b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f635c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f636d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f637e;

        o(Window.Callback callback) {
            super(callback);
        }

        /* JADX INFO: finally extract failed */
        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f636d = true;
                boolean dispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                this.f636d = false;
                return dispatchKeyEvent;
            } catch (Throwable th2) {
                this.f636d = false;
                throw th2;
            }
        }

        /* JADX INFO: finally extract failed */
        public void c(Window.Callback callback) {
            try {
                this.f635c = true;
                callback.onContentChanged();
                this.f635c = false;
            } catch (Throwable th2) {
                this.f635c = false;
                throw th2;
            }
        }

        /* JADX INFO: finally extract failed */
        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f637e = true;
                callback.onPanelClosed(i10, menu);
                this.f637e = false;
            } catch (Throwable th2) {
                this.f637e = false;
                throw th2;
            }
        }

        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f636d) {
                return a().dispatchKeyEvent(keyEvent);
            }
            if (h.this.g0(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
                return true;
            }
            return false;
        }

        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            if (super.dispatchKeyShortcutEvent(keyEvent) || h.this.F0(keyEvent.getKeyCode(), keyEvent)) {
                return true;
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public void e(@Nullable g gVar) {
            this.f634b = gVar;
        }

        /* access modifiers changed from: package-private */
        public final ActionMode f(ActionMode.Callback callback) {
            f.a aVar = new f.a(h.this.f599l, callback);
            androidx.appcompat.view.b O = h.this.O(aVar);
            if (O != null) {
                return aVar.e(O);
            }
            return null;
        }

        public void onContentChanged() {
            if (this.f635c) {
                a().onContentChanged();
            }
        }

        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.g)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        public View onCreatePanelView(int i10) {
            View onCreatePanelView;
            g gVar = this.f634b;
            if (gVar == null || (onCreatePanelView = gVar.onCreatePanelView(i10)) == null) {
                return super.onCreatePanelView(i10);
            }
            return onCreatePanelView;
        }

        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            h.this.I0(i10);
            return true;
        }

        public void onPanelClosed(int i10, Menu menu) {
            if (this.f637e) {
                a().onPanelClosed(i10, menu);
                return;
            }
            super.onPanelClosed(i10, menu);
            h.this.J0(i10);
        }

        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.g gVar;
            if (menu instanceof androidx.appcompat.view.menu.g) {
                gVar = (androidx.appcompat.view.menu.g) menu;
            } else {
                gVar = null;
            }
            if (i10 == 0 && gVar == null) {
                return false;
            }
            boolean z10 = true;
            if (gVar != null) {
                gVar.setOverrideVisibleItems(true);
            }
            g gVar2 = this.f634b;
            if (gVar2 == null || !gVar2.a(i10)) {
                z10 = false;
            }
            if (!z10) {
                z10 = super.onPreparePanel(i10, view, menu);
            }
            if (gVar != null) {
                gVar.setOverrideVisibleItems(false);
            }
            return z10;
        }

        @RequiresApi
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            androidx.appcompat.view.menu.g gVar;
            u s02 = h.this.s0(0, true);
            if (s02 == null || (gVar = s02.f656j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, gVar, i10);
            }
        }

        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            if (h.this.A0()) {
                return f(callback);
            }
            return super.onWindowStartingActionMode(callback);
        }

        @RequiresApi
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            if (!h.this.A0() || i10 != 0) {
                return super.onWindowStartingActionMode(callback, i10);
            }
            return f(callback);
        }
    }
}
