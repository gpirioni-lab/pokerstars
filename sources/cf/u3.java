package cf;

import ae.u;
import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.l2;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import le.a0;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.i;
import ze.m;

public final class u3 extends m {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f30087h = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final u f30088e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnLayoutChangeListener f30089f;

    /* renamed from: g  reason: collision with root package name */
    private int f30090g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public u3(@NotNull View view) {
        super(view);
        this.f30088e = u.a(view);
    }

    /* access modifiers changed from: private */
    public static final void A(u3 u3Var) {
        u3Var.itemView.requestLayout();
    }

    /* access modifiers changed from: private */
    public static final boolean B(View view, MotionEvent motionEvent) {
        Integer num;
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 1) {
            i.f28681a.a(view);
        }
        if (view != null) {
            return view.onTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void y(android.view.View r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.f30090g
            int r0 = r0 / r7
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            boolean r1 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            r2 = 0
            if (r1 == 0) goto L_0x000f
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            goto L_0x0010
        L_0x000f:
            r7 = r2
        L_0x0010:
            r1 = 0
            if (r7 == 0) goto L_0x0016
            int r7 = r7.leftMargin
            goto L_0x0017
        L_0x0016:
            r7 = 0
        L_0x0017:
            android.view.ViewGroup$LayoutParams r3 = r6.getLayoutParams()
            boolean r4 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L_0x0022
            r2 = r3
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
        L_0x0022:
            if (r2 == 0) goto L_0x0026
            int r1 = r2.rightMargin
        L_0x0026:
            int r7 = r7 + r1
            int r0 = r0 - r7
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            r7.height = r0
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            r6.width = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.u3.y(android.view.View, int):void");
    }

    /* access modifiers changed from: private */
    public static final void z(u3 u3Var, u uVar, int i10, View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int width = view.getWidth();
        int i19 = u3Var.f30090g;
        if (width != i19) {
            if (width == 0) {
                width = i19;
            }
            u3Var.f30090g = width;
            int n10 = q.n(l2.b(uVar.f20215b));
            for (int i20 = 0; i20 < n10; i20++) {
                u3Var.y(uVar.f20215b.getChildAt(i20), i10);
            }
            f0.M.post(new t3(u3Var));
        }
    }

    public void r() {
        this.f30088e.f20215b.removeOnLayoutChangeListener(this.f30089f);
        this.f30089f = null;
        super.r();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void u(Fragment fragment) {
        int i10;
        List<a0> list;
        u uVar = this.f30088e;
        JsonObject f10 = y7.f(p().c());
        boolean D = g0.D();
        if (D) {
            i10 = 3;
        } else {
            i10 = 4;
        }
        int r10 = w1.r(f10, "columns", i10);
        int i11 = g0.n().x;
        if (i11 == 0) {
            i11 = 400;
        } else if (!D) {
            i11 = c.a(((double) i11) / 1.5d);
        }
        this.f30090g = i11;
        uVar.f20215b.removeAllViews();
        List<a0> b10 = p().b();
        if (b10 != null) {
            list = new ArrayList<>();
            for (a0 next : b10) {
                if (next.g()) {
                    list.add(next);
                }
            }
        } else {
            list = r.j();
        }
        r3 r3Var = new r3(this, uVar, r10);
        this.f30089f = r3Var;
        uVar.f20215b.addOnLayoutChangeListener(r3Var);
        for (a0 d10 : list) {
            m mVar = m.f40873a;
            s g10 = mVar.g("widget-badge-item", uVar.f20215b);
            mVar.d(g10, d10, fragment);
            g10.itemView.setOnTouchListener(new s3());
            y(g10.itemView, r10);
            uVar.f20215b.addView(g10.itemView);
        }
    }
}
