package cj;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Locale;
import qj.b;

public class c {

    /* renamed from: x  reason: collision with root package name */
    private static final float[] f30383x = {2.0f, 1.5f, 1.17f, 1.0f, 0.83f, 0.67f};

    /* renamed from: a  reason: collision with root package name */
    protected final int f30384a;

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f30385b;

    /* renamed from: c  reason: collision with root package name */
    protected final int f30386c;

    /* renamed from: d  reason: collision with root package name */
    protected final int f30387d;

    /* renamed from: e  reason: collision with root package name */
    protected final int f30388e;

    /* renamed from: f  reason: collision with root package name */
    protected final int f30389f;

    /* renamed from: g  reason: collision with root package name */
    protected final int f30390g;

    /* renamed from: h  reason: collision with root package name */
    protected final int f30391h;

    /* renamed from: i  reason: collision with root package name */
    protected final int f30392i;

    /* renamed from: j  reason: collision with root package name */
    protected final int f30393j;

    /* renamed from: k  reason: collision with root package name */
    protected final int f30394k;

    /* renamed from: l  reason: collision with root package name */
    protected final int f30395l;

    /* renamed from: m  reason: collision with root package name */
    protected final int f30396m;

    /* renamed from: n  reason: collision with root package name */
    protected final Typeface f30397n;

    /* renamed from: o  reason: collision with root package name */
    protected final Typeface f30398o;

    /* renamed from: p  reason: collision with root package name */
    protected final int f30399p;

    /* renamed from: q  reason: collision with root package name */
    protected final int f30400q;

    /* renamed from: r  reason: collision with root package name */
    protected final int f30401r;

    /* renamed from: s  reason: collision with root package name */
    protected final int f30402s;

    /* renamed from: t  reason: collision with root package name */
    protected final Typeface f30403t;

    /* renamed from: u  reason: collision with root package name */
    protected final float[] f30404u;

    /* renamed from: v  reason: collision with root package name */
    protected final int f30405v;

    /* renamed from: w  reason: collision with root package name */
    protected final int f30406w;

    public static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f30407a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f30408b = true;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f30409c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f30410d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f30411e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f30412f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public int f30413g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public int f30414h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public int f30415i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public int f30416j;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public int f30417k;
        /* access modifiers changed from: private */

        /* renamed from: l  reason: collision with root package name */
        public int f30418l;
        /* access modifiers changed from: private */

        /* renamed from: m  reason: collision with root package name */
        public int f30419m;
        /* access modifiers changed from: private */

        /* renamed from: n  reason: collision with root package name */
        public Typeface f30420n;
        /* access modifiers changed from: private */

        /* renamed from: o  reason: collision with root package name */
        public Typeface f30421o;
        /* access modifiers changed from: private */

        /* renamed from: p  reason: collision with root package name */
        public int f30422p;
        /* access modifiers changed from: private */

        /* renamed from: q  reason: collision with root package name */
        public int f30423q;
        /* access modifiers changed from: private */

        /* renamed from: r  reason: collision with root package name */
        public int f30424r = -1;
        /* access modifiers changed from: private */

        /* renamed from: s  reason: collision with root package name */
        public int f30425s;
        /* access modifiers changed from: private */

        /* renamed from: t  reason: collision with root package name */
        public Typeface f30426t;
        /* access modifiers changed from: private */

        /* renamed from: u  reason: collision with root package name */
        public float[] f30427u;
        /* access modifiers changed from: private */

        /* renamed from: v  reason: collision with root package name */
        public int f30428v;
        /* access modifiers changed from: private */

        /* renamed from: w  reason: collision with root package name */
        public int f30429w = -1;

        a() {
        }

        @NonNull
        public a A(int i10) {
            this.f30413g = i10;
            return this;
        }

        @NonNull
        public a B(int i10) {
            this.f30419m = i10;
            return this;
        }

        @NonNull
        public a C(int i10) {
            this.f30424r = i10;
            return this;
        }

        @NonNull
        public a D(int i10) {
            this.f30429w = i10;
            return this;
        }

        @NonNull
        public a x(int i10) {
            this.f30409c = i10;
            return this;
        }

        @NonNull
        public a y(int i10) {
            this.f30410d = i10;
            return this;
        }

