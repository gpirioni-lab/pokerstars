package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.n;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class e extends i implements Animatable {

    /* renamed from: b  reason: collision with root package name */
    private c f7055b;

    /* renamed from: c  reason: collision with root package name */
    private Context f7056c;

    /* renamed from: d  reason: collision with root package name */
    private ArgbEvaluator f7057d;

    /* renamed from: e  reason: collision with root package name */
    d f7058e;

    /* renamed from: f  reason: collision with root package name */
    private Animator.AnimatorListener f7059f;

    /* renamed from: g  reason: collision with root package name */
    ArrayList<b> f7060g;

    /* renamed from: h  reason: collision with root package name */
    final Drawable.Callback f7061h;

    class a implements Drawable.Callback {
        a() {
        }

        public void invalidateDrawable(Drawable drawable) {
            e.this.invalidateSelf();
        }

        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            e.this.scheduleSelf(runnable, j10);
        }

        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            e.this.unscheduleSelf(runnable);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(e.this.f7060g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b) arrayList.get(i10)).onAnimationEnd(e.this);
            }
        }

        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(e.this.f7060g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b) arrayList.get(i10)).onAnimationStart(e.this);
            }
        }
    }

    private static class c extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        int f7064a;

        /* renamed from: b  reason: collision with root package name */
        j f7065b;

        /* renamed from: c  reason: collision with root package name */
        AnimatorSet f7066c;

        /* renamed from: d  reason: collision with root package name */
        ArrayList<Animator> f7067d;

        /* renamed from: e  reason: collision with root package name */
        androidx.collection.a<Animator, String> f7068e;

        public c(Context context, c cVar, Drawable.Callback callback, Resources resources) {
            if (cVar != null) {
                this.f7064a = cVar.f7064a;
                j jVar = cVar.f7065b;
                if (jVar != null) {
                    Drawable.ConstantState constantState = jVar.getConstantState();
                    if (resources != null) {
                        this.f7065b = (j) constantState.newDrawable(resources);
                    } else {
                        this.f7065b = (j) constantState.newDrawable();
                    }
                    j jVar2 = (j) this.f7065b.mutate();
                    this.f7065b = jVar2;
                    jVar2.setCallback(callback);
                    this.f7065b.setBounds(cVar.f7065b.getBounds());
                    this.f7065b.h(false);
                }
                ArrayList<Animator> arrayList = cVar.f7067d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f7067d = new ArrayList<>(size);
                    this.f7068e = new androidx.collection.a<>(size);
                    for (int i10 = 0; i10 < size; i10++) {
                        Animator animator = cVar.f7067d.get(i10);
                        Animator clone = animator.clone();
                        String str = cVar.f7068e.get(animator);
                        clone.setTarget(this.f7065b.d(str));
                        this.f7067d.add(clone);
                        this.f7068e.put(clone, str);
                    }
                    a();
                }
            }
        }

        public void a() {
            if (this.f7066c == null) {
                this.f7066c = new AnimatorSet();
            }
            this.f7066c.playTogether(this.f7067d);
        }

        public int getChangingConfigurations() {
            return this.f7064a;
        }

        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    e() {
        this((Context) null, (c) null, (Resources) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0049 A[Catch:{ XmlPullParserException -> 0x0063, IOException -> 0x005e }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0056 A[Catch:{ XmlPullParserException -> 0x0063, IOException -> 0x005e }] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.vectordrawable.graphics.drawable.e a(@androidx.annotation.NonNull android.content.Context r6, int r7) {
        /*
            java.lang.String r0 = "parser error"
            java.lang.String r1 = "AnimatedVDCompat"
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 24
            if (r2 < r3) goto L_0x0030
            androidx.vectordrawable.graphics.drawable.e r0 = new androidx.vectordrawable.graphics.drawable.e
            r0.<init>(r6)
            android.content.res.Resources r1 = r6.getResources()
            android.content.res.Resources$Theme r6 = r6.getTheme()
            android.graphics.drawable.Drawable r6 = androidx.core.content.res.h.f(r1, r7, r6)
            r0.f7072a = r6
            android.graphics.drawable.Drawable$Callback r7 = r0.f7061h
            r6.setCallback(r7)
            androidx.vectordrawable.graphics.drawable.e$d r6 = new androidx.vectordrawable.graphics.drawable.e$d
            android.graphics.drawable.Drawable r7 = r0.f7072a
            android.graphics.drawable.Drawable$ConstantState r7 = r7.getConstantState()
            r6.<init>(r7)
            r0.f7058e = r6
            return r0
        L_0x0030:
            android.content.res.Resources r2 = r6.getResources()
            android.content.res.XmlResourceParser r7 = r2.getXml(r7)     // Catch:{ XmlPullParserException -> 0x0063, IOException -> 0x005e }
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r7)     // Catch:{ XmlPullParserException -> 0x0063, IOException -> 0x005e }
        L_0x003c:
            int r3 = r7.next()     // Catch:{ XmlPullParserException -> 0x0063, IOException -> 0x005e }
            r4 = 2
            if (r3 == r4) goto L_0x0047
            r5 = 1
            if (r3 == r5) goto L_0x0047
            goto L_0x003c
        L_0x0047:
            if (r3 != r4) goto L_0x0056
            android.content.res.Resources r3 = r6.getResources()     // Catch:{ XmlPullParserException -> 0x0063, IOException -> 0x005e }
            android.content.res.Resources$Theme r4 = r6.getTheme()     // Catch:{ XmlPullParserException -> 0x0063, IOException -> 0x005e }
            androidx.vectordrawable.graphics.drawable.e r6 = b(r6, r3, r7, r2, r4)     // Catch:{ XmlPullParserException -> 0x0063, IOException -> 0x005e }
            return r6
        L_0x0056:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ XmlPullParserException -> 0x0063, IOException -> 0x005e }
            java.lang.String r7 = "No start tag found"
            r6.<init>(r7)     // Catch:{ XmlPullParserException -> 0x0063, IOException -> 0x005e }
            throw r6     // Catch:{ XmlPullParserException -> 0x0063, IOException -> 0x005e }
        L_0x005e:
            r6 = move-exception
            android.util.Log.e(r1, r0, r6)
            goto L_0x0067
        L_0x0063:
            r6 = move-exception
            android.util.Log.e(r1, r0, r6)
        L_0x0067:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.e.a(android.content.Context, int):androidx.vectordrawable.graphics.drawable.e");
    }

    public static e b(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        e eVar = new e(context);
        eVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return eVar;
    }

    @RequiresApi
    private static void d(@NonNull AnimatedVectorDrawable animatedVectorDrawable, @NonNull b bVar) {
        animatedVectorDrawable.registerAnimationCallback(bVar.getPlatformCallback());
    }

    private void e() {
        Animator.AnimatorListener animatorListener = this.f7059f;
        if (animatorListener != null) {
            this.f7055b.f7066c.removeListener(animatorListener);
            this.f7059f = null;
        }
    }

    private void f(String str, Animator animator) {
        animator.setTarget(this.f7055b.f7065b.d(str));
        c cVar = this.f7055b;
        if (cVar.f7067d == null) {
            cVar.f7067d = new ArrayList<>();
            this.f7055b.f7068e = new androidx.collection.a<>();
        }
        this.f7055b.f7067d.add(animator);
        this.f7055b.f7068e.put(animator, str);
    }

    @RequiresApi
    private static boolean h(AnimatedVectorDrawable animatedVectorDrawable, b bVar) {
        return animatedVectorDrawable.unregisterAnimationCallback(bVar.getPlatformCallback());
    }

    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.a(drawable, theme);
        }
    }

    public void c(@NonNull b bVar) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            d((AnimatedVectorDrawable) drawable, bVar);
        } else if (bVar != null) {
            if (this.f7060g == null) {
                this.f7060g = new ArrayList<>();
            }
            if (!this.f7060g.contains(bVar)) {
                this.f7060g.add(bVar);
                if (this.f7059f == null) {
                    this.f7059f = new b();
                }
                this.f7055b.f7066c.addListener(this.f7059f);
            }
        }
    }

    public boolean canApplyTheme() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.b(drawable);
        }
        return false;
    }

    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    public void draw(Canvas canvas) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f7055b.f7065b.draw(canvas);
        if (this.f7055b.f7066c.isStarted()) {
            invalidateSelf();
        }
    }

    public boolean g(@NonNull b bVar) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            h((AnimatedVectorDrawable) drawable, bVar);
        }
        ArrayList<b> arrayList = this.f7060g;
        if (arrayList == null || bVar == null) {
            return false;
        }
        boolean remove = arrayList.remove(bVar);
        if (this.f7060g.size() == 0) {
            e();
        }
        return remove;
    }

    public int getAlpha() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.d(drawable);
        }
        return this.f7055b.f7065b.getAlpha();
    }

    public int getChangingConfigurations() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f7055b.f7064a;
    }

    public ColorFilter getColorFilter() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.e(drawable);
        }
        return this.f7055b.f7065b.getColorFilter();
    }

    public Drawable.ConstantState getConstantState() {
        if (this.f7072a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new d(this.f7072a.getConstantState());
    }

    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    public int getIntrinsicHeight() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return this.f7055b.f7065b.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return this.f7055b.f7065b.getIntrinsicWidth();
    }

    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    public int getOpacity() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return this.f7055b.f7065b.getOpacity();
    }

    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray k10 = n.k(resources, theme, attributeSet, a.f7046e);
                    int resourceId = k10.getResourceId(0, 0);
                    if (resourceId != 0) {
                        j b10 = j.b(resources, resourceId, theme);
                        b10.h(false);
                        b10.setCallback(this.f7061h);
                        j jVar = this.f7055b.f7065b;
                        if (jVar != null) {
                            jVar.setCallback((Drawable.Callback) null);
                        }
                        this.f7055b.f7065b = b10;
                    }
                    k10.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, a.f7047f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f7056c;
                        if (context != null) {
                            f(string, g.i(context, resourceId2));
                        } else {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f7055b.a();
    }

    public boolean isAutoMirrored() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.h(drawable);
        }
        return this.f7055b.f7065b.isAutoMirrored();
    }

    public boolean isRunning() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return ((AnimatedVectorDrawable) drawable).isRunning();
        }
        return this.f7055b.f7066c.isRunning();
    }

    public boolean isStateful() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return this.f7055b.f7065b.isStateful();
    }

    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    public Drawable mutate() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f7055b.f7065b.setBounds(rect);
        }
    }

    /* access modifiers changed from: protected */
    public boolean onLevelChange(int i10) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.setLevel(i10);
        }
        return this.f7055b.f7065b.setLevel(i10);
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        return this.f7055b.f7065b.setState(iArr);
    }

    public void setAlpha(int i10) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f7055b.f7065b.setAlpha(i10);
        }
    }

    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.j(drawable, z10);
        } else {
            this.f7055b.f7065b.setAutoMirrored(z10);
        }
    }

    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    public void setTint(int i10) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.n(drawable, i10);
        } else {
            this.f7055b.f7065b.setTint(i10);
        }
    }

    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
        } else {
            this.f7055b.f7065b.setTintList(colorStateList);
        }
    }

    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.p(drawable, mode);
        } else {
            this.f7055b.f7065b.setTintMode(mode);
        }
    }

    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f7055b.f7065b.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    public void start() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else if (!this.f7055b.f7066c.isStarted()) {
            this.f7055b.f7066c.start();
            invalidateSelf();
        }
    }

    public void stop() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f7055b.f7066c.end();
        }
    }

    private e(@Nullable Context context) {
        this(context, (c) null, (Resources) null);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f7055b.f7065b.setColorFilter(colorFilter);
        }
    }

    @RequiresApi
    private static class d extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable.ConstantState f7069a;

        public d(Drawable.ConstantState constantState) {
            this.f7069a = constantState;
        }

        public boolean canApplyTheme() {
            return this.f7069a.canApplyTheme();
        }

        public int getChangingConfigurations() {
            return this.f7069a.getChangingConfigurations();
        }

        public Drawable newDrawable() {
            e eVar = new e();
            Drawable newDrawable = this.f7069a.newDrawable();
            eVar.f7072a = newDrawable;
            newDrawable.setCallback(eVar.f7061h);
            return eVar;
        }

        public Drawable newDrawable(Resources resources) {
            e eVar = new e();
            Drawable newDrawable = this.f7069a.newDrawable(resources);
            eVar.f7072a = newDrawable;
            newDrawable.setCallback(eVar.f7061h);
            return eVar;
        }

        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            e eVar = new e();
            Drawable newDrawable = this.f7069a.newDrawable(resources, theme);
            eVar.f7072a = newDrawable;
            newDrawable.setCallback(eVar.f7061h);
            return eVar;
        }
    }

    private e(@Nullable Context context, @Nullable c cVar, @Nullable Resources resources) {
        this.f7057d = null;
        this.f7059f = null;
        this.f7060g = null;
        a aVar = new a();
        this.f7061h = aVar;
        this.f7056c = context;
        if (cVar != null) {
            this.f7055b = cVar;
        } else {
            this.f7055b = new c(context, cVar, aVar, resources);
        }
    }

    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
    }
}
