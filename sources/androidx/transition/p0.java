package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.n;

public abstract class p0 extends n {
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    private static final String[] sTransitionProperties = {PROPNAME_VISIBILITY, PROPNAME_PARENT};
    private int mMode = 3;

    class a extends o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f7005a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f7006b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f7007c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f7005a = viewGroup;
            this.f7006b = view;
            this.f7007c = view2;
        }

        public void onTransitionEnd(@NonNull n nVar) {
            this.f7007c.setTag(j.f6968a, (Object) null);
            z.a(this.f7005a).remove(this.f7006b);
            nVar.removeListener(this);
        }

        public void onTransitionPause(@NonNull n nVar) {
            z.a(this.f7005a).remove(this.f7006b);
        }

        public void onTransitionResume(@NonNull n nVar) {
            if (this.f7006b.getParent() == null) {
                z.a(this.f7005a).add(this.f7006b);
            } else {
                p0.this.cancel();
            }
        }
    }

    private static class b extends AnimatorListenerAdapter implements n.g {

        /* renamed from: a  reason: collision with root package name */
        private final View f7009a;

        /* renamed from: b  reason: collision with root package name */
        private final int f7010b;

        /* renamed from: c  reason: collision with root package name */
        private final ViewGroup f7011c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f7012d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f7013e;

        /* renamed from: f  reason: collision with root package name */
        boolean f7014f = false;

        b(View view, int i10, boolean z10) {
            this.f7009a = view;
            this.f7010b = i10;
            this.f7011c = (ViewGroup) view.getParent();
            this.f7012d = z10;
            b(true);
        }

        private void a() {
            if (!this.f7014f) {
                c0.h(this.f7009a, this.f7010b);
                ViewGroup viewGroup = this.f7011c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            b(false);
        }

        private void b(boolean z10) {
            ViewGroup viewGroup;
            if (this.f7012d && this.f7013e != z10 && (viewGroup = this.f7011c) != null) {
                this.f7013e = z10;
                z.c(viewGroup, z10);
            }
        }

        public void onAnimationCancel(Animator animator) {
            this.f7014f = true;
        }

        public void onAnimationEnd(Animator animator) {
            a();
        }

        public void onAnimationPause(Animator animator) {
            if (!this.f7014f) {
                c0.h(this.f7009a, this.f7010b);
            }
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationResume(Animator animator) {
            if (!this.f7014f) {
                c0.h(this.f7009a, 0);
            }
        }

        public void onAnimationStart(Animator animator) {
        }

        public void onTransitionCancel(@NonNull n nVar) {
        }

        public void onTransitionEnd(@NonNull n nVar) {
            a();
            nVar.removeListener(this);
        }

        public void onTransitionPause(@NonNull n nVar) {
            b(false);
        }

        public void onTransitionResume(@NonNull n nVar) {
            b(true);
        }

        public void onTransitionStart(@NonNull n nVar) {
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        boolean f7015a;

        /* renamed from: b  reason: collision with root package name */
        boolean f7016b;

        /* renamed from: c  reason: collision with root package name */
        int f7017c;

        /* renamed from: d  reason: collision with root package name */
        int f7018d;

        /* renamed from: e  reason: collision with root package name */
        ViewGroup f7019e;

        /* renamed from: f  reason: collision with root package name */
        ViewGroup f7020f;

        c() {
        }
    }

    public p0() {
    }

    private void captureValues(u uVar) {
        uVar.f7033a.put(PROPNAME_VISIBILITY, Integer.valueOf(uVar.f7034b.getVisibility()));
        uVar.f7033a.put(PROPNAME_PARENT, uVar.f7034b.getParent());
        int[] iArr = new int[2];
        uVar.f7034b.getLocationOnScreen(iArr);
        uVar.f7033a.put(PROPNAME_SCREEN_LOCATION, iArr);
    }

    private c getVisibilityChangeInfo(u uVar, u uVar2) {
        c cVar = new c();
        cVar.f7015a = false;
        cVar.f7016b = false;
        if (uVar == null || !uVar.f7033a.containsKey(PROPNAME_VISIBILITY)) {
            cVar.f7017c = -1;
            cVar.f7019e = null;
        } else {
            cVar.f7017c = ((Integer) uVar.f7033a.get(PROPNAME_VISIBILITY)).intValue();
            cVar.f7019e = (ViewGroup) uVar.f7033a.get(PROPNAME_PARENT);
        }
        if (uVar2 == null || !uVar2.f7033a.containsKey(PROPNAME_VISIBILITY)) {
            cVar.f7018d = -1;
            cVar.f7020f = null;
        } else {
            cVar.f7018d = ((Integer) uVar2.f7033a.get(PROPNAME_VISIBILITY)).intValue();
            cVar.f7020f = (ViewGroup) uVar2.f7033a.get(PROPNAME_PARENT);
        }
        if (uVar != null && uVar2 != null) {
            int i10 = cVar.f7017c;
            int i11 = cVar.f7018d;
            if (i10 == i11 && cVar.f7019e == cVar.f7020f) {
                return cVar;
            }
            if (i10 != i11) {
                if (i10 == 0) {
                    cVar.f7016b = false;
                    cVar.f7015a = true;
                } else if (i11 == 0) {
                    cVar.f7016b = true;
                    cVar.f7015a = true;
                }
            } else if (cVar.f7020f == null) {
                cVar.f7016b = false;
                cVar.f7015a = true;
            } else if (cVar.f7019e == null) {
                cVar.f7016b = true;
                cVar.f7015a = true;
            }
        } else if (uVar == null && cVar.f7018d == 0) {
            cVar.f7016b = true;
            cVar.f7015a = true;
        } else if (uVar2 == null && cVar.f7017c == 0) {
            cVar.f7016b = false;
            cVar.f7015a = true;
        }
        return cVar;
    }

    public void captureEndValues(@NonNull u uVar) {
        captureValues(uVar);
    }

    public void captureStartValues(@NonNull u uVar) {
        captureValues(uVar);
    }

    @Nullable
    public Animator createAnimator(@NonNull ViewGroup viewGroup, @Nullable u uVar, @Nullable u uVar2) {
        c visibilityChangeInfo = getVisibilityChangeInfo(uVar, uVar2);
        if (!visibilityChangeInfo.f7015a) {
            return null;
        }
        if (visibilityChangeInfo.f7019e == null && visibilityChangeInfo.f7020f == null) {
            return null;
        }
        if (visibilityChangeInfo.f7016b) {
            return onAppear(viewGroup, uVar, visibilityChangeInfo.f7017c, uVar2, visibilityChangeInfo.f7018d);
        }
        return onDisappear(viewGroup, uVar, visibilityChangeInfo.f7017c, uVar2, visibilityChangeInfo.f7018d);
    }

    public int getMode() {
        return this.mMode;
    }

    @Nullable
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public boolean isTransitionRequired(u uVar, u uVar2) {
        if (uVar == null && uVar2 == null) {
            return false;
        }
        if (uVar != null && uVar2 != null && uVar2.f7033a.containsKey(PROPNAME_VISIBILITY) != uVar.f7033a.containsKey(PROPNAME_VISIBILITY)) {
            return false;
        }
        c visibilityChangeInfo = getVisibilityChangeInfo(uVar, uVar2);
        if (!visibilityChangeInfo.f7015a) {
            return false;
        }
        if (visibilityChangeInfo.f7017c == 0 || visibilityChangeInfo.f7018d == 0) {
            return true;
        }
        return false;
    }

    public boolean isVisible(u uVar) {
        if (uVar == null) {
            return false;
        }
        int intValue = ((Integer) uVar.f7033a.get(PROPNAME_VISIBILITY)).intValue();
        View view = (View) uVar.f7033a.get(PROPNAME_PARENT);
        if (intValue != 0 || view == null) {
            return false;
        }
        return true;
    }

    public Animator onAppear(ViewGroup viewGroup, View view, u uVar, u uVar2) {
        return null;
    }

    public Animator onAppear(ViewGroup viewGroup, u uVar, int i10, u uVar2, int i11) {
        if ((this.mMode & 1) != 1 || uVar2 == null) {
            return null;
        }
        if (uVar == null) {
            View view = (View) uVar2.f7034b.getParent();
            if (getVisibilityChangeInfo(getMatchedTransitionValues(view, false), getTransitionValues(view, false)).f7015a) {
                return null;
            }
        }
        return onAppear(viewGroup, uVar2.f7034b, uVar, uVar2);
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, u uVar, u uVar2) {
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0089, code lost:
        if (r0.mCanRemoveViews != false) goto L_0x008b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.animation.Animator onDisappear(android.view.ViewGroup r18, androidx.transition.u r19, int r20, androidx.transition.u r21, int r22) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r21
            r4 = r22
            int r5 = r0.mMode
            r6 = 2
            r5 = r5 & r6
            r7 = 0
            if (r5 == r6) goto L_0x0012
            return r7
        L_0x0012:
            if (r2 != 0) goto L_0x0015
            return r7
        L_0x0015:
            android.view.View r5 = r2.f7034b
            if (r3 == 0) goto L_0x001c
            android.view.View r8 = r3.f7034b
            goto L_0x001d
        L_0x001c:
            r8 = r7
        L_0x001d:
            int r9 = androidx.transition.j.f6968a
            java.lang.Object r10 = r5.getTag(r9)
            android.view.View r10 = (android.view.View) r10
            r11 = 0
            r12 = 1
            if (r10 == 0) goto L_0x002d
            r8 = r7
            r13 = 1
            goto L_0x0095
        L_0x002d:
            if (r8 == 0) goto L_0x0040
            android.view.ViewParent r10 = r8.getParent()
            if (r10 != 0) goto L_0x0036
            goto L_0x0040
        L_0x0036:
            r10 = 4
            if (r4 != r10) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            if (r5 != r8) goto L_0x0045
        L_0x003c:
            r10 = r8
            r13 = 0
            r8 = r7
            goto L_0x0048
        L_0x0040:
            if (r8 == 0) goto L_0x0045
            r10 = r7
            r13 = 0
            goto L_0x0048
        L_0x0045:
            r8 = r7
            r10 = r8
            r13 = 1
        L_0x0048:
            if (r13 == 0) goto L_0x008f
            android.view.ViewParent r13 = r5.getParent()
            if (r13 != 0) goto L_0x0051
            goto L_0x008b
        L_0x0051:
            android.view.ViewParent r13 = r5.getParent()
            boolean r13 = r13 instanceof android.view.View
            if (r13 == 0) goto L_0x008f
            android.view.ViewParent r13 = r5.getParent()
            android.view.View r13 = (android.view.View) r13
            androidx.transition.u r14 = r0.getTransitionValues(r13, r12)
            androidx.transition.u r15 = r0.getMatchedTransitionValues(r13, r12)
            androidx.transition.p0$c r14 = r0.getVisibilityChangeInfo(r14, r15)
            boolean r14 = r14.f7015a
            if (r14 != 0) goto L_0x0074
            android.view.View r8 = androidx.transition.t.a(r1, r5, r13)
            goto L_0x008f
        L_0x0074:
            int r14 = r13.getId()
            android.view.ViewParent r13 = r13.getParent()
            if (r13 != 0) goto L_0x008f
            r13 = -1
            if (r14 == r13) goto L_0x008f
            android.view.View r13 = r1.findViewById(r14)
            if (r13 == 0) goto L_0x008f
            boolean r13 = r0.mCanRemoveViews
            if (r13 == 0) goto L_0x008f
        L_0x008b:
            r8 = r10
            r13 = 0
            r10 = r5
            goto L_0x0095
        L_0x008f:
            r13 = 0
            r16 = r10
            r10 = r8
            r8 = r16
        L_0x0095:
            if (r10 == 0) goto L_0x00e5
            if (r13 != 0) goto L_0x00c9
            java.util.Map<java.lang.String, java.lang.Object> r4 = r2.f7033a
            java.lang.String r7 = "android:visibility:screenLocation"
            java.lang.Object r4 = r4.get(r7)
            int[] r4 = (int[]) r4
            r7 = r4[r11]
            r4 = r4[r12]
            int[] r6 = new int[r6]
            r1.getLocationOnScreen(r6)
            r8 = r6[r11]
            int r7 = r7 - r8
            int r8 = r10.getLeft()
            int r7 = r7 - r8
            r10.offsetLeftAndRight(r7)
            r6 = r6[r12]
            int r4 = r4 - r6
            int r6 = r10.getTop()
            int r4 = r4 - r6
            r10.offsetTopAndBottom(r4)
            androidx.transition.x r4 = androidx.transition.z.a(r18)
            r4.add(r10)
        L_0x00c9:
            android.animation.Animator r2 = r0.onDisappear(r1, r10, r2, r3)
            if (r13 != 0) goto L_0x00e4
            if (r2 != 0) goto L_0x00d9
            androidx.transition.x r1 = androidx.transition.z.a(r18)
            r1.remove(r10)
            goto L_0x00e4
        L_0x00d9:
            r5.setTag(r9, r10)
            androidx.transition.p0$a r3 = new androidx.transition.p0$a
            r3.<init>(r1, r10, r5)
            r0.addListener(r3)
        L_0x00e4:
            return r2
        L_0x00e5:
            if (r8 == 0) goto L_0x0107
            int r5 = r8.getVisibility()
            androidx.transition.c0.h(r8, r11)
            android.animation.Animator r1 = r0.onDisappear(r1, r8, r2, r3)
            if (r1 == 0) goto L_0x0103
            androidx.transition.p0$b r2 = new androidx.transition.p0$b
            r2.<init>(r8, r4, r12)
            r1.addListener(r2)
            androidx.transition.a.a(r1, r2)
            r0.addListener(r2)
            goto L_0x0106
        L_0x0103:
            androidx.transition.c0.h(r8, r5)
        L_0x0106:
            return r1
        L_0x0107:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.p0.onDisappear(android.view.ViewGroup, androidx.transition.u, int, androidx.transition.u, int):android.animation.Animator");
    }

    public void setMode(int i10) {
        if ((i10 & -4) == 0) {
            this.mMode = i10;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @SuppressLint({"RestrictedApi"})
    public p0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f6978e);
        int g10 = androidx.core.content.res.n.g(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        obtainStyledAttributes.recycle();
        if (g10 != 0) {
            setMode(g10);
        }
    }
}
