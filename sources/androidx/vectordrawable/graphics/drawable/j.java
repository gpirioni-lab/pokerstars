package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.n;
import androidx.core.graphics.h;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class j extends i {

    /* renamed from: k  reason: collision with root package name */
    static final PorterDuff.Mode f7073k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b  reason: collision with root package name */
    private h f7074b;

    /* renamed from: c  reason: collision with root package name */
    private PorterDuffColorFilter f7075c;

    /* renamed from: d  reason: collision with root package name */
    private ColorFilter f7076d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f7077e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f7078f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable.ConstantState f7079g;

    /* renamed from: h  reason: collision with root package name */
    private final float[] f7080h;

    /* renamed from: i  reason: collision with root package name */
    private final Matrix f7081i;

    /* renamed from: j  reason: collision with root package name */
    private final Rect f7082j;

    private static class b extends f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f7109b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f7108a = androidx.core.graphics.h.d(string2);
            }
            this.f7110c = n.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (n.j(xmlPullParser, "pathData")) {
                TypedArray k10 = n.k(resources, theme, attributeSet, a.f7045d);
                f(k10, xmlPullParser);
                k10.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    private static class h extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        int f7129a;

        /* renamed from: b  reason: collision with root package name */
        g f7130b;

        /* renamed from: c  reason: collision with root package name */
        ColorStateList f7131c;

        /* renamed from: d  reason: collision with root package name */
        PorterDuff.Mode f7132d;

        /* renamed from: e  reason: collision with root package name */
        boolean f7133e;

        /* renamed from: f  reason: collision with root package name */
        Bitmap f7134f;

        /* renamed from: g  reason: collision with root package name */
        ColorStateList f7135g;

        /* renamed from: h  reason: collision with root package name */
        PorterDuff.Mode f7136h;

        /* renamed from: i  reason: collision with root package name */
        int f7137i;

        /* renamed from: j  reason: collision with root package name */
        boolean f7138j;

        /* renamed from: k  reason: collision with root package name */
        boolean f7139k;

        /* renamed from: l  reason: collision with root package name */
        Paint f7140l;

        public h(h hVar) {
            this.f7131c = null;
            this.f7132d = j.f7073k;
            if (hVar != null) {
                this.f7129a = hVar.f7129a;
                g gVar = new g(hVar.f7130b);
                this.f7130b = gVar;
                if (hVar.f7130b.f7117e != null) {
                    gVar.f7117e = new Paint(hVar.f7130b.f7117e);
                }
                if (hVar.f7130b.f7116d != null) {
                    this.f7130b.f7116d = new Paint(hVar.f7130b.f7116d);
                }
                this.f7131c = hVar.f7131c;
                this.f7132d = hVar.f7132d;
                this.f7133e = hVar.f7133e;
            }
        }

        public boolean a(int i10, int i11) {
            if (i10 == this.f7134f.getWidth() && i11 == this.f7134f.getHeight()) {
                return true;
            }
            return false;
        }

        public boolean b() {
            if (!this.f7139k && this.f7135g == this.f7131c && this.f7136h == this.f7132d && this.f7138j == this.f7133e && this.f7137i == this.f7130b.getRootAlpha()) {
                return true;
            }
            return false;
        }

        public void c(int i10, int i11) {
            if (this.f7134f == null || !a(i10, i11)) {
                this.f7134f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f7139k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f7134f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f7140l == null) {
                Paint paint = new Paint();
                this.f7140l = paint;
                paint.setFilterBitmap(true);
            }
            this.f7140l.setAlpha(this.f7130b.getRootAlpha());
            this.f7140l.setColorFilter(colorFilter);
            return this.f7140l;
        }

        public boolean f() {
            return this.f7130b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f7130b.f();
        }

        public int getChangingConfigurations() {
            return this.f7129a;
        }

        public boolean h(int[] iArr) {
            boolean g10 = this.f7130b.g(iArr);
            this.f7139k |= g10;
            return g10;
        }

        public void i() {
            this.f7135g = this.f7131c;
            this.f7136h = this.f7132d;
            this.f7137i = this.f7130b.getRootAlpha();
            this.f7138j = this.f7133e;
            this.f7139k = false;
        }

        public void j(int i10, int i11) {
            this.f7134f.eraseColor(0);
            this.f7130b.b(new Canvas(this.f7134f), i10, i11, (ColorFilter) null);
        }

        @NonNull
        public Drawable newDrawable() {
            return new j(this);
        }

        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new j(this);
        }

        public h() {
            this.f7131c = null;
            this.f7132d = j.f7073k;
            this.f7130b = new g();
        }
    }

    j() {
        this.f7078f = true;
        this.f7080h = new float[9];
        this.f7081i = new Matrix();
        this.f7082j = new Rect();
        this.f7074b = new h();
    }

    static int a(int i10, float f10) {
        return (i10 & FlexItem.MAX_SIZE) | (((int) (((float) Color.alpha(i10)) * f10)) << 24);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0038 A[Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0045 }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d A[Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0045 }] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.vectordrawable.graphics.drawable.j b(@androidx.annotation.NonNull android.content.res.Resources r6, int r7, @androidx.annotation.Nullable android.content.res.Resources.Theme r8) {
        /*
            java.lang.String r0 = "parser error"
            java.lang.String r1 = "VectorDrawableCompat"
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 24
            if (r2 < r3) goto L_0x0023
            androidx.vectordrawable.graphics.drawable.j r0 = new androidx.vectordrawable.graphics.drawable.j
            r0.<init>()
            android.graphics.drawable.Drawable r6 = androidx.core.content.res.h.f(r6, r7, r8)
            r0.f7072a = r6
            androidx.vectordrawable.graphics.drawable.j$i r6 = new androidx.vectordrawable.graphics.drawable.j$i
            android.graphics.drawable.Drawable r7 = r0.f7072a
            android.graphics.drawable.Drawable$ConstantState r7 = r7.getConstantState()
            r6.<init>(r7)
            r0.f7079g = r6
            return r0
        L_0x0023:
            android.content.res.XmlResourceParser r7 = r6.getXml(r7)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0045 }
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r7)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0045 }
        L_0x002b:
            int r3 = r7.next()     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0045 }
            r4 = 2
            if (r3 == r4) goto L_0x0036
            r5 = 1
            if (r3 == r5) goto L_0x0036
            goto L_0x002b
        L_0x0036:
            if (r3 != r4) goto L_0x003d
            androidx.vectordrawable.graphics.drawable.j r6 = c(r6, r7, r2, r8)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0045 }
            return r6
        L_0x003d:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0045 }
            java.lang.String r7 = "No start tag found"
            r6.<init>(r7)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0045 }
            throw r6     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0045 }
        L_0x0045:
            r6 = move-exception
            android.util.Log.e(r1, r0, r6)
            goto L_0x004e
        L_0x004a:
            r6 = move-exception
            android.util.Log.e(r1, r0, r6)
        L_0x004e:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.j.b(android.content.res.Resources, int, android.content.res.Resources$Theme):androidx.vectordrawable.graphics.drawable.j");
    }

    public static j c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        j jVar = new j();
        jVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return jVar;
    }

    private void e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f7074b;
        g gVar = hVar.f7130b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f7120h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if (mpsrvConstants.PYRInfoParamPath.equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f7096b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f7128p.put(cVar.getPathName(), cVar);
                    }
                    z10 = false;
                    hVar.f7129a = cVar.f7111d | hVar.f7129a;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f7096b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f7128p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f7129a = bVar.f7111d | hVar.f7129a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f7096b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f7128p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f7129a = dVar2.f7105k | hVar.f7129a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean f() {
        if (!isAutoMirrored() || androidx.core.graphics.drawable.a.f(this) != 1) {
            return false;
        }
        return true;
    }

    private static PorterDuff.Mode g(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f7074b;
        g gVar = hVar.f7130b;
        hVar.f7132d = g(n.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList c10 = n.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (c10 != null) {
            hVar.f7131c = c10;
        }
        hVar.f7133e = n.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f7133e);
        gVar.f7123k = n.f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f7123k);
        float f10 = n.f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f7124l);
        gVar.f7124l = f10;
        if (gVar.f7123k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (f10 > 0.0f) {
            gVar.f7121i = typedArray.getDimension(3, gVar.f7121i);
            float dimension = typedArray.getDimension(2, gVar.f7122j);
            gVar.f7122j = dimension;
            if (gVar.f7121i <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (dimension > 0.0f) {
                gVar.setAlpha(n.f(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
                String string = typedArray.getString(0);
                if (string != null) {
                    gVar.f7126n = string;
                    gVar.f7128p.put(string, gVar);
                }
            } else {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    public boolean canApplyTheme() {
        Drawable drawable = this.f7072a;
        if (drawable == null) {
            return false;
        }
        androidx.core.graphics.drawable.a.b(drawable);
        return false;
    }

    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* access modifiers changed from: package-private */
    public Object d(String str) {
        return this.f7074b.f7130b.f7128p.get(str);
    }

    public void draw(Canvas canvas) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f7082j);
        if (this.f7082j.width() > 0 && this.f7082j.height() > 0) {
            ColorFilter colorFilter = this.f7076d;
            if (colorFilter == null) {
                colorFilter = this.f7075c;
            }
            canvas.getMatrix(this.f7081i);
            this.f7081i.getValues(this.f7080h);
            float abs = Math.abs(this.f7080h[0]);
            float abs2 = Math.abs(this.f7080h[4]);
            float abs3 = Math.abs(this.f7080h[1]);
            float abs4 = Math.abs(this.f7080h[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (((float) this.f7082j.width()) * abs));
            int min2 = Math.min(2048, (int) (((float) this.f7082j.height()) * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                Rect rect = this.f7082j;
                canvas.translate((float) rect.left, (float) rect.top);
                if (f()) {
                    canvas.translate((float) this.f7082j.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f7082j.offsetTo(0, 0);
                this.f7074b.c(min, min2);
                if (!this.f7078f) {
                    this.f7074b.j(min, min2);
                } else if (!this.f7074b.b()) {
                    this.f7074b.j(min, min2);
                    this.f7074b.i();
                }
                this.f7074b.d(canvas, colorFilter, this.f7082j);
                canvas.restoreToCount(save);
            }
        }
    }

    public int getAlpha() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.d(drawable);
        }
        return this.f7074b.f7130b.getRootAlpha();
    }

    public int getChangingConfigurations() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f7074b.getChangingConfigurations();
    }

    public ColorFilter getColorFilter() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.e(drawable);
        }
        return this.f7076d;
    }

    public Drawable.ConstantState getConstantState() {
        if (this.f7072a != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f7072a.getConstantState());
        }
        this.f7074b.f7129a = getChangingConfigurations();
        return this.f7074b;
    }

    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    public int getIntrinsicHeight() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.f7074b.f7130b.f7122j;
    }

    public int getIntrinsicWidth() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.f7074b.f7130b.f7121i;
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
        return -3;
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

    /* access modifiers changed from: package-private */
    public void h(boolean z10) {
        this.f7078f = z10;
    }

    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
        }
    }

    public void invalidateSelf() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    public boolean isAutoMirrored() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.h(drawable);
        }
        return this.f7074b.f7133e;
    }

    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful() || ((hVar = this.f7074b) != null && (hVar.g() || ((colorStateList = this.f7074b.f7131c) != null && colorStateList.isStateful())))) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public PorterDuffColorFilter j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    public Drawable mutate() {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f7077e && super.mutate() == this) {
            this.f7074b = new h(this.f7074b);
            this.f7077e = true;
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z10 = false;
        h hVar = this.f7074b;
        ColorStateList colorStateList = hVar.f7131c;
        if (!(colorStateList == null || (mode = hVar.f7132d) == null)) {
            this.f7075c = j(this.f7075c, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    public void setAlpha(int i10) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f7074b.f7130b.getRootAlpha() != i10) {
            this.f7074b.f7130b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.j(drawable, z10);
        } else {
            this.f7074b.f7133e = z10;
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
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f7074b;
        if (hVar.f7131c != colorStateList) {
            hVar.f7131c = colorStateList;
            this.f7075c = j(this.f7075c, colorStateList, hVar.f7132d);
            invalidateSelf();
        }
    }

    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.p(drawable, mode);
            return;
        }
        h hVar = this.f7074b;
        if (hVar.f7132d != mode) {
            hVar.f7132d = mode;
            this.f7075c = j(this.f7075c, hVar.f7131c, mode);
            invalidateSelf();
        }
    }

    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        return super.setVisible(z10, z11);
    }

    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @RequiresApi
    private static class i extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable.ConstantState f7141a;

        public i(Drawable.ConstantState constantState) {
            this.f7141a = constantState;
        }

        public boolean canApplyTheme() {
            return this.f7141a.canApplyTheme();
        }

        public int getChangingConfigurations() {
            return this.f7141a.getChangingConfigurations();
        }

        public Drawable newDrawable() {
            j jVar = new j();
            jVar.f7072a = (VectorDrawable) this.f7141a.newDrawable();
            return jVar;
        }

        public Drawable newDrawable(Resources resources) {
            j jVar = new j();
            jVar.f7072a = (VectorDrawable) this.f7141a.newDrawable(resources);
            return jVar;
        }

        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            j jVar = new j();
            jVar.f7072a = (VectorDrawable) this.f7141a.newDrawable(resources, theme);
            return jVar;
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f7076d = colorFilter;
        invalidateSelf();
    }

    private static abstract class f extends e {

        /* renamed from: a  reason: collision with root package name */
        protected h.b[] f7108a = null;

        /* renamed from: b  reason: collision with root package name */
        String f7109b;

        /* renamed from: c  reason: collision with root package name */
        int f7110c = 0;

        /* renamed from: d  reason: collision with root package name */
        int f7111d;

        public f() {
            super();
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            h.b[] bVarArr = this.f7108a;
            if (bVarArr != null) {
                h.b.e(bVarArr, path);
            }
        }

        public h.b[] getPathData() {
            return this.f7108a;
        }

        public String getPathName() {
            return this.f7109b;
        }

        public void setPathData(h.b[] bVarArr) {
            if (!androidx.core.graphics.h.b(this.f7108a, bVarArr)) {
                this.f7108a = androidx.core.graphics.h.f(bVarArr);
            } else {
                androidx.core.graphics.h.j(this.f7108a, bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f7109b = fVar.f7109b;
            this.f7111d = fVar.f7111d;
            this.f7108a = androidx.core.graphics.h.f(fVar.f7108a);
        }
    }

    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f7072a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f7074b;
        hVar.f7130b = new g();
        TypedArray k10 = n.k(resources, theme, attributeSet, a.f7042a);
        i(k10, xmlPullParser, theme);
        k10.recycle();
        hVar.f7129a = getChangingConfigurations();
        hVar.f7139k = true;
        e(resources, xmlPullParser, attributeSet, theme);
        this.f7075c = j(this.f7075c, hVar.f7131c, hVar.f7132d);
    }

    j(@NonNull h hVar) {
        this.f7078f = true;
        this.f7080h = new float[9];
        this.f7081i = new Matrix();
        this.f7082j = new Rect();
        this.f7074b = hVar;
        this.f7075c = j(this.f7075c, hVar.f7131c, hVar.f7132d);
    }

    private static class c extends f {

        /* renamed from: e  reason: collision with root package name */
        private int[] f7083e;

        /* renamed from: f  reason: collision with root package name */
        androidx.core.content.res.d f7084f;

        /* renamed from: g  reason: collision with root package name */
        float f7085g = 0.0f;

        /* renamed from: h  reason: collision with root package name */
        androidx.core.content.res.d f7086h;

        /* renamed from: i  reason: collision with root package name */
        float f7087i = 1.0f;

        /* renamed from: j  reason: collision with root package name */
        float f7088j = 1.0f;

        /* renamed from: k  reason: collision with root package name */
        float f7089k = 0.0f;

        /* renamed from: l  reason: collision with root package name */
        float f7090l = 1.0f;

        /* renamed from: m  reason: collision with root package name */
        float f7091m = 0.0f;

        /* renamed from: n  reason: collision with root package name */
        Paint.Cap f7092n = Paint.Cap.BUTT;

        /* renamed from: o  reason: collision with root package name */
        Paint.Join f7093o = Paint.Join.MITER;

        /* renamed from: p  reason: collision with root package name */
        float f7094p = 4.0f;

        c() {
        }

        private Paint.Cap e(int i10, Paint.Cap cap) {
            if (i10 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i10 == 1) {
                return Paint.Cap.ROUND;
            }
            if (i10 != 2) {
                return cap;
            }
            return Paint.Cap.SQUARE;
        }

        private Paint.Join f(int i10, Paint.Join join) {
            if (i10 == 0) {
                return Paint.Join.MITER;
            }
            if (i10 == 1) {
                return Paint.Join.ROUND;
            }
            if (i10 != 2) {
                return join;
            }
            return Paint.Join.BEVEL;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f7083e = null;
            if (n.j(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f7109b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f7108a = androidx.core.graphics.h.d(string2);
                }
                Resources.Theme theme2 = theme;
                this.f7086h = n.e(typedArray, xmlPullParser, theme2, "fillColor", 1, 0);
                this.f7088j = n.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f7088j);
                this.f7092n = e(n.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f7092n);
                this.f7093o = f(n.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f7093o);
                this.f7094p = n.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f7094p);
                this.f7084f = n.e(typedArray, xmlPullParser, theme2, "strokeColor", 3, 0);
                this.f7087i = n.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f7087i);
                this.f7085g = n.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f7085g);
                this.f7090l = n.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f7090l);
                this.f7091m = n.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f7091m);
                this.f7089k = n.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f7089k);
                this.f7110c = n.g(typedArray, xmlPullParser, "fillType", 13, this.f7110c);
            }
        }

        public boolean a() {
            return this.f7086h.i() || this.f7084f.i();
        }

        public boolean b(int[] iArr) {
            return this.f7084f.j(iArr) | this.f7086h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray k10 = n.k(resources, theme, attributeSet, a.f7044c);
            h(k10, xmlPullParser, theme);
            k10.recycle();
        }

        /* access modifiers changed from: package-private */
        public float getFillAlpha() {
            return this.f7088j;
        }

        /* access modifiers changed from: package-private */
        public int getFillColor() {
            return this.f7086h.e();
        }

        /* access modifiers changed from: package-private */
        public float getStrokeAlpha() {
            return this.f7087i;
        }

        /* access modifiers changed from: package-private */
        public int getStrokeColor() {
            return this.f7084f.e();
        }

        /* access modifiers changed from: package-private */
        public float getStrokeWidth() {
            return this.f7085g;
        }

        /* access modifiers changed from: package-private */
        public float getTrimPathEnd() {
            return this.f7090l;
        }

        /* access modifiers changed from: package-private */
        public float getTrimPathOffset() {
            return this.f7091m;
        }

        /* access modifiers changed from: package-private */
        public float getTrimPathStart() {
            return this.f7089k;
        }

        /* access modifiers changed from: package-private */
        public void setFillAlpha(float f10) {
            this.f7088j = f10;
        }

        /* access modifiers changed from: package-private */
        public void setFillColor(int i10) {
            this.f7086h.k(i10);
        }

        /* access modifiers changed from: package-private */
        public void setStrokeAlpha(float f10) {
            this.f7087i = f10;
        }

        /* access modifiers changed from: package-private */
        public void setStrokeColor(int i10) {
            this.f7084f.k(i10);
        }

        /* access modifiers changed from: package-private */
        public void setStrokeWidth(float f10) {
            this.f7085g = f10;
        }

        /* access modifiers changed from: package-private */
        public void setTrimPathEnd(float f10) {
            this.f7090l = f10;
        }

        /* access modifiers changed from: package-private */
        public void setTrimPathOffset(float f10) {
            this.f7091m = f10;
        }

        /* access modifiers changed from: package-private */
        public void setTrimPathStart(float f10) {
            this.f7089k = f10;
        }

        c(c cVar) {
            super(cVar);
            this.f7083e = cVar.f7083e;
            this.f7084f = cVar.f7084f;
            this.f7085g = cVar.f7085g;
            this.f7087i = cVar.f7087i;
            this.f7086h = cVar.f7086h;
            this.f7110c = cVar.f7110c;
            this.f7088j = cVar.f7088j;
            this.f7089k = cVar.f7089k;
            this.f7090l = cVar.f7090l;
            this.f7091m = cVar.f7091m;
            this.f7092n = cVar.f7092n;
            this.f7093o = cVar.f7093o;
            this.f7094p = cVar.f7094p;
        }
    }

    private static class g {

        /* renamed from: q  reason: collision with root package name */
        private static final Matrix f7112q = new Matrix();

        /* renamed from: a  reason: collision with root package name */
        private final Path f7113a;

        /* renamed from: b  reason: collision with root package name */
        private final Path f7114b;

        /* renamed from: c  reason: collision with root package name */
        private final Matrix f7115c;

        /* renamed from: d  reason: collision with root package name */
        Paint f7116d;

        /* renamed from: e  reason: collision with root package name */
        Paint f7117e;

        /* renamed from: f  reason: collision with root package name */
        private PathMeasure f7118f;

        /* renamed from: g  reason: collision with root package name */
        private int f7119g;

        /* renamed from: h  reason: collision with root package name */
        final d f7120h;

        /* renamed from: i  reason: collision with root package name */
        float f7121i;

        /* renamed from: j  reason: collision with root package name */
        float f7122j;

        /* renamed from: k  reason: collision with root package name */
        float f7123k;

        /* renamed from: l  reason: collision with root package name */
        float f7124l;

        /* renamed from: m  reason: collision with root package name */
        int f7125m;

        /* renamed from: n  reason: collision with root package name */
        String f7126n;

        /* renamed from: o  reason: collision with root package name */
        Boolean f7127o;

        /* renamed from: p  reason: collision with root package name */
        final androidx.collection.a<String, Object> f7128p;

        public g() {
            this.f7115c = new Matrix();
            this.f7121i = 0.0f;
            this.f7122j = 0.0f;
            this.f7123k = 0.0f;
            this.f7124l = 0.0f;
            this.f7125m = 255;
            this.f7126n = null;
            this.f7127o = null;
            this.f7128p = new androidx.collection.a<>();
            this.f7120h = new d();
            this.f7113a = new Path();
            this.f7114b = new Path();
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            dVar.f7095a.set(matrix);
            dVar.f7095a.preConcat(dVar.f7104j);
            canvas.save();
            for (int i12 = 0; i12 < dVar.f7096b.size(); i12++) {
                e eVar = dVar.f7096b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar.f7095a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar, (f) eVar, canvas, i10, i11, colorFilter);
                }
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            Path.FillType fillType;
            Path.FillType fillType2;
            float f10 = ((float) i10) / this.f7123k;
            float f11 = ((float) i11) / this.f7124l;
            float min = Math.min(f10, f11);
            Matrix matrix = dVar.f7095a;
            this.f7115c.set(matrix);
            this.f7115c.postScale(f10, f11);
            float e10 = e(matrix);
            if (e10 != 0.0f) {
                fVar.d(this.f7113a);
                Path path = this.f7113a;
                this.f7114b.reset();
                if (fVar.c()) {
                    Path path2 = this.f7114b;
                    if (fVar.f7110c == 0) {
                        fillType2 = Path.FillType.WINDING;
                    } else {
                        fillType2 = Path.FillType.EVEN_ODD;
                    }
                    path2.setFillType(fillType2);
                    this.f7114b.addPath(path, this.f7115c);
                    canvas.clipPath(this.f7114b);
                    return;
                }
                c cVar = (c) fVar;
                float f12 = cVar.f7089k;
                if (!(f12 == 0.0f && cVar.f7090l == 1.0f)) {
                    float f13 = cVar.f7091m;
                    float f14 = (f12 + f13) % 1.0f;
                    float f15 = (cVar.f7090l + f13) % 1.0f;
                    if (this.f7118f == null) {
                        this.f7118f = new PathMeasure();
                    }
                    this.f7118f.setPath(this.f7113a, false);
                    float length = this.f7118f.getLength();
                    float f16 = f14 * length;
                    float f17 = f15 * length;
                    path.reset();
                    if (f16 > f17) {
                        this.f7118f.getSegment(f16, length, path, true);
                        this.f7118f.getSegment(0.0f, f17, path, true);
                    } else {
                        this.f7118f.getSegment(f16, f17, path, true);
                    }
                    path.rLineTo(0.0f, 0.0f);
                }
                this.f7114b.addPath(path, this.f7115c);
                if (cVar.f7086h.l()) {
                    androidx.core.content.res.d dVar2 = cVar.f7086h;
                    if (this.f7117e == null) {
                        Paint paint = new Paint(1);
                        this.f7117e = paint;
                        paint.setStyle(Paint.Style.FILL);
                    }
                    Paint paint2 = this.f7117e;
                    if (dVar2.h()) {
                        Shader f18 = dVar2.f();
                        f18.setLocalMatrix(this.f7115c);
                        paint2.setShader(f18);
                        paint2.setAlpha(Math.round(cVar.f7088j * 255.0f));
                    } else {
                        paint2.setShader((Shader) null);
                        paint2.setAlpha(255);
                        paint2.setColor(j.a(dVar2.e(), cVar.f7088j));
                    }
                    paint2.setColorFilter(colorFilter);
                    Path path3 = this.f7114b;
                    if (cVar.f7110c == 0) {
                        fillType = Path.FillType.WINDING;
                    } else {
                        fillType = Path.FillType.EVEN_ODD;
                    }
                    path3.setFillType(fillType);
                    canvas.drawPath(this.f7114b, paint2);
                }
                if (cVar.f7084f.l()) {
                    androidx.core.content.res.d dVar3 = cVar.f7084f;
                    if (this.f7116d == null) {
                        Paint paint3 = new Paint(1);
                        this.f7116d = paint3;
                        paint3.setStyle(Paint.Style.STROKE);
                    }
                    Paint paint4 = this.f7116d;
                    Paint.Join join = cVar.f7093o;
                    if (join != null) {
                        paint4.setStrokeJoin(join);
                    }
                    Paint.Cap cap = cVar.f7092n;
                    if (cap != null) {
                        paint4.setStrokeCap(cap);
                    }
                    paint4.setStrokeMiter(cVar.f7094p);
                    if (dVar3.h()) {
                        Shader f19 = dVar3.f();
                        f19.setLocalMatrix(this.f7115c);
                        paint4.setShader(f19);
                        paint4.setAlpha(Math.round(cVar.f7087i * 255.0f));
                    } else {
                        paint4.setShader((Shader) null);
                        paint4.setAlpha(255);
                        paint4.setColor(j.a(dVar3.e(), cVar.f7087i));
                    }
                    paint4.setColorFilter(colorFilter);
                    paint4.setStrokeWidth(cVar.f7085g * min * e10);
                    canvas.drawPath(this.f7114b, paint4);
                }
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float a10 = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot((double) fArr[0], (double) fArr[1]), (float) Math.hypot((double) fArr[2], (double) fArr[3]));
            if (max > 0.0f) {
                return Math.abs(a10) / max;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f7120h, f7112q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f7127o == null) {
                this.f7127o = Boolean.valueOf(this.f7120h.a());
            }
            return this.f7127o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f7120h.b(iArr);
        }

        public float getAlpha() {
            return ((float) getRootAlpha()) / 255.0f;
        }

        public int getRootAlpha() {
            return this.f7125m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f7125m = i10;
        }

        public g(g gVar) {
            this.f7115c = new Matrix();
            this.f7121i = 0.0f;
            this.f7122j = 0.0f;
            this.f7123k = 0.0f;
            this.f7124l = 0.0f;
            this.f7125m = 255;
            this.f7126n = null;
            this.f7127o = null;
            androidx.collection.a<String, Object> aVar = new androidx.collection.a<>();
            this.f7128p = aVar;
            this.f7120h = new d(gVar.f7120h, aVar);
            this.f7113a = new Path(gVar.f7113a);
            this.f7114b = new Path(gVar.f7114b);
            this.f7121i = gVar.f7121i;
            this.f7122j = gVar.f7122j;
            this.f7123k = gVar.f7123k;
            this.f7124l = gVar.f7124l;
            this.f7119g = gVar.f7119g;
            this.f7125m = gVar.f7125m;
            this.f7126n = gVar.f7126n;
            String str = gVar.f7126n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f7127o = gVar.f7127o;
        }
    }

    private static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        final Matrix f7095a;

        /* renamed from: b  reason: collision with root package name */
        final ArrayList<e> f7096b;

        /* renamed from: c  reason: collision with root package name */
        float f7097c;

        /* renamed from: d  reason: collision with root package name */
        private float f7098d;

        /* renamed from: e  reason: collision with root package name */
        private float f7099e;

        /* renamed from: f  reason: collision with root package name */
        private float f7100f;

        /* renamed from: g  reason: collision with root package name */
        private float f7101g;

        /* renamed from: h  reason: collision with root package name */
        private float f7102h;

        /* renamed from: i  reason: collision with root package name */
        private float f7103i;

        /* renamed from: j  reason: collision with root package name */
        final Matrix f7104j;

        /* renamed from: k  reason: collision with root package name */
        int f7105k;

        /* renamed from: l  reason: collision with root package name */
        private int[] f7106l;

        /* renamed from: m  reason: collision with root package name */
        private String f7107m;

        public d(d dVar, androidx.collection.a<String, Object> aVar) {
            super();
            f fVar;
            this.f7095a = new Matrix();
            this.f7096b = new ArrayList<>();
            this.f7097c = 0.0f;
            this.f7098d = 0.0f;
            this.f7099e = 0.0f;
            this.f7100f = 1.0f;
            this.f7101g = 1.0f;
            this.f7102h = 0.0f;
            this.f7103i = 0.0f;
            Matrix matrix = new Matrix();
            this.f7104j = matrix;
            this.f7107m = null;
            this.f7097c = dVar.f7097c;
            this.f7098d = dVar.f7098d;
            this.f7099e = dVar.f7099e;
            this.f7100f = dVar.f7100f;
            this.f7101g = dVar.f7101g;
            this.f7102h = dVar.f7102h;
            this.f7103i = dVar.f7103i;
            this.f7106l = dVar.f7106l;
            String str = dVar.f7107m;
            this.f7107m = str;
            this.f7105k = dVar.f7105k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f7104j);
            ArrayList<e> arrayList = dVar.f7096b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof d) {
                    this.f7096b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        fVar = new c((c) eVar);
                    } else if (eVar instanceof b) {
                        fVar = new b((b) eVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f7096b.add(fVar);
                    String str2 = fVar.f7109b;
                    if (str2 != null) {
                        aVar.put(str2, fVar);
                    }
                }
            }
        }

        private void d() {
            this.f7104j.reset();
            this.f7104j.postTranslate(-this.f7098d, -this.f7099e);
            this.f7104j.postScale(this.f7100f, this.f7101g);
            this.f7104j.postRotate(this.f7097c, 0.0f, 0.0f);
            this.f7104j.postTranslate(this.f7102h + this.f7098d, this.f7103i + this.f7099e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f7106l = null;
            this.f7097c = n.f(typedArray, xmlPullParser, "rotation", 5, this.f7097c);
            this.f7098d = typedArray.getFloat(1, this.f7098d);
            this.f7099e = typedArray.getFloat(2, this.f7099e);
            this.f7100f = n.f(typedArray, xmlPullParser, "scaleX", 3, this.f7100f);
            this.f7101g = n.f(typedArray, xmlPullParser, "scaleY", 4, this.f7101g);
            this.f7102h = n.f(typedArray, xmlPullParser, "translateX", 6, this.f7102h);
            this.f7103i = n.f(typedArray, xmlPullParser, "translateY", 7, this.f7103i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f7107m = string;
            }
            d();
        }

        public boolean a() {
            for (int i10 = 0; i10 < this.f7096b.size(); i10++) {
                if (this.f7096b.get(i10).a()) {
                    return true;
                }
            }
            return false;
        }

        public boolean b(int[] iArr) {
            boolean z10 = false;
            for (int i10 = 0; i10 < this.f7096b.size(); i10++) {
                z10 |= this.f7096b.get(i10).b(iArr);
            }
            return z10;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray k10 = n.k(resources, theme, attributeSet, a.f7043b);
            e(k10, xmlPullParser);
            k10.recycle();
        }

        public String getGroupName() {
            return this.f7107m;
        }

        public Matrix getLocalMatrix() {
            return this.f7104j;
        }

        public float getPivotX() {
            return this.f7098d;
        }

        public float getPivotY() {
            return this.f7099e;
        }

        public float getRotation() {
            return this.f7097c;
        }

        public float getScaleX() {
            return this.f7100f;
        }

        public float getScaleY() {
            return this.f7101g;
        }

        public float getTranslateX() {
            return this.f7102h;
        }

        public float getTranslateY() {
            return this.f7103i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f7098d) {
                this.f7098d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f7099e) {
                this.f7099e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f7097c) {
                this.f7097c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f7100f) {
                this.f7100f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f7101g) {
                this.f7101g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f7102h) {
                this.f7102h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f7103i) {
                this.f7103i = f10;
                d();
            }
        }

        public d() {
            super();
            this.f7095a = new Matrix();
            this.f7096b = new ArrayList<>();
            this.f7097c = 0.0f;
            this.f7098d = 0.0f;
            this.f7099e = 0.0f;
            this.f7100f = 1.0f;
            this.f7101g = 1.0f;
            this.f7102h = 0.0f;
            this.f7103i = 0.0f;
            this.f7104j = new Matrix();
            this.f7107m = null;
        }
    }
}