        @NonNull
        public c z() {
            return new c(this);
        }
    }

    protected c(@NonNull a aVar) {
        this.f30384a = aVar.f30407a;
        this.f30385b = aVar.f30408b;
        this.f30386c = aVar.f30409c;
        this.f30387d = aVar.f30410d;
        this.f30388e = aVar.f30411e;
        this.f30389f = aVar.f30412f;
        this.f30390g = aVar.f30413g;
        this.f30391h = aVar.f30414h;
        this.f30392i = aVar.f30415i;
        this.f30393j = aVar.f30416j;
        this.f30394k = aVar.f30417k;
        this.f30395l = aVar.f30418l;
        this.f30396m = aVar.f30419m;
        this.f30397n = aVar.f30420n;
        this.f30398o = aVar.f30421o;
        this.f30399p = aVar.f30422p;
        this.f30400q = aVar.f30423q;
        this.f30401r = aVar.f30424r;
        this.f30402s = aVar.f30425s;
        this.f30403t = aVar.f30426t;
        this.f30404u = aVar.f30427u;
        this.f30405v = aVar.f30428v;
        this.f30406w = aVar.f30429w;
    }

    @NonNull
    public static a i(@NonNull Context context) {
        b a10 = b.a(context);
        return new a().B(a10.b(8)).x(a10.b(24)).y(a10.b(4)).A(a10.b(1)).C(a10.b(1)).D(a10.b(4));
    }

    public void a(@NonNull Paint paint) {
        int i10 = this.f30388e;
        if (i10 == 0) {
            i10 = qj.a.a(paint.getColor(), 25);
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i10);
    }

    public void b(@NonNull Paint paint) {
        int i10 = this.f30393j;
        if (i10 == 0) {
            i10 = this.f30392i;
        }
        if (i10 != 0) {
            paint.setColor(i10);
        }
        Typeface typeface = this.f30398o;
        if (typeface == null) {
            typeface = this.f30397n;
        }
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i11 = this.f30400q;
            if (i11 <= 0) {
                i11 = this.f30399p;
            }
            if (i11 > 0) {
                paint.setTextSize((float) i11);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i12 = this.f30400q;
        if (i12 <= 0) {
            i12 = this.f30399p;
        }
        if (i12 > 0) {
            paint.setTextSize((float) i12);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    public void c(@NonNull Paint paint) {
        int i10 = this.f30392i;
        if (i10 != 0) {
            paint.setColor(i10);
        }
        Typeface typeface = this.f30397n;
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i11 = this.f30399p;
            if (i11 > 0) {
                paint.setTextSize((float) i11);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i12 = this.f30399p;
        if (i12 > 0) {
            paint.setTextSize((float) i12);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    public void d(@NonNull Paint paint) {
        int i10 = this.f30402s;
        if (i10 == 0) {
            i10 = qj.a.a(paint.getColor(), 75);
        }
        paint.setColor(i10);
        paint.setStyle(Paint.Style.FILL);
        int i11 = this.f30401r;
        if (i11 >= 0) {
            paint.setStrokeWidth((float) i11);
        }
    }

    public void e(@NonNull Paint paint, int i10) {
        Typeface typeface = this.f30403t;
        if (typeface == null) {
            paint.setFakeBoldText(true);
        } else {
            paint.setTypeface(typeface);
        }
        float[] fArr = this.f30404u;
        if (fArr == null) {
            fArr = f30383x;
        }
        if (fArr == null || fArr.length < i10) {
            throw new IllegalStateException(String.format(Locale.US, "Supplied heading level: %d is invalid, where configured heading sizes are: `%s`", new Object[]{Integer.valueOf(i10), Arrays.toString(fArr)}));
        }
        paint.setTextSize(paint.getTextSize() * fArr[i10 - 1]);
    }

    public void f(@NonNull TextPaint textPaint) {
        textPaint.setUnderlineText(this.f30385b);
        int i10 = this.f30384a;
        if (i10 != 0) {
            textPaint.setColor(i10);
        } else {
            textPaint.setColor(textPaint.linkColor);
        }
    }

    public void g(@NonNull Paint paint) {
        int i10 = this.f30389f;
        if (i10 == 0) {
            i10 = paint.getColor();
        }
        paint.setColor(i10);
        int i11 = this.f30390g;
        if (i11 != 0) {
            paint.setStrokeWidth((float) i11);
        }
    }

    public void h(@NonNull Paint paint) {
        int i10 = this.f30405v;
        if (i10 == 0) {
            i10 = qj.a.a(paint.getColor(), 25);
        }
        paint.setColor(i10);
        paint.setStyle(Paint.Style.FILL);
        int i11 = this.f30406w;
        if (i11 >= 0) {
            paint.setStrokeWidth((float) i11);
        }
    }

    public int j() {
        return this.f30386c;
    }

    public int k() {
        int i10 = this.f30387d;
        if (i10 == 0) {
            return (int) ((((float) this.f30386c) * 0.25f) + 0.5f);
        }
        return i10;
    }

    public int l(int i10) {
        int min = Math.min(this.f30386c, i10) / 2;
        int i11 = this.f30391h;
        if (i11 == 0 || i11 > min) {
            return min;
        }
        return i11;
    }

    public int m(@NonNull Paint paint) {
        int i10 = this.f30394k;
        if (i10 != 0) {
            return i10;
        }
        return qj.a.a(paint.getColor(), 25);
    }

    public int n(@NonNull Paint paint) {
        int i10 = this.f30395l;
        if (i10 == 0) {
            i10 = this.f30394k;
        }
        if (i10 != 0) {
            return i10;
        }
        return qj.a.a(paint.getColor(), 25);
    }

    public int o() {
        return this.f30396m;
    }
}
