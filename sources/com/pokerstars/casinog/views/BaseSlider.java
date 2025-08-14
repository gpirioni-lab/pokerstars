package com.pokerstars.casinog.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.content.res.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import ld.j1;
import ld.k1;
import org.jetbrains.annotations.NotNull;

public final class BaseSlider extends View {
    private LinkedList<d> A;
    private Drawable B;
    private Integer C;

    /* renamed from: a  reason: collision with root package name */
    private int f30459a;

    /* renamed from: b  reason: collision with root package name */
    private int f30460b;

    /* renamed from: c  reason: collision with root package name */
    private int f30461c;

    /* renamed from: d  reason: collision with root package name */
    private int f30462d;

    /* renamed from: e  reason: collision with root package name */
    private int f30463e;

    /* renamed from: f  reason: collision with root package name */
    private int f30464f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable f30465g;

    /* renamed from: h  reason: collision with root package name */
    private float f30466h;

    /* renamed from: i  reason: collision with root package name */
    private AccessibilityNodeProvider f30467i;

    /* renamed from: j  reason: collision with root package name */
    private a f30468j;

    /* renamed from: k  reason: collision with root package name */
    private b f30469k;

    /* renamed from: l  reason: collision with root package name */
    private int f30470l;

    /* renamed from: m  reason: collision with root package name */
    private int f30471m;

    /* renamed from: n  reason: collision with root package name */
    private int f30472n;

    /* renamed from: o  reason: collision with root package name */
    private int f30473o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public int f30474p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public int f30475q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f30476r;

    /* renamed from: s  reason: collision with root package name */
    private Drawable f30477s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f30478t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f30479u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final LinkedList<d> f30480v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f30481w;

    /* renamed from: x  reason: collision with root package name */
    private final int f30482x;

    /* renamed from: y  reason: collision with root package name */
    private float f30483y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final LinkedList<d> f30484z;

    public interface a {
        void b(@NotNull BaseSlider baseSlider, @NotNull d dVar, int i10, int i11);

        void c();
    }

    public interface b {
        void a(@NotNull BaseSlider baseSlider, @NotNull d dVar, int i10);

        void d(@NotNull BaseSlider baseSlider, @NotNull d dVar, int i10);
    }

    public static class c implements a, b {
        public void a(@NotNull BaseSlider baseSlider, @NotNull d dVar, int i10) {
        }

        public void d(@NotNull BaseSlider baseSlider, @NotNull d dVar, int i10) {
        }
    }

    public final class d {

        /* renamed from: a  reason: collision with root package name */
        private int f30485a;

        /* renamed from: b  reason: collision with root package name */
        private int f30486b;

        /* renamed from: c  reason: collision with root package name */
        private int f30487c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private String f30488d = "thumb";

        /* renamed from: e  reason: collision with root package name */
        private Drawable f30489e;

        /* renamed from: f  reason: collision with root package name */
        private Drawable f30490f;

        /* renamed from: g  reason: collision with root package name */
        private int f30491g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f30492h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f30493i = true;

        public d() {
            this.f30485a = BaseSlider.this.f30474p;
            int a10 = BaseSlider.this.f30475q;
            this.f30486b = a10;
            this.f30487c = a10;
        }

        public final int a() {
            return this.f30486b;
        }

        public final int b() {
            return this.f30485a;
        }

        public final int c() {
            return this.f30486b - (((BaseSlider.this.getThumbs().size() - 1) - BaseSlider.this.getThumbs().indexOf(this)) * BaseSlider.this.getStepsThumbsApart());
        }

        public final Drawable d() {
            return this.f30490f;
        }

        @NotNull
        public final String e() {
            return this.f30488d;
        }

        public final Drawable f() {
            return this.f30489e;
        }

        public final int g() {
            return this.f30491g;
        }

        public final int h() {
            return this.f30487c;
        }

        public final int i() {
            return this.f30487c;
        }

        public final boolean j() {
            return !this.f30492h && this.f30493i;
        }

        public final boolean k() {
            return this.f30492h;
        }

        @NotNull
        public final d l(int i10) {
            int i11 = this.f30485a;
            if (i10 < i11) {
                i10 = i11;
            }
            if (i10 > BaseSlider.this.f30475q) {
                i10 = BaseSlider.this.f30475q;
            }
            if (this.f30486b != i10) {
                this.f30486b = i10;
                if (this.f30487c > i10) {
                    this.f30487c = i10;
                    BaseSlider.this.invalidate();
                }
            }
            return this;
        }

        @NotNull
        public final d m(int i10) {
            int i11 = this.f30486b;
            if (i10 > i11) {
                i10 = i11;
            }
            if (i10 < BaseSlider.this.f30474p) {
                i10 = BaseSlider.this.f30474p;
            }
            if (this.f30485a != i10) {
                this.f30485a = i10;
                if (this.f30487c < i10) {
                    this.f30487c = i10;
                    BaseSlider.this.invalidate();
                }
            }
            return this;
        }

        @NotNull
        public final d n(Drawable drawable) {
            this.f30490f = drawable;
            return this;
        }

        @NotNull
        public final d o(@NotNull String str) {
            this.f30488d = str;
            return this;
        }

        @NotNull
        public final d p(@NotNull Drawable drawable) {
            this.f30489e = drawable;
            return this;
        }

        @NotNull
        public final d q(int i10) {
            this.f30491g = i10;
            return this;
        }

        @NotNull
        public final d r(int i10) {
            if (BaseSlider.this.getThumbs().contains(this)) {
                BaseSlider.L(BaseSlider.this, this, i10, false, 4, (Object) null);
            } else {
                this.f30487c = i10;
            }
            return this;
        }

        public final void s(int i10) {
            this.f30487c = i10;
        }
    }

    public final class e extends AccessibilityNodeProvider {

        /* renamed from: a  reason: collision with root package name */
        private final int f30495a = 16908349;

        /* renamed from: b  reason: collision with root package name */
        private final AccessibilityNodeInfo.AccessibilityAction f30496b = new AccessibilityNodeInfo.AccessibilityAction(16908349, (CharSequence) null);

