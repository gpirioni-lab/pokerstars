package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.h2;
import androidx.core.view.n0;
import com.google.android.exoplayer2.C;

class r2 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: k  reason: collision with root package name */
    private static r2 f1474k;

    /* renamed from: l  reason: collision with root package name */
    private static r2 f1475l;

    /* renamed from: a  reason: collision with root package name */
    private final View f1476a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f1477b;

    /* renamed from: c  reason: collision with root package name */
    private final int f1478c;

    /* renamed from: d  reason: collision with root package name */
    private final Runnable f1479d = new p2(this);

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f1480e = new q2(this);

    /* renamed from: f  reason: collision with root package name */
    private int f1481f;

    /* renamed from: g  reason: collision with root package name */
    private int f1482g;

    /* renamed from: h  reason: collision with root package name */
    private s2 f1483h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1484i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1485j;

    private r2(View view, CharSequence charSequence) {
        this.f1476a = view;
        this.f1477b = charSequence;
        this.f1478c = h2.c(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f1476a.removeCallbacks(this.f1479d);
    }

    private void c() {
        this.f1485j = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        i(false);
    }

    private void f() {
        this.f1476a.postDelayed(this.f1479d, (long) ViewConfiguration.getLongPressTimeout());
    }

    private static void g(r2 r2Var) {
        r2 r2Var2 = f1474k;
        if (r2Var2 != null) {
            r2Var2.b();
        }
        f1474k = r2Var;
        if (r2Var != null) {
            r2Var.f();
        }
    }

    public static void h(View view, CharSequence charSequence) {
        r2 r2Var = f1474k;
        if (r2Var != null && r2Var.f1476a == view) {
            g((r2) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            r2 r2Var2 = f1475l;
            if (r2Var2 != null && r2Var2.f1476a == view) {
                r2Var2.d();
            }
            view.setOnLongClickListener((View.OnLongClickListener) null);
            view.setLongClickable(false);
            view.setOnHoverListener((View.OnHoverListener) null);
            return;
        }
        new r2(view, charSequence);
    }

    private boolean j(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (!this.f1485j && Math.abs(x10 - this.f1481f) <= this.f1478c && Math.abs(y10 - this.f1482g) <= this.f1478c) {
            return false;
        }
        this.f1481f = x10;
        this.f1482g = y10;
        this.f1485j = false;
        return true;
    }

    /* access modifiers changed from: package-private */
    public void d() {
        if (f1475l == this) {
            f1475l = null;
            s2 s2Var = this.f1483h;
            if (s2Var != null) {
                s2Var.c();
                this.f1483h = null;
                c();
                this.f1476a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1474k == this) {
            g((r2) null);
        }
        this.f1476a.removeCallbacks(this.f1480e);
    }

    /* access modifiers changed from: package-private */
    public void i(boolean z10) {
        long j10;
        int i10;
        long j11;
        if (n0.Y(this.f1476a)) {
            g((r2) null);
            r2 r2Var = f1475l;
            if (r2Var != null) {
                r2Var.d();
            }
            f1475l = this;
            this.f1484i = z10;
            s2 s2Var = new s2(this.f1476a.getContext());
            this.f1483h = s2Var;
            s2Var.e(this.f1476a, this.f1481f, this.f1482g, this.f1484i, this.f1477b);
            this.f1476a.addOnAttachStateChangeListener(this);
            if (this.f1484i) {
                j10 = 2500;
            } else {
                if ((n0.R(this.f1476a) & 1) == 1) {
                    j11 = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
                    i10 = ViewConfiguration.getLongPressTimeout();
                } else {
                    j11 = C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
                    i10 = ViewConfiguration.getLongPressTimeout();
                }
                j10 = j11 - ((long) i10);
            }
            this.f1476a.removeCallbacks(this.f1480e);
            this.f1476a.postDelayed(this.f1480e, j10);
        }
    }

    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1483h != null && this.f1484i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1476a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f1476a.isEnabled() && this.f1483h == null && j(motionEvent)) {
            g(this);
        }
        return false;
    }

    public boolean onLongClick(View view) {
        this.f1481f = view.getWidth() / 2;
        this.f1482g = view.getHeight() / 2;
        i(true);
        return true;
    }

    public void onViewAttachedToWindow(View view) {
    }

    public void onViewDetachedFromWindow(View view) {
        d();
    }
}
