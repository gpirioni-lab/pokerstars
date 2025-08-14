package androidx.customview.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.n0;
import com.google.logging.type.LogSeverity;
import java.util.Arrays;

public class c {

    /* renamed from: x  reason: collision with root package name */
    private static final Interpolator f4966x = new a();

    /* renamed from: a  reason: collision with root package name */
    private int f4967a;

    /* renamed from: b  reason: collision with root package name */
    private int f4968b;

    /* renamed from: c  reason: collision with root package name */
    private int f4969c = -1;

    /* renamed from: d  reason: collision with root package name */
    private float[] f4970d;

    /* renamed from: e  reason: collision with root package name */
    private float[] f4971e;

    /* renamed from: f  reason: collision with root package name */
    private float[] f4972f;

    /* renamed from: g  reason: collision with root package name */
    private float[] f4973g;

    /* renamed from: h  reason: collision with root package name */
    private int[] f4974h;

    /* renamed from: i  reason: collision with root package name */
    private int[] f4975i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f4976j;

    /* renamed from: k  reason: collision with root package name */
    private int f4977k;

    /* renamed from: l  reason: collision with root package name */
    private VelocityTracker f4978l;

    /* renamed from: m  reason: collision with root package name */
    private float f4979m;

    /* renamed from: n  reason: collision with root package name */
    private float f4980n;

    /* renamed from: o  reason: collision with root package name */
    private int f4981o;

    /* renamed from: p  reason: collision with root package name */
    private final int f4982p;

    /* renamed from: q  reason: collision with root package name */
    private int f4983q;

    /* renamed from: r  reason: collision with root package name */
    private OverScroller f4984r;

    /* renamed from: s  reason: collision with root package name */
    private final C0062c f4985s;

    /* renamed from: t  reason: collision with root package name */
    private View f4986t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f4987u;

    /* renamed from: v  reason: collision with root package name */
    private final ViewGroup f4988v;

    /* renamed from: w  reason: collision with root package name */
    private final Runnable f4989w = new b();