        public e() {
        }

        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            if (i10 == -1) {
                AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(BaseSlider.this);
                BaseSlider.this.onInitializeAccessibilityNodeInfo(obtain);
                int size = BaseSlider.this.getThumbs().size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (obtain != null) {
                        obtain.addChild(BaseSlider.this, i11);
                    }
                }
                if (BaseSlider.this.getThumbs().size() != 1) {
                    return obtain;
                }
                if (obtain != null) {
                    obtain.setScrollable(true);
                }
                obtain.addAction(this.f30496b);
                obtain.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                obtain.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                return obtain;
            }
            d dVar = BaseSlider.this.getThumbs().get(i10);
            AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(BaseSlider.this, i10);
            if (obtain2 != null) {
                obtain2.setClassName(dVar.getClass().getName());
            }
            obtain2.setParent(BaseSlider.this);
            obtain2.setSource(BaseSlider.this, i10);
            obtain2.setContentDescription("Multi-Slider thumb no:" + i10);
            obtain2.addAction(this.f30496b);
            if (dVar.c() > dVar.i()) {
                obtain2.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            }
            if (dVar.c() > dVar.i()) {
                obtain2.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            }
            Drawable f10 = dVar.f();
            if (f10 != null) {
                int[] iArr = new int[2];
                BaseSlider.this.getLocationOnScreen(iArr);
                Rect copyBounds = f10.copyBounds();
                int i12 = copyBounds.top;
                int i13 = iArr[1];
                copyBounds.top = i12 + i13;
                int i14 = copyBounds.left;
                int i15 = iArr[0];
                copyBounds.left = i14 + i15;
                copyBounds.right += i15;
                copyBounds.bottom += i13;
                obtain2.setBoundsInScreen(copyBounds);
            }
            obtain2.setText(dVar.e() + ": " + dVar.i());
            obtain2.setEnabled(dVar.j());
            if (Build.VERSION.SDK_INT >= 24) {
                obtain2.setImportantForAccessibility(true);
            }
            obtain2.setVisibleToUser(true);
            obtain2.setScrollable(true);
            return obtain2;
        }

        @NotNull
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(@NotNull String str, int i10) {
            if (TextUtils.isEmpty(str)) {
                return r.j();
            }
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            ArrayList arrayList = null;
            if (i10 == -1) {
                int size = BaseSlider.this.getThumbs().size();
                ArrayList arrayList2 = null;
                for (int i11 = 0; i11 < size; i11++) {
                    if (s.W(BaseSlider.this.getThumbs().get(i11).e().toLowerCase(Locale.ROOT), lowerCase, false, 2, (Object) null)) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        AccessibilityNodeInfo createAccessibilityNodeInfo = createAccessibilityNodeInfo(i11);
                        if (createAccessibilityNodeInfo != null) {
                            arrayList2.add(createAccessibilityNodeInfo);
                        }
                    }
                }
                arrayList = arrayList2;
            } else if (s.W(BaseSlider.this.getThumbs().get(i10).e().toLowerCase(locale), lowerCase, false, 2, (Object) null)) {
                arrayList = new ArrayList();
                AccessibilityNodeInfo createAccessibilityNodeInfo2 = createAccessibilityNodeInfo(i10);
                if (createAccessibilityNodeInfo2 != null) {
                    arrayList.add(createAccessibilityNodeInfo2);
                }
            }
            if (arrayList == null) {
                return r.j();
            }
            return arrayList;
        }

        public boolean performAction(int i10, int i11, Bundle bundle) {
            if (i10 == -1 || i10 >= BaseSlider.this.getThumbs().size()) {
                return false;
            }
            d dVar = BaseSlider.this.getThumbs().get(i10);
            if (i11 == 4096) {
                dVar.r(dVar.i() + BaseSlider.this.getStep());
                return true;
            } else if (i11 == 8192) {
                dVar.r(dVar.i() - BaseSlider.this.getStep());
                return true;
            } else if (i11 != this.f30495a) {
                return false;
            } else {
                if (bundle != null) {
                    dVar.r(bundle.getInt("value"));
                }
                return true;
            }
        }
    }

    public BaseSlider(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    public BaseSlider(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30460b = 1;
        this.f30462d = h.d(getResources(), j1.starsGreyLight, (Resources.Theme) null);
        Resources resources = getResources();
        int i11 = j1.starsGreen;
        this.f30463e = h.d(resources, i11, (Resources.Theme) null);
        this.f30464f = h.d(getResources(), i11, (Resources.Theme) null);
        this.f30465g = androidx.core.content.a.getDrawable(getContext(), k1.ic_thumb);
        this.f30466h = 6.0f;
        this.f30479u = true;
        this.f30480v = new LinkedList<>();
        this.f30481w = true;
        this.f30484z = new LinkedList<>();
        this.B = androidx.core.content.a.getDrawable(getContext(), k1.black_pixel);
        this.f30478t = true;
        r(2);
        A(this.f30475q, true);
        C(this.f30474p, true);
        I(this.f30465g, this.B, (Drawable) null, (Drawable) null);
        Drawable drawable = this.f30465g;
        if (drawable != null) {
            setThumbOffset(drawable.getIntrinsicWidth() / 2);
        }
        y();
        this.f30482x = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f30478t = false;
    }

    public static /* synthetic */ BaseSlider F(BaseSlider baseSlider, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        return baseSlider.E(i10, z10);
    }

    private final void G(d dVar, Drawable drawable, int i10) {
        if (drawable != null) {
            dVar.n(n(drawable, i10));
        }
    }

    private final void H(d dVar, Drawable drawable, int i10) {
        Drawable drawable2;
        if (drawable != null) {
            Drawable f10 = dVar.f();
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable2 = n(constantState.newDrawable(), i10);
            } else {
                drawable2 = null;
            }
            if (drawable2 != null) {
                drawable2.setCallback(this);
                dVar.q(drawable.getIntrinsicWidth() / 2);
                if (!(f10 == null || (drawable2.getIntrinsicWidth() == f10.getIntrinsicWidth() && drawable2.getIntrinsicHeight() == f10.getIntrinsicHeight()))) {
                    requestLayout();
                }
                dVar.p(drawable2);
                invalidate();
                if (drawable2.isStateful()) {
                    drawable2.setState(getDrawableState());
                }
            }
        }
    }

    private final void I(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        Drawable drawable5;
        int i10;
        boolean z10;
        if (drawable != null && drawable2 != null) {
            Iterator<d> it = this.f30480v.iterator();
            int i11 = 0;
            int i12 = 0;
            while (it.hasNext()) {
                d next = it.next();
                i12++;
                Drawable f10 = next.f();
                if (f10 != null) {
                    if (f10 != drawable) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        f10 = null;
                    }
                    if (f10 != null) {
                        f10.setCallback((Drawable.Callback) null);
                    }
                }
                if (i12 == 1 && drawable3 != null) {
                    drawable5 = drawable3;
                } else if (i12 != 2 || drawable4 == null) {
                    i10 = this.f30463e;
                    drawable5 = drawable2;
                    G(next, drawable5, i10);
                    H(next, drawable, this.f30464f);
                    i11 = Math.max(i11, next.g());
                } else {
                    drawable5 = drawable4;
                }
                i10 = 0;
                G(next, drawable5, i10);
                H(next, drawable, this.f30464f);
                i11 = Math.max(i11, next.g());
            }
            setPadding(i11, getPaddingTop(), i11, getPaddingBottom());
        }
    }

    private final void J(Drawable drawable, Drawable drawable2, Drawable drawable3, float f10, int i10, int i11) {
        float f11;
        int i12;
        int available = getAvailable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (getScaleSize() > 0) {
            f11 = ((float) this.f30474p) / ((float) getScaleSize());
        } else {
            f11 = 0.0f;
        }
        float f12 = (float) available;
        int i13 = (int) (((f10 * f12) - (f11 * f12)) + 0.5f);
        if (i10 == Integer.MIN_VALUE) {
            Rect bounds = drawable.getBounds();
            int i14 = bounds.top;
            i12 = bounds.bottom;
            i10 = i14;
        } else {
            i12 = intrinsicHeight + i10;
        }
        if (t() && this.f30479u) {
            i13 = available - i13;
        }
        int i15 = i13 + i11;
        drawable.setBounds(i15, i10, intrinsicWidth + i15, i12);
        if (!t() || !this.f30479u) {
            available = 0;
        }
        if (drawable2 != null) {
            available = drawable2.getBounds().left;
        }
        if (drawable3 != null) {
            float f13 = (float) 2;
            int height = (int) ((((float) getHeight()) - getLineThickness()) / f13);
            int height2 = (int) ((((float) getHeight()) + getLineThickness()) / f13);
            if (!t() || !this.f30479u) {
                drawable3.setBounds(available, height, i15, height2);
            } else {
                drawable3.setBounds(i15, height, available + i11, height2);
            }
        }
        invalidate();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0049, code lost:
        if (r1.intValue() != r6) goto L_0x004b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized void K(com.pokerstars.casinog.views.BaseSlider.d r5, int r6, boolean r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            if (r5 == 0) goto L_0x000b
            android.graphics.drawable.Drawable r1 = r5.f()     // Catch:{ all -> 0x0009 }
            goto L_0x000c
        L_0x0009:
            r5 = move-exception
            goto L_0x0063
        L_0x000b:
            r1 = r0
        L_0x000c:
            if (r1 != 0) goto L_0x0010
            monitor-exit(r4)
            return
        L_0x0010:
            int r6 = r4.x(r5, r6)     // Catch:{ all -> 0x0009 }
            java.lang.Integer r1 = r4.C     // Catch:{ all -> 0x0009 }
            if (r1 != 0) goto L_0x0022
            int r1 = r5.i()     // Catch:{ all -> 0x0009 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0009 }
            r4.C = r1     // Catch:{ all -> 0x0009 }
        L_0x0022:
            int r1 = r5.h()     // Catch:{ all -> 0x0009 }
            if (r6 == r1) goto L_0x003c
            r5.s(r6)     // Catch:{ all -> 0x0009 }
            com.pokerstars.casinog.views.BaseSlider$a r1 = r4.f30468j     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x003c
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r2 = r4.f30480v     // Catch:{ all -> 0x0009 }
            int r2 = r2.indexOf(r5)     // Catch:{ all -> 0x0009 }
            int r3 = r5.h()     // Catch:{ all -> 0x0009 }
            r1.b(r4, r5, r2, r3)     // Catch:{ all -> 0x0009 }
        L_0x003c:
            if (r7 == 0) goto L_0x0052
            java.lang.Integer r1 = r4.C     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x0052
            if (r1 != 0) goto L_0x0045
            goto L_0x004b
        L_0x0045:
            int r1 = r1.intValue()     // Catch:{ all -> 0x0009 }
            if (r1 == r6) goto L_0x0052
        L_0x004b:
            com.pokerstars.casinog.views.BaseSlider$a r6 = r4.f30468j     // Catch:{ all -> 0x0009 }
            if (r6 == 0) goto L_0x0052
            r6.c()     // Catch:{ all -> 0x0009 }
        L_0x0052:
            if (r7 == 0) goto L_0x0056
            r4.C = r0     // Catch:{ all -> 0x0009 }
        L_0x0056:
            int r6 = r4.getWidth()     // Catch:{ all -> 0x0009 }
            int r7 = r4.getHeight()     // Catch:{ all -> 0x0009 }
            r4.M(r5, r6, r7)     // Catch:{ all -> 0x0009 }
            monitor-exit(r4)
            return
        L_0x0063:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.BaseSlider.K(com.pokerstars.casinog.views.BaseSlider$d, int, boolean):void");
    }

    static /* synthetic */ void L(BaseSlider baseSlider, d dVar, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        baseSlider.K(dVar, i10, z10);
    }

    private final void M(d dVar, int i10, int i11) {
        int i12;
        float f10;
        float f11;
        Drawable f12;
        Drawable f13;
        Drawable f14;
        d dVar2 = dVar;
        if (dVar2 == null || (f14 = dVar.f()) == null) {
            i12 = 0;
        } else {
            i12 = f14.getIntrinsicHeight();
        }
        int paddingTop = (i11 - getPaddingTop()) - getPaddingBottom();
        if (getScaleSize() <= 0 || dVar2 == null) {
            f10 = 0.0f;
        } else {
            f10 = ((float) dVar.h()) / ((float) getScaleSize());
        }
        Drawable drawable = null;
        int m02 = z.m0(this.f30480v, dVar2);
        if (m02 > 0) {
            drawable = this.f30480v.get(m02 - 1).f();
        }
        Drawable drawable2 = drawable;
        if (i12 > paddingTop) {
            if (!(dVar2 == null || (f13 = dVar.f()) == null)) {
                J(f13, drawable2, dVar.d(), f10, 0, m(dVar));
            }
            int i13 = (i12 - paddingTop) / 2;
            Drawable drawable3 = this.f30477s;
            if (drawable3 != null) {
                drawable3.setBounds(0, i13, (i10 - getPaddingRight()) - getPaddingLeft(), ((i11 - getPaddingBottom()) - i13) - getPaddingTop());
            }
        } else {
            Drawable drawable4 = this.f30477s;
            if (drawable4 != null) {
                float height = ((float) getHeight()) - getLineThickness();
                float f15 = (float) 2;
                drawable4.setBounds(0, (int) (height / f15), (i10 - getPaddingRight()) - getPaddingLeft(), (int) ((((float) getHeight()) + getLineThickness()) / f15));
            }
            int i14 = (paddingTop - i12) / 2;
            if (!(dVar2 == null || (f12 = dVar.f()) == null)) {
                J(f12, drawable2, dVar.d(), f10, i14, m(dVar));
            }
        }
        int size = this.f30480v.size();
        for (int i15 = m02 + 1; i15 < size; i15++) {
            int i16 = (paddingTop - i12) / 2;
            if (getScaleSize() > 0) {
                f11 = ((float) this.f30480v.get(i15).h()) / ((float) getScaleSize());
            } else {
                f11 = 0.0f;
            }
            Drawable f16 = this.f30480v.get(i15).f();
            if (f16 != null) {
                J(f16, this.f30480v.get(i15 - 1).f(), this.f30480v.get(i15).d(), f11, i16, m(this.f30480v.get(i15)));
            }
        }
    }

    private final void N(int i10, int i11) {
        int paddingRight = i10 - (getPaddingRight() + getPaddingLeft());
        float paddingTop = (float) (i11 - (getPaddingTop() + getPaddingBottom()));
        float f10 = (float) 2;
        int lineThickness = (int) ((paddingTop - getLineThickness()) / f10);
        int lineThickness2 = (int) ((paddingTop + getLineThickness()) / f10);
        Drawable drawable = this.f30477s;
        if (drawable != null) {
            drawable.setBounds(0, lineThickness, paddingRight, lineThickness2);
        }
    }

    private final void O() {
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f30477s;
        if (drawable != null) {
            if (!drawable.isStateful()) {
                drawable = null;
            }
            if (drawable != null) {
                drawable.setState(drawableState);
            }
        }
    }

    private final boolean e(d dVar, int i10) {
        if (this.f30480v.contains(dVar)) {
            return false;
        }
        if (dVar.f() == null) {
            H(dVar, this.f30465g, this.f30464f);
        }
        setPadding(Math.max(getPaddingLeft(), dVar.g()), getPaddingTop(), Math.max(getPaddingRight(), dVar.g()), getPaddingBottom());
        if (dVar.d() == null) {
            G(dVar, this.B, this.f30463e);
        }
        this.f30480v.add(i10, dVar);
        L(this, dVar, dVar.i(), false, 4, (Object) null);
        return true;
    }

    private final void g() {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    private final int getAvailable() {
        int i10;
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        if (this.f30480v.size() <= 0) {
            return width;
        }
        if (!t() || !this.f30479u) {
            i10 = m(this.f30480v.getLast());
        } else {
            i10 = m(this.f30480v.getFirst());
        }
        return width - i10;
    }

    private final float getLineThickness() {
        return TypedValue.applyDimension(1, this.f30466h, getResources().getDisplayMetrics());
    }

    private final int getScaleSize() {
        return this.f30475q - this.f30474p;
    }

    private final void h() {
        this.f30480v.clear();
        this.f30484z.clear();
        invalidate();
    }

    private final LinkedList<d> i(int i10) {
        LinkedList<d> linkedList = new LinkedList<>();
        int available = getAvailable() + 1;
        Iterator<d> it = this.f30480v.iterator();
        d dVar = null;
        while (it.hasNext()) {
            d next = it.next();
            Drawable f10 = next.f();
            if (f10 != null && next.j() && !this.f30484z.contains(next)) {
                int intrinsicWidth = i10 - f10.getIntrinsicWidth();
                int intrinsicWidth2 = f10.getIntrinsicWidth() + i10;
                if (f10.getBounds().centerX() >= intrinsicWidth && f10.getBounds().centerX() <= intrinsicWidth2) {
                    linkedList.add(next);
                } else if (Math.abs(f10.getBounds().centerX() - i10) <= available) {
                    if (Math.abs(f10.getBounds().centerX() - i10) == available) {
                        if (i10 <= getWidth() / 2) {
                        }
                    } else if (next.f() != null) {
                        available = Math.abs(f10.getBounds().centerX() - i10);
                    }
                    dVar = next;
                }
            }
        }
        if (linkedList.isEmpty() && dVar != null) {
            linkedList.add(dVar);
        }
        return linkedList;
    }

    private final d j(LinkedList<d> linkedList, MotionEvent motionEvent) {
        int i10;
        d dVar = null;
        if (linkedList != null && !linkedList.isEmpty()) {
            if (linkedList.getFirst().h() == p(motionEvent, linkedList.getFirst())) {
                return null;
            }
            Iterator<d> it = linkedList.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                d next = it.next();
                if (next.f() != null && next.j() && !this.f30484z.contains(next)) {
                    if (p(motionEvent, linkedList.getFirst()) > next.h()) {
                        i10 = this.f30475q;
                    } else {
                        i10 = this.f30474p;
                    }
                    int abs = Math.abs(next.h() - x(next, i10));
                    if (abs > i11) {
                        dVar = next;
                        i11 = abs;
                    }
                }
            }
        }
        return dVar;
    }

    private final d k(MotionEvent motionEvent) {
        LinkedList<d> linkedList = this.A;
        if (linkedList == null || linkedList.size() < 1) {
            return null;
        }
        if (linkedList.size() == 1) {
            return linkedList.getFirst();
        }
        return j(this.A, motionEvent);
    }

    private final int m(d dVar) {
        Drawable f10;
        int i10;
        int i11;
        if (!this.f30476r || dVar == null || (f10 = dVar.f()) == null) {
            return 0;
        }
        int indexOf = this.f30480v.indexOf(dVar);
        if (!t() || !this.f30479u) {
            if (indexOf == 0) {
                return 0;
            }
            i10 = m(this.f30480v.get(indexOf - 1));
            i11 = f10.getIntrinsicWidth();
        } else if (indexOf == this.f30480v.size() - 1) {
            return 0;
        } else {
            i10 = m(this.f30480v.get(indexOf + 1));
            i11 = f10.getIntrinsicWidth();
        }
        return i10 + i11;
    }

    private final Drawable n(Drawable drawable, int i10) {
        if (drawable == null || i10 == 0) {
            return drawable;
        }
        Drawable r10 = androidx.core.graphics.drawable.a.r(drawable.mutate());
        androidx.core.graphics.drawable.a.n(r10, i10);
        return r10;
    }

    private final int o(MotionEvent motionEvent, int i10, d dVar) {
        int i11;
        int width = getWidth();
        int available = getAvailable();
        int m10 = m(dVar);
        int x10 = (int) motionEvent.getX(i10);
        float f10 = (float) this.f30474p;
        float f11 = 1.0f;
        if (!t() || !this.f30479u) {
            if (x10 >= getPaddingLeft()) {
                if (x10 <= width - getPaddingRight()) {
                    f11 = ((float) ((x10 - getPaddingLeft()) - m10)) / ((float) available);
                    i11 = this.f30474p;
                    f10 = (float) i11;
                }
                return Math.round(f10 + (f11 * ((float) getScaleSize())));
            }
        } else if (x10 <= width - getPaddingRight()) {
            if (x10 >= getPaddingLeft()) {
                f11 = ((float) (((available - x10) + getPaddingLeft()) + m10)) / ((float) available);
                i11 = this.f30474p;
                f10 = (float) i11;
            }
            return Math.round(f10 + (f11 * ((float) getScaleSize())));
        }
        f11 = 0.0f;
        return Math.round(f10 + (f11 * ((float) getScaleSize())));
    }

    private final int p(MotionEvent motionEvent, d dVar) {
        return o(motionEvent, motionEvent.getActionIndex(), dVar);
    }

    private final boolean q() {
        return this.f30469k != null;
    }

    private final void r(int i10) {
        this.f30459a = 1;
        this.f30476r = false;
        this.f30474p = 0;
        this.f30475q = 100;
        this.f30470l = 24;
        this.f30471m = 48;
        this.f30472n = 24;
        this.f30473o = 48;
        for (int i11 = 0; i11 < i10; i11++) {
            LinkedList<d> linkedList = this.f30480v;
            d l10 = new d().m(this.f30474p).l(this.f30475q);
            linkedList.add(l10.o("thumb " + i11));
        }
    }

    private final boolean s() {
        ViewParent parent = getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    private final void setKeyProgressIncrement(int i10) {
        if (i10 < 0) {
            i10 = -i10;
        }
        this.f30460b = i10;
    }

    private final void setTrackDrawable(Drawable drawable) {
        boolean z10;
        Drawable drawable2 = this.f30477s;
        if (drawable2 == null || drawable == drawable2) {
            z10 = false;
        } else {
            if (drawable2 != null) {
                drawable2.setCallback((Drawable.Callback) null);
            }
            z10 = true;
        }
        if (drawable != null) {
            drawable.setCallback(this);
            int minimumHeight = drawable.getMinimumHeight();
            if (this.f30473o < minimumHeight) {
                this.f30473o = minimumHeight;
                requestLayout();
            }
        }
        this.f30477s = drawable;
        if (z10) {
            N(getWidth(), getHeight());
            O();
        }
    }

    private final boolean t() {
        return getLayoutDirection() == 1;
    }

    private final void u(d dVar) {
        b bVar;
        if (dVar != null) {
            this.f30484z.add(dVar);
            if (isPressed()) {
                drawableStateChanged();
            } else {
                setPressed(true);
            }
            if (q() && (bVar = this.f30469k) != null) {
                bVar.a(this, dVar, dVar.h());
            }
            g();
        }
    }

    private final void v() {
        b bVar;
        Iterator<d> it = this.f30484z.iterator();
        while (it.hasNext()) {
            d next = it.next();
            this.f30484z.remove(next);
            if (q() && (bVar = this.f30469k) != null) {
                bVar.d(this, next, next.h());
            }
        }
        setPressed(false);
    }

    private final void w(d dVar) {
        b bVar;
        if (dVar != null) {
            this.f30484z.remove(dVar);
            if (q() && (bVar = this.f30469k) != null) {
                bVar.d(this, dVar, dVar.h());
            }
            if (this.f30484z.size() == 0) {
                setPressed(false);
            } else {
                drawableStateChanged();
            }
        }
    }

    private final int x(d dVar, int i10) {
        Drawable drawable;
        if (dVar != null) {
            drawable = dVar.f();
        } else {
            drawable = null;
        }
        if (drawable == null) {
            return i10;
        }
        int indexOf = this.f30480v.indexOf(dVar);
        int i11 = indexOf + 1;
        if (this.f30480v.size() > i11 && i10 > this.f30480v.get(i11).h() - (this.f30461c * this.f30459a)) {
            i10 = this.f30480v.get(i11).h() - (this.f30461c * this.f30459a);
        }
        if (indexOf > 0) {
            int i12 = indexOf - 1;
            if (i10 < this.f30480v.get(i12).h() + (this.f30461c * this.f30459a)) {
                i10 = this.f30480v.get(i12).h() + (this.f30461c * this.f30459a);
            }
        }
        int i13 = this.f30474p;
        int i14 = this.f30459a;
        if ((i10 - i13) % i14 != 0) {
            i10 += i14 - ((i10 - i13) % i14);
        }
        if (i10 < dVar.b()) {
            i10 = dVar.b();
        }
        if (i10 > dVar.a()) {
            return dVar.a();
        }
        return i10;
    }

    private final void y() {
        if (!this.f30480v.isEmpty()) {
            if (this.f30480v.size() > 0) {
                this.f30480v.getFirst().r(this.f30474p);
            }
            if (this.f30480v.size() > 1) {
                this.f30480v.getLast().r(this.f30475q);
            }
            if (this.f30480v.size() > 2) {
                int size = (this.f30475q - this.f30474p) / (this.f30480v.size() - 1);
                int i10 = this.f30475q - size;
                for (int size2 = this.f30480v.size() - 2; size2 > 0; size2--) {
                    this.f30480v.get(size2).r(i10);
                    i10 -= size;
                }
            }
        }
    }

    private final void z(float f10, float f11, d dVar) {
        Drawable f12;
        Drawable background;
        if (dVar != null && (f12 = dVar.f()) != null && (background = getBackground()) != null) {
            background.setHotspot(f10, f11);
            Rect bounds = f12.getBounds();
            int paddingTop = getPaddingTop();
            background.setHotspotBounds(bounds.left, bounds.top + paddingTop, bounds.right, bounds.bottom + paddingTop);
        }
    }

    public final synchronized void A(int i10, boolean z10) {
        B(i10, z10, false);
    }

    public final synchronized void B(int i10, boolean z10, boolean z11) {
        if (i10 >= this.f30474p) {
            if (i10 != this.f30475q) {
                this.f30475q = i10;
                Iterator<d> it = this.f30480v.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    if (z10) {
                        next.l(i10);
                    } else if (next.a() > i10) {
                        next.l(i10);
                    }
                    if (next.h() > i10) {
                        L(this, next, i10, false, 4, (Object) null);
                    }
                }
                if (z11) {
                    y();
                }
                postInvalidate();
            }
            int i11 = this.f30460b;
            if (i11 == 0 || this.f30475q / i11 > 20) {
                setKeyProgressIncrement(Math.max(1, Math.round(((float) this.f30475q) / ((float) 20))));
            }
        } else {
            s0 s0Var = s0.f39155a;
            throw new IllegalArgumentException(String.format("setMax(%d) < Min(%d)", Arrays.copyOf(new Object[]{Integer.valueOf(i10), Integer.valueOf(this.f30474p)}, 2)));
        }
    }

    public final synchronized void C(int i10, boolean z10) {
        D(i10, z10, false);
    }

    public final synchronized void D(int i10, boolean z10, boolean z11) {
        if (i10 <= this.f30475q) {
            if (i10 != this.f30474p) {
                this.f30474p = i10;
                Iterator<d> it = this.f30480v.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    if (z10) {
                        next.m(i10);
                    } else if (next.b() < i10) {
                        next.m(i10);
                    }
                    if (next.h() < i10) {
                        L(this, next, i10, false, 4, (Object) null);
                    }
                }
                if (z11) {
                    y();
                }
                postInvalidate();
            }
            int i11 = this.f30460b;
            if (i11 == 0 || this.f30475q / i11 > 20) {
                setKeyProgressIncrement(Math.max(1, Math.round(((float) this.f30475q) / ((float) 20))));
            }
        } else {
            s0 s0Var = s0.f39155a;
            throw new IllegalArgumentException(String.format("setMin(%d) > Max(%d)", Arrays.copyOf(new Object[]{Integer.valueOf(i10), Integer.valueOf(this.f30475q)}, 2)));
        }
    }

    @NotNull
    public final BaseSlider E(int i10, boolean z10) {
        h();
        for (int i11 = 0; i11 < i10; i11++) {
            c(0);
        }
        if (z10) {
            y();
        }
        return this;
    }

    @NotNull
    public final d c(int i10) {
        d dVar = new d();
        d(dVar);
        dVar.r(i10);
        return dVar;
    }

    public final boolean d(@NotNull d dVar) {
        return e(dVar, this.f30480v.size());
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        synchronized (this.f30484z) {
            if (!this.f30484z.isEmpty()) {
                int[] drawableState = getDrawableState();
                Iterator<d> it = this.f30484z.iterator();
                while (it.hasNext()) {
                    Drawable f10 = it.next().f();
                    if (f10 != null) {
                        f10.setState(drawableState);
                    }
                }
                Iterator<d> it2 = this.f30480v.iterator();
                while (it2.hasNext()) {
                    d next = it2.next();
                    Drawable f11 = next.f();
                    if (f11 != null && !this.f30484z.contains(next) && f11.isStateful()) {
                        if (next.j()) {
                            f11.setState(new int[]{16842910, -16842919});
                        } else {
                            f11.setState(new int[]{-16842910});
                        }
                    }
                }
            } else {
                Iterator<d> it3 = this.f30480v.iterator();
                while (it3.hasNext()) {
                    d next2 = it3.next();
                    Drawable f12 = next2.f();
                    if (f12 != null && f12.isStateful()) {
                        if (next2.j()) {
                            f12.setState(new int[]{16842910, -16842919});
                        } else {
                            f12.setState(new int[]{-16842910});
                        }
                    }
                }
            }
            Unit unit = Unit.f39065a;
        }
        super.drawableStateChanged();
    }

    public final void f(@NotNull int[] iArr) {
        h();
        F(this, iArr.length, false, 2, (Object) null);
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            l(i10).s(iArr[i10]);
        }
    }

    @NotNull
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f30467i;
        if (accessibilityNodeProvider == null) {
            return new e();
        }
        return accessibilityNodeProvider;
    }

    public final int getMax() {
        return this.f30475q;
    }

    public final int getMin() {
        return this.f30474p;
    }

    public final int getRangeColor() {
        return this.f30463e;
    }

    public final int getStep() {
        return this.f30459a;
    }

    public final int getStepsThumbsApart() {
        return this.f30461c;
    }

    public final float getThickness() {
        return this.f30466h;
    }

    public final Drawable getThumbDrawable() {
        return this.f30465g;
    }

    @NotNull
    public final LinkedList<d> getThumbs() {
        return this.f30480v;
    }

    public final int getThumbsColor() {
        return this.f30464f;
    }

    public final int getTrackColor() {
        return this.f30462d;
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Iterator<d> it = this.f30480v.iterator();
        while (it.hasNext()) {
            Drawable f10 = it.next().f();
            if (f10 != null) {
                f10.jumpToCurrentState();
            }
        }
    }

    @NotNull
    public final d l(int i10) {
        return this.f30480v.get(i10);
    }

    /* access modifiers changed from: protected */
    public synchronized void onDraw(@NotNull Canvas canvas) {
        super.onDraw(canvas);
        int paddingStart = getPaddingStart();
        Drawable drawable = this.f30477s;
        if (drawable != null) {
            canvas.save();
            canvas.translate((float) paddingStart, (float) getPaddingTop());
            drawable.draw(canvas);
            canvas.restore();
        }
        Iterator<d> it = this.f30480v.iterator();
        while (it.hasNext()) {
            Drawable d10 = it.next().d();
            if (d10 != null) {
                canvas.save();
                canvas.translate((float) paddingStart, (float) (getPaddingTop() - getPaddingBottom()));
                d10.draw(canvas);
                canvas.restore();
            }
        }
        Iterator<d> it2 = this.f30480v.iterator();
        while (it2.hasNext()) {
            d next = it2.next();
            Drawable f10 = next.f();
            if (f10 != null && !next.k()) {
                canvas.save();
                canvas.translate((float) (paddingStart - next.g()), (float) getPaddingTop());
                f10.draw(canvas);
                canvas.restore();
            }
        }
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setClassName(BaseSlider.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    public synchronized void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        Iterator<d> it = this.f30480v.iterator();
        int i14 = 0;
        int i15 = 0;
        while (it.hasNext()) {
            Drawable f10 = it.next().f();
            if (f10 != null) {
                i14 = Math.max(f10.getIntrinsicHeight(), i14);
                i15 = Math.max(f10.getIntrinsicHeight(), i15);
            }
        }
        Drawable drawable = this.f30477s;
        if (drawable != null) {
            i12 = Math.max(this.f30470l, Math.min(this.f30471m, drawable.getIntrinsicWidth()));
            i13 = Math.max(i14, Math.max(i15, Math.max(this.f30472n, Math.min(this.f30473o, drawable.getIntrinsicHeight()))));
        } else {
            i13 = 0;
            i12 = 0;
        }
        setMeasuredDimension(View.resolveSizeAndState(i12 + getPaddingLeft() + getPaddingRight(), i10, 0), View.resolveSizeAndState(i13 + getPaddingTop() + getPaddingBottom(), i11, 0));
    }

    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        N(i10, i11);
        Iterator<d> it = this.f30480v.iterator();
        while (it.hasNext()) {
            M(it.next(), i10, i11);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00ec, code lost:
        if (r2 != 6) goto L_0x01c4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01a9  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01b0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(@org.jetbrains.annotations.NotNull android.view.MotionEvent r16) {
        /*
            r15 = this;
            r6 = r15
            r7 = r16
            boolean r0 = r6.f30481w
            r1 = 0
            if (r0 == 0) goto L_0x01c5
            boolean r0 = r15.isEnabled()
            if (r0 != 0) goto L_0x0010
            goto L_0x01c5
        L_0x0010:
            float r0 = r16.getX()
            int r8 = java.lang.Math.round(r0)
            float r0 = r16.getY()
            int r9 = java.lang.Math.round(r0)
            int r0 = r16.getActionIndex()
            int r2 = r16.getActionMasked()
            r3 = 6
            r4 = 2
            r5 = 5
            r10 = 0
            r11 = 1
            if (r2 == 0) goto L_0x008b
            int r2 = r16.getActionMasked()
            if (r2 != r5) goto L_0x0036
            goto L_0x008b
        L_0x0036:
            int r2 = r16.getActionMasked()
            if (r2 != r4) goto L_0x005c
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r2 = r6.A
            if (r2 == 0) goto L_0x004b
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x004b
            com.pokerstars.casinog.views.BaseSlider$d r2 = r15.k(r16)
            goto L_0x007a
        L_0x004b:
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r2 = r6.f30484z
            int r2 = r2.size()
            if (r2 <= r0) goto L_0x00dc
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r2 = r6.f30484z
            java.lang.Object r2 = r2.get(r0)
            com.pokerstars.casinog.views.BaseSlider$d r2 = (com.pokerstars.casinog.views.BaseSlider.d) r2
            goto L_0x007a
        L_0x005c:
            int r2 = r16.getActionMasked()
            if (r2 == r11) goto L_0x0068
            int r2 = r16.getActionMasked()
            if (r2 != r3) goto L_0x00dc
        L_0x0068:
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r2 = r6.A
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r12 = r6.f30484z
            int r12 = r12.size()
            if (r12 <= r0) goto L_0x007c
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r2 = r6.f30484z
            java.lang.Object r2 = r2.get(r0)
            com.pokerstars.casinog.views.BaseSlider$d r2 = (com.pokerstars.casinog.views.BaseSlider.d) r2
        L_0x007a:
            r12 = r2
            goto L_0x00dd
        L_0x007c:
            if (r2 == 0) goto L_0x00dc
            int r2 = r2.size()
            if (r2 <= 0) goto L_0x00dc
            com.pokerstars.casinog.views.BaseSlider$d r2 = r15.k(r16)
            r6.A = r10
            goto L_0x007a
        L_0x008b:
            float r2 = r7.getX(r0)
            int r2 = (int) r2
            java.util.LinkedList r2 = r15.i(r2)
            boolean r12 = r15.s()
            if (r12 == 0) goto L_0x00b7
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r12 = r6.f30484z
            int r12 = r12.size()
            if (r12 != 0) goto L_0x00b7
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r12 = r6.A
            if (r12 == 0) goto L_0x00b7
            if (r0 <= 0) goto L_0x00b7
            if (r12 == 0) goto L_0x00b1
            java.lang.Object r12 = r12.getFirst()
            com.pokerstars.casinog.views.BaseSlider$d r12 = (com.pokerstars.casinog.views.BaseSlider.d) r12
            goto L_0x00b2
        L_0x00b1:
            r12 = r10
        L_0x00b2:
            r15.u(r12)
            r6.A = r10
        L_0x00b7:
            boolean r12 = r2.isEmpty()
            if (r12 != 0) goto L_0x00dc
            int r12 = r2.size()
            if (r12 != r11) goto L_0x00da
            java.lang.Object r12 = r2.getFirst()
            com.pokerstars.casinog.views.BaseSlider$d r12 = (com.pokerstars.casinog.views.BaseSlider.d) r12
            boolean r13 = r15.s()
            if (r13 == 0) goto L_0x00dd
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r13 = r6.f30484z
            int r13 = r13.size()
            if (r13 != 0) goto L_0x00dd
            r6.A = r2
            goto L_0x00dd
        L_0x00da:
            r6.A = r2
        L_0x00dc:
            r12 = r10
        L_0x00dd:
            int r2 = r16.getActionMasked()
            if (r2 == 0) goto L_0x019b
            if (r2 == r11) goto L_0x017d
            if (r2 == r4) goto L_0x00f8
            r1 = 3
            if (r2 == r1) goto L_0x00f0
            if (r2 == r5) goto L_0x019b
            if (r2 == r3) goto L_0x017d
            goto L_0x01c4
        L_0x00f0:
            r15.v()
            r15.invalidate()
            goto L_0x01c4
        L_0x00f8:
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r2 = r6.f30484z
            boolean r2 = kotlin.collections.z.X(r2, r12)
            if (r2 == 0) goto L_0x0154
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r0 = r6.f30484z
            int r13 = r0.size()
            r14 = 0
        L_0x0107:
            if (r14 >= r13) goto L_0x014d
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r0 = r6.f30484z
            java.lang.Object r0 = r0.get(r14)
            com.pokerstars.casinog.views.BaseSlider$d r0 = (com.pokerstars.casinog.views.BaseSlider.d) r0
            android.graphics.drawable.Drawable r0 = r0.f()
            if (r0 == 0) goto L_0x012e
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r0 = r6.f30484z
            java.lang.Object r0 = r0.get(r14)
            com.pokerstars.casinog.views.BaseSlider$d r0 = (com.pokerstars.casinog.views.BaseSlider.d) r0
            android.graphics.drawable.Drawable r0 = r0.f()
            if (r0 == 0) goto L_0x012a
            android.graphics.Rect r0 = r0.getBounds()
            goto L_0x012b
        L_0x012a:
            r0 = r10
        L_0x012b:
            r15.invalidate(r0)
        L_0x012e:
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r0 = r6.f30484z
            java.lang.Object r0 = r0.get(r14)
            r1 = r0
            com.pokerstars.casinog.views.BaseSlider$d r1 = (com.pokerstars.casinog.views.BaseSlider.d) r1
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r0 = r6.f30484z
            java.lang.Object r0 = r0.get(r14)
            com.pokerstars.casinog.views.BaseSlider$d r0 = (com.pokerstars.casinog.views.BaseSlider.d) r0
            int r2 = r15.o(r7, r14, r0)
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r15
            L(r0, r1, r2, r3, r4, r5)
            int r14 = r14 + 1
            goto L_0x0107
        L_0x014d:
            float r0 = (float) r8
            float r1 = (float) r9
            r15.z(r0, r1, r12)
            goto L_0x01c4
        L_0x0154:
            float r0 = r7.getX(r0)
            float r1 = r6.f30483y
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r1 = r6.f30482x
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L_0x01c4
            r15.u(r12)
            r6.A = r10
            int r2 = r15.p(r7, r12)
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r15
            r1 = r12
            L(r0, r1, r2, r3, r4, r5)
            float r0 = (float) r8
            float r1 = (float) r9
            r15.z(r0, r1, r12)
            goto L_0x01c4
        L_0x017d:
            if (r12 == 0) goto L_0x0197
            int r0 = r15.p(r7, r12)
            r15.K(r12, r0, r11)
            float r0 = (float) r8
            float r1 = (float) r9
            r15.z(r0, r1, r12)
            boolean r0 = r15.isPressed()
            if (r0 != 0) goto L_0x0194
            r15.setPressed(r11)
        L_0x0194:
            r15.w(r12)
        L_0x0197:
            r15.invalidate()
            goto L_0x01c4
        L_0x019b:
            boolean r1 = r15.s()
            if (r1 == 0) goto L_0x01b0
            java.util.LinkedList<com.pokerstars.casinog.views.BaseSlider$d> r1 = r6.f30484z
            int r1 = r1.size()
            if (r1 != 0) goto L_0x01b0
            float r0 = r7.getX(r0)
            r6.f30483y = r0
            goto L_0x01c4
        L_0x01b0:
            r15.u(r12)
            int r2 = r15.p(r7, r12)
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r15
            r1 = r12
            L(r0, r1, r2, r3, r4, r5)
            float r0 = (float) r8
            float r1 = (float) r9
            r15.z(r0, r1, r12)
        L_0x01c4:
            return r11
        L_0x01c5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.BaseSlider.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final synchronized void setMax(int i10) {
        B(i10, true, false);
    }

    public final synchronized void setMin(int i10) {
        D(i10, true, false);
    }

    public final void setOnThumbValueChangeListener(@NotNull a aVar) {
        this.f30468j = aVar;
    }

    public final void setOnTrackingChangeListener(@NotNull b bVar) {
        this.f30469k = bVar;
    }

    public final void setRangeColor(int i10) {
        this.f30463e = i10;
        I(n(this.f30465g, this.f30464f), n(this.B, i10), (Drawable) null, (Drawable) null);
    }

    public final void setStep(int i10) {
        this.f30459a = i10;
    }

    public final void setStepsThumbsApart(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f30461c = i10;
    }

    public final void setThickness(float f10) {
        this.f30466h = f10;
    }

    public final void setThumbDrawable(Drawable drawable) {
        this.f30465g = drawable;
        I(n(this.f30465g, this.f30464f), n(this.B, this.f30463e), (Drawable) null, (Drawable) null);
    }

    public final void setThumbOffset(int i10) {
        Iterator<d> it = this.f30480v.iterator();
        while (it.hasNext()) {
            it.next().q(i10);
        }
        invalidate();
    }

    public final void setThumbsColor(int i10) {
        this.f30464f = i10;
        I(n(this.f30465g, i10), n(this.B, this.f30463e), (Drawable) null, (Drawable) null);
    }

    public final void setTrackColor(int i10) {
        this.f30462d = i10;
        setTrackDrawable(n(androidx.core.content.a.getDrawable(getContext(), k1.black_pixel), i10));
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(@NotNull Drawable drawable) {
        Iterator<d> it = this.f30480v.iterator();
        while (it.hasNext()) {
            d next = it.next();
            if (next.f() != null && drawable == next.f()) {
                return true;
            }
        }
        if (drawable == this.f30477s || super.verifyDrawable(drawable)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BaseSlider(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
