package we;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebChromeClient;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.content.res.h;
import androidx.core.view.n0;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import com.google.android.material.snackbar.Snackbar;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.utils.ViewUtils;
import ld.j1;
import ld.k1;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.k2;
import ze.g;

public final class i2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final i2 f28687a = new i2();

    public static final class a implements k2.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MfWebView f28688a;

        a(MfWebView mfWebView) {
            this.f28688a = mfWebView;
        }

        public void a() {
            this.f28688a.setVisibility(8);
        }
    }

    public static final class b extends Snackbar.Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Snackbar f28689a;

        b(Snackbar snackbar) {
            this.f28689a = snackbar;
        }

        public void onShown(Snackbar snackbar) {
            super.onShown(this.f28689a);
            this.f28689a.removeCallback(this);
            this.f28689a.getView().setVisibility(0);
            i2.f28687a.e(this.f28689a);
        }
    }

    public static final class c extends Navigator.TaskActivityRunnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CharSequence f28690a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f28691b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View.OnClickListener f28692c;

        c(CharSequence charSequence, String str, View.OnClickListener onClickListener) {
            this.f28690a = charSequence;
            this.f28691b = str;
            this.f28692c = onClickListener;
        }

        /* access modifiers changed from: private */
        public static final void b(View.OnClickListener onClickListener, ViewGroup viewGroup, Snackbar snackbar, View view) {
            onClickListener.onClick(viewGroup);
            snackbar.dismiss();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
            r0 = (com.pokerstars.mpbba.impl.activities.BaseActivityImpl) r0;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r9 = this;
                android.app.Activity r0 = r9.getActivity()
                boolean r1 = r0 instanceof com.pokerstars.mpbba.impl.activities.BaseActivityImpl
                if (r1 == 0) goto L_0x008f
                com.pokerstars.mpbba.impl.activities.BaseActivityImpl r0 = (com.pokerstars.mpbba.impl.activities.BaseActivityImpl) r0
                android.view.View r1 = r0.getBaseView()
                if (r1 == 0) goto L_0x008f
                java.lang.CharSequence r2 = r9.f28690a
                java.lang.String r3 = r9.f28691b
                android.view.View$OnClickListener r4 = r9.f28692c
                r5 = 3000(0xbb8, float:4.204E-42)
                int r6 = r2.length()
                int r6 = r6 * 500
                r7 = 10
                int r6 = r6 / r7
                r8 = 12000(0x2ee0, float:1.6816E-41)
                int r6 = hl.m.g(r6, r8)
                int r5 = hl.m.d(r5, r6)
                com.google.android.material.snackbar.Snackbar r1 = com.google.android.material.snackbar.Snackbar.make((android.view.View) r1, (java.lang.CharSequence) r2, (int) r5)
                android.view.View r2 = r1.getView()
                int r5 = com.google.android.material.R.id.snackbar_text
                android.view.View r2 = r2.findViewById(r5)
                android.widget.TextView r2 = (android.widget.TextView) r2
                if (r2 != 0) goto L_0x003e
                goto L_0x0041
            L_0x003e:
                r2.setMaxLines(r7)
            L_0x0041:
                r2 = 1
                r1.setAnimationMode(r2)
                android.view.View r5 = r1.getView()
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                r6 = 0
                r5.setBackgroundColor(r6)
                com.google.gson.JsonObject r3 = com.pokerstars.mf.y7.f(r3)
                com.pokerstars.casinog.views.d.K(r5, r3)
                android.view.ViewGroup$LayoutParams r3 = r5.getLayoutParams()
                boolean r6 = r3 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
                r7 = 49
                if (r6 == 0) goto L_0x006e
                r6 = r3
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
                r6.f4189c = r7
                int[] r0 = r0.getLocationInWindow()
                r0 = r0[r2]
                r6.topMargin = r0
                goto L_0x007f
            L_0x006e:
                boolean r6 = r3 instanceof android.widget.FrameLayout.LayoutParams
                if (r6 == 0) goto L_0x007f
                r6 = r3
                android.widget.FrameLayout$LayoutParams r6 = (android.widget.FrameLayout.LayoutParams) r6
                r6.gravity = r7
                int[] r0 = r0.getLocationInWindow()
                r0 = r0[r2]
                r6.topMargin = r0
            L_0x007f:
                r5.setLayoutParams(r3)
                if (r4 == 0) goto L_0x008c
                we.j2 r0 = new we.j2
                r0.<init>(r4, r5, r1)
                r5.setOnClickListener(r0)
            L_0x008c:
                r1.show()
            L_0x008f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: we.i2.c.run():void");
        }
    }

    private i2() {
    }

    /* access modifiers changed from: private */
    public final void e(Snackbar snackbar) {
        boolean z10;
        if (g0.b(snackbar.getView()).top == 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) snackbar.getView().getLayoutParams();
            layoutParams.topMargin = snackbar.getContext().getResources().getDimensionPixelSize(snackbar.getContext().getResources().getIdentifier("status_bar_height", "dimen", "android"));
            snackbar.getView().setLayoutParams(layoutParams);
            snackbar.getView().invalidate();
        }
    }

    public static final void f(@NotNull RecyclerView recyclerView) {
        if (recyclerView.getItemDecorationCount() > 0) {
            int itemDecorationCount = recyclerView.getItemDecorationCount();
            while (true) {
                itemDecorationCount--;
                if (-1 < itemDecorationCount) {
                    recyclerView.removeItemDecorationAt(itemDecorationCount);
                } else {
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean h(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            f28687a.n(view, true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            f28687a.n(view, false);
        }
        return false;
    }

    public static final void i(Snackbar snackbar) {
        if (snackbar != null) {
            if (snackbar.isShown()) {
                snackbar.getView().setVisibility(8);
            }
            snackbar.dismiss();
        }
    }

    public static final int j(@NotNull Resources resources, int i10) {
        if (Build.VERSION.SDK_INT >= 23) {
            return resources.getColor(i10, (Resources.Theme) null);
        }
        return resources.getColor(i10);
    }

    public static final void l(View view) {
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static final MfWebView m(@NotNull MfWebView mfWebView, @NotNull Context context, Fragment fragment) {
        com.pokerstars.casinog.views.c cVar;
        ViewParent parent = mfWebView.getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            mfWebView.destroy();
            return null;
        }
        String lastUrl = mfWebView.getLastUrl();
        WebChromeClient lastWebChromeClient = mfWebView.getLastWebChromeClient();
        com.pokerstars.casinog.views.c lastWebViewClient = mfWebView.getLastWebViewClient();
        MfWebView.b webViewCrashListener = mfWebView.getWebViewCrashListener();
        ViewGroup viewGroup = (ViewGroup) parent;
        int indexOfChild = viewGroup.indexOfChild(mfWebView);
        viewGroup.removeView(mfWebView);
        mfWebView.destroy();
        if (parent instanceof RecyclerView) {
            return null;
        }
        int i10 = m1.webView;
        if (lastWebViewClient == null) {
            cVar = k2.c(fragment, true, new a(mfWebView));
        } else {
            cVar = lastWebViewClient;
        }
        MfWebView mfWebView2 = new MfWebView(context, i10, lastWebChromeClient, cVar, true);
        mfWebView2.setWebViewCrashListener(webViewCrashListener);
        viewGroup.addView(mfWebView2, indexOfChild);
        mfWebView2.loadUrl(lastUrl);
        viewGroup.invalidate();
        return mfWebView2;
    }

    private final void n(View view, boolean z10) {
        while (view.getParent() != null && (view.getParent() instanceof View)) {
            if ((view.getParent() instanceof ScrollView) || (view.getParent() instanceof NestedScrollView)) {
                view.getParent().requestDisallowInterceptTouchEvent(z10);
            }
            view = (View) view.getParent();
        }
    }

    public static final boolean o(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        return ViewUtils.safeAddOnGlobalLayoutListener(view, onGlobalLayoutListener);
    }

    public static final boolean p(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        return ViewUtils.safeRemoveOnGlobalLayoutListener(view, onGlobalLayoutListener);
    }

    public static final ViewTreeObserver q(View view) {
        return ViewUtils.safeViewTreeObserver(view);
    }

    public static final void s(View view) {
        boolean z10;
        View view2;
        TextView textView;
        String k10 = q.f39874p0.c().k();
        if (k10 == null || k10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (view != null) {
                view2 = view.findViewById(m1.buyInWarningLayout);
            } else {
                view2 = null;
            }
            if (view2 != null) {
                view2.setVisibility(0);
            }
            if (view != null && (textView = (TextView) view.findViewById(m1.buyinWarningText)) != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setText(p1.n(k10));
            }
        }
    }

    @NotNull
    public static final Snackbar u(@NotNull View view, @NotNull CharSequence charSequence, int i10, boolean z10, boolean z11) {
        int i11;
        int i12;
        Snackbar make = Snackbar.make(view, charSequence, i10);
        if (z11) {
            i11 = k1.bg_rounded_red;
        } else {
            i11 = k1.bg_rounded_accent;
        }
        View view2 = make.getView();
        view2.setBackgroundResource(i11);
        View findViewById = view2.findViewById(R.id.snackbar_action);
        if (findViewById instanceof TextView) {
            if (z11) {
                i12 = j1.f26666b;
            } else {
                i12 = j1.white;
            }
            ((TextView) findViewById).setTextColor(h.d(make.getContext().getResources(), i12, (Resources.Theme) null));
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
        layoutParams.gravity = 49;
        view2.setLayoutParams(layoutParams);
        view2.setVisibility(4);
        if (z10) {
            make.setAction((CharSequence) z2.r("TXTCLI_Close", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), (View.OnClickListener) new g2(make));
        }
        make.addCallback(new b(make));
        make.show();
        return make;
    }

    /* access modifiers changed from: private */
    public static final void v(Snackbar snackbar, View view) {
        snackbar.getView().setVisibility(8);
        snackbar.dismiss();
    }

    public static final void w(@NotNull CharSequence charSequence, @NotNull String str, View.OnClickListener onClickListener) {
        if (PlatformApplication.getInstance().isStarted() && g3.f31177a.t()) {
            g3.Q(new c(charSequence, str, onClickListener), (Navigator.OnCompletedListener) null, 2, (Object) null);
        }
    }

    public static /* synthetic */ void x(CharSequence charSequence, String str, View.OnClickListener onClickListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "alert-snackbar-style";
        }
        if ((i10 & 4) != 0) {
            onClickListener = null;
        }
        w(charSequence, str, onClickListener);
    }

    /* access modifiers changed from: private */
    public static final void z(Button button) {
        button.setPressed(false);
    }

    public final void g(View view) {
        if (view != null) {
            view.setOnTouchListener(new h2());
        }
    }

    public final void k(View view, @NotNull Activity activity) {
        if (view != null) {
            g gVar = new g(activity.getWindow());
            n0.J0(view, gVar);
            n0.S0(view, gVar);
        }
    }

    public final void r(TextView textView, CharSequence charSequence) {
        boolean z10;
        if (textView != null) {
            if (charSequence == null || charSequence.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                textView.setVisibility(8);
                return;
            }
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }

    public final void t(View view) {
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        }
    }

    public final void y(Button button) {
        if (button != null) {
            button.getBackground().setHotspot((float) (button.getWidth() / 2), (float) (button.getHeight() / 2));
            button.setPressed(true);
            button.postDelayed(new f2(button), 50);
            button.callOnClick();
        }
    }
}
