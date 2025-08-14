package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.view.menu.m;
import androidx.core.view.e;
import androidx.core.view.n0;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private final Context f975a;

    /* renamed from: b  reason: collision with root package name */
    private final g f976b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f977c;

    /* renamed from: d  reason: collision with root package name */
    private final int f978d;

    /* renamed from: e  reason: collision with root package name */
    private final int f979e;

    /* renamed from: f  reason: collision with root package name */
    private View f980f;

    /* renamed from: g  reason: collision with root package name */
    private int f981g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f982h;

    /* renamed from: i  reason: collision with root package name */
    private m.a f983i;

    /* renamed from: j  reason: collision with root package name */
    private k f984j;

    /* renamed from: k  reason: collision with root package name */
    private PopupWindow.OnDismissListener f985k;

    /* renamed from: l  reason: collision with root package name */
    private final PopupWindow.OnDismissListener f986l;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        public void onDismiss() {
            l.this.e();
        }
    }

    @RequiresApi
    static class b {
        static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public l(@NonNull Context context, @NonNull g gVar, @NonNull View view, boolean z10, int i10) {
        this(context, gVar, view, z10, i10, 0);
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [androidx.appcompat.view.menu.m, androidx.appcompat.view.menu.k] */
    /* JADX WARNING: type inference failed for: r7v1, types: [androidx.appcompat.view.menu.q] */
    /* JADX WARNING: type inference failed for: r1v13, types: [androidx.appcompat.view.menu.d] */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private androidx.appcompat.view.menu.k a() {
        /*
            r14 = this;
            android.content.Context r0 = r14.f975a
            java.lang.String r1 = "window"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r1 = new android.graphics.Point
            r1.<init>()
            androidx.appcompat.view.menu.l.b.a(r0, r1)
            int r0 = r1.x
            int r1 = r1.y
            int r0 = java.lang.Math.min(r0, r1)
            android.content.Context r1 = r14.f975a
            android.content.res.Resources r1 = r1.getResources()
            int r2 = c0.d.f8246c
            int r1 = r1.getDimensionPixelSize(r2)
            if (r0 < r1) goto L_0x002e
            r0 = 1
            goto L_0x002f
        L_0x002e:
            r0 = 0
        L_0x002f:
            if (r0 == 0) goto L_0x0042
            androidx.appcompat.view.menu.d r0 = new androidx.appcompat.view.menu.d
            android.content.Context r2 = r14.f975a
            android.view.View r3 = r14.f980f
            int r4 = r14.f978d
            int r5 = r14.f979e
            boolean r6 = r14.f977c
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x0054
        L_0x0042:
            androidx.appcompat.view.menu.q r0 = new androidx.appcompat.view.menu.q
            android.content.Context r8 = r14.f975a
            androidx.appcompat.view.menu.g r9 = r14.f976b
            android.view.View r10 = r14.f980f
            int r11 = r14.f978d
            int r12 = r14.f979e
            boolean r13 = r14.f977c
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13)
        L_0x0054:
            androidx.appcompat.view.menu.g r1 = r14.f976b
            r0.b(r1)
            android.widget.PopupWindow$OnDismissListener r1 = r14.f986l
            r0.k(r1)
            android.view.View r1 = r14.f980f
            r0.f(r1)
            androidx.appcompat.view.menu.m$a r1 = r14.f983i
            r0.setCallback(r1)
            boolean r1 = r14.f982h
            r0.h(r1)
            int r1 = r14.f981g
            r0.i(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.l.a():androidx.appcompat.view.menu.k");
    }

    private void l(int i10, int i11, boolean z10, boolean z11) {
        k c10 = c();
        c10.l(z11);
        if (z10) {
            if ((e.b(this.f981g, n0.F(this.f980f)) & 7) == 5) {
                i10 -= this.f980f.getWidth();
            }
            c10.j(i10);
            c10.m(i11);
            int i12 = (int) ((this.f975a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            c10.g(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        c10.show();
    }

    public void b() {
        if (d()) {
            this.f984j.dismiss();
        }
    }

    @NonNull
    public k c() {
        if (this.f984j == null) {
            this.f984j = a();
        }
        return this.f984j;
    }

    public boolean d() {
        k kVar = this.f984j;
        return kVar != null && kVar.a();
    }

    /* access modifiers changed from: protected */
    public void e() {
        this.f984j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f985k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(@NonNull View view) {
        this.f980f = view;
    }

    public void g(boolean z10) {
        this.f982h = z10;
        k kVar = this.f984j;
        if (kVar != null) {
            kVar.h(z10);
        }
    }

    public void h(int i10) {
        this.f981g = i10;
    }

    public void i(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.f985k = onDismissListener;
    }

    public void j(@Nullable m.a aVar) {
        this.f983i = aVar;
        k kVar = this.f984j;
        if (kVar != null) {
            kVar.setCallback(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f980f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i10, int i11) {
        if (d()) {
            return true;
        }
        if (this.f980f == null) {
            return false;
        }
        l(i10, i11, true, true);
        return true;
    }

    public l(@NonNull Context context, @NonNull g gVar, @NonNull View view, boolean z10, int i10, int i11) {
        this.f981g = 8388611;
        this.f986l = new a();
        this.f975a = context;
        this.f976b = gVar;
        this.f980f = view;
        this.f977c = z10;
        this.f978d = i10;
        this.f979e = i11;
    }
}
