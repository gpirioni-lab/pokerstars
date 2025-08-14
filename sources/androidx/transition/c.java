package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.n0;
import java.util.Map;

public class c extends n {

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f6904d = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: e  reason: collision with root package name */
    private static final Property<Drawable, PointF> f6905e = new b(PointF.class, "boundsOrigin");

    /* renamed from: f  reason: collision with root package name */
    private static final Property<k, PointF> f6906f = new C0105c(PointF.class, "topLeft");

    /* renamed from: g  reason: collision with root package name */
    private static final Property<k, PointF> f6907g = new d(PointF.class, "bottomRight");

    /* renamed from: h  reason: collision with root package name */
    private static final Property<View, PointF> f6908h = new e(PointF.class, "bottomRight");

    /* renamed from: i  reason: collision with root package name */
    private static final Property<View, PointF> f6909i = new f(PointF.class, "topLeft");

    /* renamed from: j  reason: collision with root package name */
    private static final Property<View, PointF> f6910j = new g(PointF.class, "position");

    /* renamed from: k  reason: collision with root package name */
    private static k f6911k = new k();

    /* renamed from: a  reason: collision with root package name */
    private int[] f6912a = new int[2];

    /* renamed from: b  reason: collision with root package name */
    private boolean f6913b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6914c = false;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f6915a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f6916b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f6917c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f6918d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f10) {
            this.f6915a = viewGroup;
            this.f6916b = bitmapDrawable;
            this.f6917c = view;
            this.f6918d = f10;
        }

        public void onAnimationEnd(Animator animator) {
            c0.b(this.f6915a).remove(this.f6916b);
            c0.g(this.f6917c, this.f6918d);
        }
    }

    static class b extends Property<Drawable, PointF> {

        /* renamed from: a  reason: collision with root package name */
        private Rect f6920a = new Rect();

        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f6920a);
            Rect rect = this.f6920a;
            return new PointF((float) rect.left, (float) rect.top);
        }

        /* renamed from: b */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f6920a);
            this.f6920a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f6920a);
        }
    }

    /* renamed from: androidx.transition.c$c  reason: collision with other inner class name */
    static class C0105c extends Property<k, PointF> {
        C0105c(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    static class d extends Property<k, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    static class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: b */
        public void set(View view, PointF pointF) {
            c0.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    static class f extends Property<View, PointF> {
        f(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: b */
        public void set(View view, PointF pointF) {
            c0.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    static class g extends Property<View, PointF> {
        g(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: b */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            c0.f(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f6921a;
        private k mViewBounds;

        h(k kVar) {
            this.f6921a = kVar;
            this.mViewBounds = kVar;
        }
    }

    class i extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f6923a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f6924b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Rect f6925c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f6926d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f6927e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f6928f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ int f6929g;

        i(View view, Rect rect, int i10, int i11, int i12, int i13) {
            this.f6924b = view;
            this.f6925c = rect;
            this.f6926d = i10;
            this.f6927e = i11;
            this.f6928f = i12;
            this.f6929g = i13;
        }

        public void onAnimationCancel(Animator animator) {
            this.f6923a = true;
        }

        public void onAnimationEnd(Animator animator) {
            if (!this.f6923a) {
                n0.C0(this.f6924b, this.f6925c);
                c0.f(this.f6924b, this.f6926d, this.f6927e, this.f6928f, this.f6929g);
            }
        }
    }

    class j extends o {

        /* renamed from: a  reason: collision with root package name */
        boolean f6931a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f6932b;

        j(ViewGroup viewGroup) {
            this.f6932b = viewGroup;
        }

        public void onTransitionCancel(@NonNull n nVar) {
            z.c(this.f6932b, false);
            this.f6931a = true;
        }

        public void onTransitionEnd(@NonNull n nVar) {
            if (!this.f6931a) {
                z.c(this.f6932b, false);
            }
            nVar.removeListener(this);
        }

        public void onTransitionPause(@NonNull n nVar) {
            z.c(this.f6932b, false);
        }

        public void onTransitionResume(@NonNull n nVar) {
            z.c(this.f6932b, true);
        }
    }

    private static class k {

        /* renamed from: a  reason: collision with root package name */
        private int f6934a;

        /* renamed from: b  reason: collision with root package name */
        private int f6935b;

        /* renamed from: c  reason: collision with root package name */
        private int f6936c;

        /* renamed from: d  reason: collision with root package name */
        private int f6937d;

        /* renamed from: e  reason: collision with root package name */
        private View f6938e;

        /* renamed from: f  reason: collision with root package name */
        private int f6939f;

        /* renamed from: g  reason: collision with root package name */
        private int f6940g;

        k(View view) {
            this.f6938e = view;
        }

        private void b() {
            c0.f(this.f6938e, this.f6934a, this.f6935b, this.f6936c, this.f6937d);
            this.f6939f = 0;
            this.f6940g = 0;
        }

        /* access modifiers changed from: package-private */
        public void a(PointF pointF) {
            this.f6936c = Math.round(pointF.x);
            this.f6937d = Math.round(pointF.y);
            int i10 = this.f6940g + 1;
            this.f6940g = i10;
            if (this.f6939f == i10) {
                b();
            }
        }

        /* access modifiers changed from: package-private */
        public void c(PointF pointF) {
            this.f6934a = Math.round(pointF.x);
            this.f6935b = Math.round(pointF.y);
            int i10 = this.f6939f + 1;
            this.f6939f = i10;
            if (i10 == this.f6940g) {
                b();
            }
        }
    }

    private boolean a(View view, View view2) {
        if (!this.f6914c) {
            return true;
        }
        u matchedTransitionValues = getMatchedTransitionValues(view, true);
        if (matchedTransitionValues == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == matchedTransitionValues.f7034b) {
            return true;
        }
        return false;
    }

    private void captureValues(u uVar) {
        View view = uVar.f7034b;
        if (n0.Z(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            uVar.f7033a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            uVar.f7033a.put("android:changeBounds:parent", uVar.f7034b.getParent());
            if (this.f6914c) {
                uVar.f7034b.getLocationInWindow(this.f6912a);
                uVar.f7033a.put("android:changeBounds:windowX", Integer.valueOf(this.f6912a[0]));
                uVar.f7033a.put("android:changeBounds:windowY", Integer.valueOf(this.f6912a[1]));
            }
            if (this.f6913b) {
                uVar.f7033a.put("android:changeBounds:clip", n0.x(view));
            }
        }
    }

    public void captureEndValues(@NonNull u uVar) {
        captureValues(uVar);
    }

    public void captureStartValues(@NonNull u uVar) {
        captureValues(uVar);
    }

    @Nullable
    public Animator createAnimator(@NonNull ViewGroup viewGroup, @Nullable u uVar, @Nullable u uVar2) {
        int i10;
        View view;
        Animator animator;
        ObjectAnimator objectAnimator;
        int i11;
        Rect rect;
        Rect rect2;
        ObjectAnimator objectAnimator2;
        u uVar3 = uVar;
        u uVar4 = uVar2;
        if (uVar3 == null || uVar4 == null) {
            return null;
        }
        Map<String, Object> map = uVar3.f7033a;
        Map<String, Object> map2 = uVar4.f7033a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = uVar4.f7034b;
        if (a(viewGroup2, viewGroup3)) {
            Rect rect3 = (Rect) uVar3.f7033a.get("android:changeBounds:bounds");
            Rect rect4 = (Rect) uVar4.f7033a.get("android:changeBounds:bounds");
            int i12 = rect3.left;
            int i13 = rect4.left;
            int i14 = rect3.top;
            int i15 = rect4.top;
            int i16 = rect3.right;
            int i17 = rect4.right;
            int i18 = rect3.bottom;
            int i19 = rect4.bottom;
            int i20 = i16 - i12;
            int i21 = i18 - i14;
            int i22 = i17 - i13;
            int i23 = i19 - i15;
            View view3 = view2;
            Rect rect5 = (Rect) uVar3.f7033a.get("android:changeBounds:clip");
            Rect rect6 = (Rect) uVar4.f7033a.get("android:changeBounds:clip");
            if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
                i10 = 0;
            } else {
                if (i12 == i13 && i14 == i15) {
                    i10 = 0;
                } else {
                    i10 = 1;
                }
                if (!(i16 == i17 && i18 == i19)) {
                    i10++;
                }
            }
            if ((rect5 != null && !rect5.equals(rect6)) || (rect5 == null && rect6 != null)) {
                i10++;
            }
            if (i10 <= 0) {
                return null;
            }
            Rect rect7 = rect6;
            Rect rect8 = rect5;
            if (!this.f6913b) {
                view = view3;
                c0.f(view, i12, i14, i16, i18);
                if (i10 == 2) {
                    if (i20 == i22 && i21 == i23) {
                        animator = f.a(view, f6910j, getPathMotion().getPath((float) i12, (float) i14, (float) i13, (float) i15));
                    } else {
                        k kVar = new k(view);
                        ObjectAnimator a10 = f.a(kVar, f6906f, getPathMotion().getPath((float) i12, (float) i14, (float) i13, (float) i15));
                        ObjectAnimator a11 = f.a(kVar, f6907g, getPathMotion().getPath((float) i16, (float) i18, (float) i17, (float) i19));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(new Animator[]{a10, a11});
                        animatorSet.addListener(new h(kVar));
                        animator = animatorSet;
                    }
                } else if (i12 == i13 && i14 == i15) {
                    animator = f.a(view, f6908h, getPathMotion().getPath((float) i16, (float) i18, (float) i17, (float) i19));
                } else {
                    animator = f.a(view, f6909i, getPathMotion().getPath((float) i12, (float) i14, (float) i13, (float) i15));
                }
            } else {
                view = view3;
                c0.f(view, i12, i14, Math.max(i20, i22) + i12, Math.max(i21, i23) + i14);
                if (i12 == i13 && i14 == i15) {
                    objectAnimator = null;
                } else {
                    objectAnimator = f.a(view, f6910j, getPathMotion().getPath((float) i12, (float) i14, (float) i13, (float) i15));
                }
                if (rect8 == null) {
                    i11 = 0;
                    rect = new Rect(0, 0, i20, i21);
                } else {
                    i11 = 0;
                    rect = rect8;
                }
                if (rect7 == null) {
                    rect2 = new Rect(i11, i11, i22, i23);
                } else {
                    rect2 = rect7;
                }
                if (!rect.equals(rect2)) {
                    n0.C0(view, rect);
                    k kVar2 = f6911k;
                    Object[] objArr = new Object[2];
                    objArr[i11] = rect;
                    objArr[1] = rect2;
                    ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", kVar2, objArr);
                    ofObject.addListener(new i(view, rect7, i13, i15, i17, i19));
                    objectAnimator2 = ofObject;
                } else {
                    objectAnimator2 = null;
                }
                animator = t.c(objectAnimator, objectAnimator2);
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                z.c(viewGroup4, true);
                addListener(new j(viewGroup4));
            }
            return animator;
        }
        int intValue = ((Integer) uVar3.f7033a.get("android:changeBounds:windowX")).intValue();
        int intValue2 = ((Integer) uVar3.f7033a.get("android:changeBounds:windowY")).intValue();
        int intValue3 = ((Integer) uVar4.f7033a.get("android:changeBounds:windowX")).intValue();
        int intValue4 = ((Integer) uVar4.f7033a.get("android:changeBounds:windowY")).intValue();
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        viewGroup.getLocationInWindow(this.f6912a);
        Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
        float c10 = c0.c(view2);
        c0.g(view2, 0.0f);
        c0.b(viewGroup).add(bitmapDrawable);
        g pathMotion = getPathMotion();
        int[] iArr = this.f6912a;
        int i24 = iArr[0];
        int i25 = iArr[1];
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, new PropertyValuesHolder[]{i.a(f6905e, pathMotion.getPath((float) (intValue - i24), (float) (intValue2 - i25), (float) (intValue3 - i24), (float) (intValue4 - i25)))});
        ofPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, c10));
        return ofPropertyValuesHolder;
    }

    @Nullable
    public String[] getTransitionProperties() {
        return f6904d;
    }
}
