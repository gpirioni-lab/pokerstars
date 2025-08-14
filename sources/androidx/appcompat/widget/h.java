package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.a;
import androidx.core.widget.c;

class h {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CheckedTextView f1298a;

    /* renamed from: b  reason: collision with root package name */
    private ColorStateList f1299b = null;

    /* renamed from: c  reason: collision with root package name */
    private PorterDuff.Mode f1300c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1301d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1302e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f1303f;

    h(@NonNull CheckedTextView checkedTextView) {
        this.f1298a = checkedTextView;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        Drawable a10 = c.a(this.f1298a);
        if (a10 == null) {
            return;
        }
        if (this.f1301d || this.f1302e) {
            Drawable mutate = a.r(a10).mutate();
            if (this.f1301d) {
                a.o(mutate, this.f1299b);
            }
            if (this.f1302e) {
                a.p(mutate, this.f1300c);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f1298a.getDrawableState());
            }
            this.f1298a.setCheckMarkDrawable(mutate);
        }
    }

    /* access modifiers changed from: package-private */
    public ColorStateList b() {
        return this.f1299b;
    }

    /* access modifiers changed from: package-private */
    public PorterDuff.Mode c() {
        return this.f1300c;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003e A[SYNTHETIC, Splitter:B:12:0x003e] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0061 A[Catch:{ all -> 0x0085 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0072 A[Catch:{ all -> 0x0085 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(@androidx.annotation.Nullable android.util.AttributeSet r10, int r11) {
        /*
            r9 = this;
            android.widget.CheckedTextView r0 = r9.f1298a
            android.content.Context r0 = r0.getContext()
            int[] r3 = c0.j.P0
            r8 = 0
            androidx.appcompat.widget.i2 r0 = androidx.appcompat.widget.i2.v(r0, r10, r3, r11, r8)
            android.widget.CheckedTextView r1 = r9.f1298a
            android.content.Context r2 = r1.getContext()
            android.content.res.TypedArray r5 = r0.r()
            r7 = 0
            r4 = r10
            r6 = r11
            androidx.core.view.n0.t0(r1, r2, r3, r4, r5, r6, r7)
            int r10 = c0.j.R0     // Catch:{ all -> 0x0085 }
            boolean r11 = r0.s(r10)     // Catch:{ all -> 0x0085 }
            if (r11 == 0) goto L_0x003b
            int r10 = r0.n(r10, r8)     // Catch:{ all -> 0x0085 }
            if (r10 == 0) goto L_0x003b
            android.widget.CheckedTextView r11 = r9.f1298a     // Catch:{ NotFoundException -> 0x003a }
            android.content.Context r1 = r11.getContext()     // Catch:{ NotFoundException -> 0x003a }
            android.graphics.drawable.Drawable r10 = d0.a.b(r1, r10)     // Catch:{ NotFoundException -> 0x003a }
            r11.setCheckMarkDrawable(r10)     // Catch:{ NotFoundException -> 0x003a }
            r10 = 1
            goto L_0x003c
        L_0x003a:
        L_0x003b:
            r10 = 0
        L_0x003c:
            if (r10 != 0) goto L_0x0059
            int r10 = c0.j.Q0     // Catch:{ all -> 0x0085 }
            boolean r11 = r0.s(r10)     // Catch:{ all -> 0x0085 }
            if (r11 == 0) goto L_0x0059
            int r10 = r0.n(r10, r8)     // Catch:{ all -> 0x0085 }
            if (r10 == 0) goto L_0x0059
            android.widget.CheckedTextView r11 = r9.f1298a     // Catch:{ all -> 0x0085 }
            android.content.Context r1 = r11.getContext()     // Catch:{ all -> 0x0085 }
            android.graphics.drawable.Drawable r10 = d0.a.b(r1, r10)     // Catch:{ all -> 0x0085 }
            r11.setCheckMarkDrawable(r10)     // Catch:{ all -> 0x0085 }
        L_0x0059:
            int r10 = c0.j.S0     // Catch:{ all -> 0x0085 }
            boolean r11 = r0.s(r10)     // Catch:{ all -> 0x0085 }
            if (r11 == 0) goto L_0x006a
            android.widget.CheckedTextView r11 = r9.f1298a     // Catch:{ all -> 0x0085 }
            android.content.res.ColorStateList r10 = r0.c(r10)     // Catch:{ all -> 0x0085 }
            androidx.core.widget.c.b(r11, r10)     // Catch:{ all -> 0x0085 }
        L_0x006a:
            int r10 = c0.j.T0     // Catch:{ all -> 0x0085 }
            boolean r11 = r0.s(r10)     // Catch:{ all -> 0x0085 }
            if (r11 == 0) goto L_0x0081
            android.widget.CheckedTextView r11 = r9.f1298a     // Catch:{ all -> 0x0085 }
            r1 = -1
            int r10 = r0.k(r10, r1)     // Catch:{ all -> 0x0085 }
            r1 = 0
            android.graphics.PorterDuff$Mode r10 = androidx.appcompat.widget.j1.e(r10, r1)     // Catch:{ all -> 0x0085 }
            androidx.core.widget.c.c(r11, r10)     // Catch:{ all -> 0x0085 }
        L_0x0081:
            r0.w()
            return
        L_0x0085:
            r10 = move-exception
            r0.w()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.h.d(android.util.AttributeSet, int):void");
    }

    /* access modifiers changed from: package-private */
    public void e() {
        if (this.f1303f) {
            this.f1303f = false;
            return;
        }
        this.f1303f = true;
        a();
    }

    /* access modifiers changed from: package-private */
    public void f(ColorStateList colorStateList) {
        this.f1299b = colorStateList;
        this.f1301d = true;
        a();
    }

    /* access modifiers changed from: package-private */
    public void g(@Nullable PorterDuff.Mode mode) {
        this.f1300c = mode;
        this.f1302e = true;
        a();
    }
}