    class a implements Interpolator {
        a() {
        }

        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            c.this.K(0);
        }
    }

    /* renamed from: androidx.customview.widget.c$c  reason: collision with other inner class name */
    public static abstract class C0062c {
        public int clampViewPositionHorizontal(@NonNull View view, int i10, int i11) {
            return 0;
        }

        public int clampViewPositionVertical(@NonNull View view, int i10, int i11) {
            return 0;
        }

        public int getOrderedChildIndex(int i10) {
            return i10;
        }

        public int getViewHorizontalDragRange(@NonNull View view) {
            return 0;
        }

        public int getViewVerticalDragRange(@NonNull View view) {
            return 0;
        }

        public void onEdgeDragStarted(int i10, int i11) {
        }

        public boolean onEdgeLock(int i10) {
            return false;
        }

        public void onEdgeTouched(int i10, int i11) {
        }

        public void onViewCaptured(@NonNull View view, int i10) {
        }

        public void onViewDragStateChanged(int i10) {
        }

        public void onViewPositionChanged(@NonNull View view, int i10, int i11, int i12, int i13) {
        }

        public void onViewReleased(@NonNull View view, float f10, float f11) {
        }

        public abstract boolean tryCaptureView(@NonNull View view, int i10);
    }

    private c(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull C0062c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (cVar != null) {
            this.f4988v = viewGroup;
            this.f4985s = cVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f4982p = i10;
            this.f4981o = i10;
            this.f4968b = viewConfiguration.getScaledTouchSlop();
            this.f4979m = (float) viewConfiguration.getScaledMaximumFlingVelocity();
            this.f4980n = (float) viewConfiguration.getScaledMinimumFlingVelocity();
            this.f4984r = new OverScroller(context, f4966x);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    private boolean D(int i10) {
        if (C(i10)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    private void G() {
        this.f4978l.computeCurrentVelocity(1000, this.f4979m);
        p(g(this.f4978l.getXVelocity(this.f4969c), this.f4980n, this.f4979m), g(this.f4978l.getYVelocity(this.f4969c), this.f4980n, this.f4979m));
    }

    private void H(float f10, float f11, int i10) {
        boolean c10 = c(f10, f11, i10, 1);
        if (c(f11, f10, i10, 4)) {
            c10 |= true;
        }
        if (c(f10, f11, i10, 2)) {
            c10 |= true;
        }
        if (c(f11, f10, i10, 8)) {
            c10 |= true;
        }
        if (c10) {
            int[] iArr = this.f4975i;
            iArr[i10] = iArr[i10] | c10;
            this.f4985s.onEdgeDragStarted(c10 ? 1 : 0, i10);
        }
    }

    private void I(float f10, float f11, int i10) {
        s(i10);
        float[] fArr = this.f4970d;
        this.f4972f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f4971e;
        this.f4973g[i10] = f11;
        fArr2[i10] = f11;
        this.f4974h[i10] = y((int) f10, (int) f11);
        this.f4977k |= 1 << i10;
    }

    private void J(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (D(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f4972f[pointerId] = x10;
                this.f4973g[pointerId] = y10;
            }
        }
    }

    private boolean c(float f10, float f11, int i10, int i11) {
        float abs = Math.abs(f10);
        float abs2 = Math.abs(f11);
        if ((this.f4974h[i10] & i11) != i11 || (this.f4983q & i11) == 0 || (this.f4976j[i10] & i11) == i11 || (this.f4975i[i10] & i11) == i11) {
            return false;
        }
        int i12 = this.f4968b;
        if (abs <= ((float) i12) && abs2 <= ((float) i12)) {
            return false;
        }
        if (abs < abs2 * 0.5f && this.f4985s.onEdgeLock(i11)) {
            int[] iArr = this.f4976j;
            iArr[i10] = iArr[i10] | i11;
            return false;
        } else if ((this.f4975i[i10] & i11) != 0 || abs <= ((float) this.f4968b)) {
            return false;
        } else {
            return true;
        }
    }

    private boolean f(View view, float f10, float f11) {
        boolean z10;
        boolean z11;
        if (view == null) {
            return false;
        }
        if (this.f4985s.getViewHorizontalDragRange(view) > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f4985s.getViewVerticalDragRange(view) > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 && z11) {
            int i10 = this.f4968b;
            if ((f10 * f10) + (f11 * f11) > ((float) (i10 * i10))) {
                return true;
            }
            return false;
        } else if (z10) {
            if (Math.abs(f10) > ((float) this.f4968b)) {
                return true;
            }
            return false;
        } else if (!z11 || Math.abs(f11) <= ((float) this.f4968b)) {
            return false;
        } else {
            return true;
        }
    }

    private float g(float f10, float f11, float f12) {
        float abs = Math.abs(f10);
        if (abs < f11) {
            return 0.0f;
        }
        return abs > f12 ? f10 > 0.0f ? f12 : -f12 : f10;
    }

    private int h(int i10, int i11, int i12) {
        int abs = Math.abs(i10);
        if (abs < i11) {
            return 0;
        }
        return abs > i12 ? i10 > 0 ? i12 : -i12 : i10;
    }

    private void i() {
        float[] fArr = this.f4970d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f4971e, 0.0f);
            Arrays.fill(this.f4972f, 0.0f);
            Arrays.fill(this.f4973g, 0.0f);
            Arrays.fill(this.f4974h, 0);
            Arrays.fill(this.f4975i, 0);
            Arrays.fill(this.f4976j, 0);
            this.f4977k = 0;
        }
    }

    private void j(int i10) {
        if (this.f4970d != null && C(i10)) {
            this.f4970d[i10] = 0.0f;
            this.f4971e[i10] = 0.0f;
            this.f4972f[i10] = 0.0f;
            this.f4973g[i10] = 0.0f;
            this.f4974h[i10] = 0;
            this.f4975i[i10] = 0;
            this.f4976j[i10] = 0;
            this.f4977k = (~(1 << i10)) & this.f4977k;
        }
    }

    private int k(int i10, int i11, int i12) {
        int i13;
        if (i10 == 0) {
            return 0;
        }
        int width = this.f4988v.getWidth();
        float f10 = (float) (width / 2);
        float q10 = f10 + (q(Math.min(1.0f, ((float) Math.abs(i10)) / ((float) width))) * f10);
        int abs = Math.abs(i11);
        if (abs > 0) {
            i13 = Math.round(Math.abs(q10 / ((float) abs)) * 1000.0f) * 4;
        } else {
            i13 = (int) (((((float) Math.abs(i10)) / ((float) i12)) + 1.0f) * 256.0f);
        }
        return Math.min(i13, LogSeverity.CRITICAL_VALUE);
    }

    private int l(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int h10 = h(i12, (int) this.f4980n, (int) this.f4979m);
        int h11 = h(i13, (int) this.f4980n, (int) this.f4979m);
        int abs = Math.abs(i10);
        int abs2 = Math.abs(i11);
        int abs3 = Math.abs(h10);
        int abs4 = Math.abs(h11);
        int i14 = abs3 + abs4;
        int i15 = abs + abs2;
        if (h10 != 0) {
            f11 = (float) abs3;
            f10 = (float) i14;
        } else {
            f11 = (float) abs;
            f10 = (float) i15;
        }
        float f14 = f11 / f10;
        if (h11 != 0) {
            f13 = (float) abs4;
            f12 = (float) i14;
        } else {
            f13 = (float) abs2;
            f12 = (float) i15;
        }
        float f15 = f13 / f12;
        return (int) ((((float) k(i10, h10, this.f4985s.getViewHorizontalDragRange(view))) * f14) + (((float) k(i11, h11, this.f4985s.getViewVerticalDragRange(view))) * f15));
    }

    public static c n(@NonNull ViewGroup viewGroup, float f10, @NonNull C0062c cVar) {
        c o10 = o(viewGroup, cVar);
        o10.f4968b = (int) (((float) o10.f4968b) * (1.0f / f10));
        return o10;
    }

    public static c o(@NonNull ViewGroup viewGroup, @NonNull C0062c cVar) {
        return new c(viewGroup.getContext(), viewGroup, cVar);
    }

    private void p(float f10, float f11) {
        this.f4987u = true;
        this.f4985s.onViewReleased(this.f4986t, f10, f11);
        this.f4987u = false;
        if (this.f4967a == 1) {
            K(0);
        }
    }

    private float q(float f10) {
        return (float) Math.sin((double) ((f10 - 0.5f) * 0.47123894f));
    }

    private void r(int i10, int i11, int i12, int i13) {
        int left = this.f4986t.getLeft();
        int top = this.f4986t.getTop();
        if (i12 != 0) {
            i10 = this.f4985s.clampViewPositionHorizontal(this.f4986t, i10, i12);
            n0.f0(this.f4986t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f4985s.clampViewPositionVertical(this.f4986t, i11, i13);
            n0.g0(this.f4986t, i11 - top);
        }
        int i15 = i11;
        if (i12 != 0 || i13 != 0) {
            this.f4985s.onViewPositionChanged(this.f4986t, i14, i15, i14 - left, i15 - top);
        }
    }

    private void s(int i10) {
        float[] fArr = this.f4970d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f4971e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f4972f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f4973g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f4974h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f4975i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f4976j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f4970d = fArr2;
            this.f4971e = fArr3;
            this.f4972f = fArr4;
            this.f4973g = fArr5;
            this.f4974h = iArr;
            this.f4975i = iArr2;
            this.f4976j = iArr3;
        }
    }

    private boolean u(int i10, int i11, int i12, int i13) {
        int left = this.f4986t.getLeft();
        int top = this.f4986t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f4984r.abortAnimation();
            K(0);
            return false;
        }
        this.f4984r.startScroll(left, top, i14, i15, l(this.f4986t, i14, i15, i12, i13));
        K(2);
        return true;
    }

    private int y(int i10, int i11) {
        int i12;
        if (i10 < this.f4988v.getLeft() + this.f4981o) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        if (i11 < this.f4988v.getTop() + this.f4981o) {
            i12 |= 4;
        }
        if (i10 > this.f4988v.getRight() - this.f4981o) {
            i12 |= 2;
        }
        if (i11 > this.f4988v.getBottom() - this.f4981o) {
            return i12 | 8;
        }
        return i12;
    }

    public int A() {
        return this.f4967a;
    }

    public boolean B(int i10, int i11) {
        return E(this.f4986t, i10, i11);
    }

    public boolean C(int i10) {
        return ((1 << i10) & this.f4977k) != 0;
    }

    public boolean E(@Nullable View view, int i10, int i11) {
        if (view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom()) {
            return true;
        }
        return false;
    }

    public void F(@NonNull MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f4978l == null) {
            this.f4978l = VelocityTracker.obtain();
        }
        this.f4978l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View t10 = t((int) x10, (int) y10);
            I(x10, y10, pointerId);
            R(t10, pointerId);
            int i12 = this.f4974h[pointerId];
            int i13 = this.f4983q;
            if ((i12 & i13) != 0) {
                this.f4985s.onEdgeTouched(i12 & i13, pointerId);
            }
        } else if (actionMasked == 1) {
            if (this.f4967a == 1) {
                G();
            }
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f4967a == 1) {
                    p(0.0f, 0.0f);
                }
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                I(x11, y11, pointerId2);
                if (this.f4967a == 0) {
                    R(t((int) x11, (int) y11), pointerId2);
                    int i14 = this.f4974h[pointerId2];
                    int i15 = this.f4983q;
                    if ((i14 & i15) != 0) {
                        this.f4985s.onEdgeTouched(i14 & i15, pointerId2);
                    }
                } else if (B((int) x11, (int) y11)) {
                    R(this.f4986t, pointerId2);
                }
            } else if (actionMasked == 6) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                if (this.f4967a == 1 && pointerId3 == this.f4969c) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (true) {
                        if (i11 >= pointerCount) {
                            i10 = -1;
                            break;
                        }
                        int pointerId4 = motionEvent.getPointerId(i11);
                        if (pointerId4 != this.f4969c) {
                            View t11 = t((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                            View view = this.f4986t;
                            if (t11 == view && R(view, pointerId4)) {
                                i10 = this.f4969c;
                                break;
                            }
                        }
                        i11++;
                    }
                    if (i10 == -1) {
                        G();
                    }
                }
                j(pointerId3);
            }
        } else if (this.f4967a != 1) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (i11 < pointerCount2) {
                int pointerId5 = motionEvent.getPointerId(i11);
                if (D(pointerId5)) {
                    float x12 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x12 - this.f4970d[pointerId5];
                    float f11 = y12 - this.f4971e[pointerId5];
                    H(f10, f11, pointerId5);
                    if (this.f4967a != 1) {
                        View t12 = t((int) x12, (int) y12);
                        if (f(t12, f10, f11) && R(t12, pointerId5)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i11++;
            }
            J(motionEvent);
        } else if (D(this.f4969c)) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f4969c);
            float x13 = motionEvent.getX(findPointerIndex);
            float y13 = motionEvent.getY(findPointerIndex);
            float[] fArr = this.f4972f;
            int i16 = this.f4969c;
            int i17 = (int) (x13 - fArr[i16]);
            int i18 = (int) (y13 - this.f4973g[i16]);
            r(this.f4986t.getLeft() + i17, this.f4986t.getTop() + i18, i17, i18);
            J(motionEvent);
        }
    }

    /* access modifiers changed from: package-private */
    public void K(int i10) {
        this.f4988v.removeCallbacks(this.f4989w);
        if (this.f4967a != i10) {
            this.f4967a = i10;
            this.f4985s.onViewDragStateChanged(i10);
            if (this.f4967a == 0) {
                this.f4986t = null;
            }
        }
    }

    public void L(int i10) {
        this.f4981o = i10;
    }

    public void M(int i10) {
        this.f4983q = i10;
    }

    public void N(float f10) {
        this.f4980n = f10;
    }

    public boolean O(int i10, int i11) {
        if (this.f4987u) {
            return u(i10, i11, (int) this.f4978l.getXVelocity(this.f4969c), (int) this.f4978l.getYVelocity(this.f4969c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00dd, code lost:
        if (r12 != r11) goto L_0x00e6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean P(@androidx.annotation.NonNull android.view.MotionEvent r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            int r2 = r17.getActionMasked()
            int r3 = r17.getActionIndex()
            if (r2 != 0) goto L_0x0011
            r16.a()
        L_0x0011:
            android.view.VelocityTracker r4 = r0.f4978l
            if (r4 != 0) goto L_0x001b
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r0.f4978l = r4
        L_0x001b:
            android.view.VelocityTracker r4 = r0.f4978l
            r4.addMovement(r1)
            r4 = 2
            r6 = 1
            if (r2 == 0) goto L_0x0104
            if (r2 == r6) goto L_0x00ff
            if (r2 == r4) goto L_0x0070
            r7 = 3
            if (r2 == r7) goto L_0x00ff
            r7 = 5
            if (r2 == r7) goto L_0x003c
            r4 = 6
            if (r2 == r4) goto L_0x0034
        L_0x0031:
            r5 = 0
            goto L_0x0135
        L_0x0034:
            int r1 = r1.getPointerId(r3)
            r0.j(r1)
            goto L_0x0031
        L_0x003c:
            int r2 = r1.getPointerId(r3)
            float r7 = r1.getX(r3)
            float r1 = r1.getY(r3)
            r0.I(r7, r1, r2)
            int r3 = r0.f4967a
            if (r3 != 0) goto L_0x0060
            int[] r1 = r0.f4974h
            r1 = r1[r2]
            int r3 = r0.f4983q
            r4 = r1 & r3
            if (r4 == 0) goto L_0x0031
            androidx.customview.widget.c$c r4 = r0.f4985s
            r1 = r1 & r3
            r4.onEdgeTouched(r1, r2)
            goto L_0x0031
        L_0x0060:
            if (r3 != r4) goto L_0x0031
            int r3 = (int) r7
            int r1 = (int) r1
            android.view.View r1 = r0.t(r3, r1)
            android.view.View r3 = r0.f4986t
            if (r1 != r3) goto L_0x0031
            r0.R(r1, r2)
            goto L_0x0031
        L_0x0070:
            float[] r2 = r0.f4970d
            if (r2 == 0) goto L_0x0031
            float[] r2 = r0.f4971e
            if (r2 != 0) goto L_0x0079
            goto L_0x0031
        L_0x0079:
            int r2 = r17.getPointerCount()
            r3 = 0
        L_0x007e:
            if (r3 >= r2) goto L_0x00fa
            int r4 = r1.getPointerId(r3)
            boolean r7 = r0.D(r4)
            if (r7 != 0) goto L_0x008c
            goto L_0x00f7
        L_0x008c:
            float r7 = r1.getX(r3)
            float r8 = r1.getY(r3)
            float[] r9 = r0.f4970d
            r9 = r9[r4]
            float r9 = r7 - r9
            float[] r10 = r0.f4971e
            r10 = r10[r4]
            float r10 = r8 - r10
            int r7 = (int) r7
            int r8 = (int) r8
            android.view.View r7 = r0.t(r7, r8)
            if (r7 == 0) goto L_0x00b0
            boolean r8 = r0.f(r7, r9, r10)
            if (r8 == 0) goto L_0x00b0
            r8 = 1
            goto L_0x00b1
        L_0x00b0:
            r8 = 0
        L_0x00b1:
            if (r8 == 0) goto L_0x00e6
            int r11 = r7.getLeft()
            int r12 = (int) r9
            int r13 = r11 + r12
            androidx.customview.widget.c$c r14 = r0.f4985s
            int r12 = r14.clampViewPositionHorizontal(r7, r13, r12)
            int r13 = r7.getTop()
            int r14 = (int) r10
            int r15 = r13 + r14
            androidx.customview.widget.c$c r5 = r0.f4985s
            int r5 = r5.clampViewPositionVertical(r7, r15, r14)
            androidx.customview.widget.c$c r14 = r0.f4985s
            int r14 = r14.getViewHorizontalDragRange(r7)
            androidx.customview.widget.c$c r15 = r0.f4985s
            int r15 = r15.getViewVerticalDragRange(r7)
            if (r14 == 0) goto L_0x00df
            if (r14 <= 0) goto L_0x00e6
            if (r12 != r11) goto L_0x00e6
        L_0x00df:
            if (r15 == 0) goto L_0x00fa
            if (r15 <= 0) goto L_0x00e6
            if (r5 != r13) goto L_0x00e6
            goto L_0x00fa
        L_0x00e6:
            r0.H(r9, r10, r4)
            int r5 = r0.f4967a
            if (r5 != r6) goto L_0x00ee
            goto L_0x00fa
        L_0x00ee:
            if (r8 == 0) goto L_0x00f7
            boolean r4 = r0.R(r7, r4)
            if (r4 == 0) goto L_0x00f7
            goto L_0x00fa
        L_0x00f7:
            int r3 = r3 + 1
            goto L_0x007e
        L_0x00fa:
            r16.J(r17)
            goto L_0x0031
        L_0x00ff:
            r16.a()
            goto L_0x0031
        L_0x0104:
            float r2 = r17.getX()
            float r3 = r17.getY()
            r5 = 0
            int r1 = r1.getPointerId(r5)
            r0.I(r2, r3, r1)
            int r2 = (int) r2
            int r3 = (int) r3
            android.view.View r2 = r0.t(r2, r3)
            android.view.View r3 = r0.f4986t
            if (r2 != r3) goto L_0x0125
            int r3 = r0.f4967a
            if (r3 != r4) goto L_0x0125
            r0.R(r2, r1)
        L_0x0125:
            int[] r2 = r0.f4974h
            r2 = r2[r1]
            int r3 = r0.f4983q
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0135
            androidx.customview.widget.c$c r4 = r0.f4985s
            r2 = r2 & r3
            r4.onEdgeTouched(r2, r1)
        L_0x0135:
            int r1 = r0.f4967a
            if (r1 != r6) goto L_0x013a
            r5 = 1
        L_0x013a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.c.P(android.view.MotionEvent):boolean");
    }

    public boolean Q(@NonNull View view, int i10, int i11) {
        this.f4986t = view;
        this.f4969c = -1;
        boolean u10 = u(i10, i11, 0, 0);
        if (!u10 && this.f4967a == 0 && this.f4986t != null) {
            this.f4986t = null;
        }
        return u10;
    }

    /* access modifiers changed from: package-private */
    public boolean R(View view, int i10) {
        if (view == this.f4986t && this.f4969c == i10) {
            return true;
        }
        if (view == null || !this.f4985s.tryCaptureView(view, i10)) {
            return false;
        }
        this.f4969c = i10;
        b(view, i10);
        return true;
    }

    public void a() {
        this.f4969c = -1;
        i();
        VelocityTracker velocityTracker = this.f4978l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4978l = null;
        }
    }

    public void b(@NonNull View view, int i10) {
        if (view.getParent() == this.f4988v) {
            this.f4986t = view;
            this.f4969c = i10;
            this.f4985s.onViewCaptured(view, i10);
            K(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f4988v + ")");
    }

    public boolean d(int i10) {
        int length = this.f4970d.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (e(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(int i10, int i11) {
        boolean z10;
        boolean z11;
        if (!C(i11)) {
            return false;
        }
        if ((i10 & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((i10 & 2) == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        float f10 = this.f4972f[i11] - this.f4970d[i11];
        float f11 = this.f4973g[i11] - this.f4971e[i11];
        if (z10 && z11) {
            int i12 = this.f4968b;
            if ((f10 * f10) + (f11 * f11) > ((float) (i12 * i12))) {
                return true;
            }
            return false;
        } else if (z10) {
            if (Math.abs(f10) > ((float) this.f4968b)) {
                return true;
            }
            return false;
        } else if (!z11 || Math.abs(f11) <= ((float) this.f4968b)) {
            return false;
        } else {
            return true;
        }
    }

    public boolean m(boolean z10) {
        if (this.f4967a == 2) {
            boolean computeScrollOffset = this.f4984r.computeScrollOffset();
            int currX = this.f4984r.getCurrX();
            int currY = this.f4984r.getCurrY();
            int left = currX - this.f4986t.getLeft();
            int top = currY - this.f4986t.getTop();
            if (left != 0) {
                n0.f0(this.f4986t, left);
            }
            if (top != 0) {
                n0.g0(this.f4986t, top);
            }
            if (!(left == 0 && top == 0)) {
                this.f4985s.onViewPositionChanged(this.f4986t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f4984r.getFinalX() && currY == this.f4984r.getFinalY()) {
                this.f4984r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z10) {
                    this.f4988v.post(this.f4989w);
                } else {
                    K(0);
                }
            }
        }
        if (this.f4967a == 2) {
            return true;
        }
        return false;
    }

    @Nullable
    public View t(int i10, int i11) {
        for (int childCount = this.f4988v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f4988v.getChildAt(this.f4985s.getOrderedChildIndex(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    @Nullable
    public View v() {
        return this.f4986t;
    }

    public int w() {
        return this.f4982p;
    }

    public int x() {
        return this.f4981o;
    }

    public int z() {
        return this.f4968b;
    }
}
