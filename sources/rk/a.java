package rk;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.squareup.picasso.f0;

public class a implements f0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f39687a;

    /* renamed from: b  reason: collision with root package name */
    private final int f39688b;

    /* renamed from: c  reason: collision with root package name */
    private final int f39689c;

    /* renamed from: d  reason: collision with root package name */
    private final b f39690d;

    /* renamed from: rk.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0695a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f39691a;

        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                rk.a$b[] r0 = rk.a.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f39691a = r0
                rk.a$b r1 = rk.a.b.ALL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x001d }
                rk.a$b r1 = rk.a.b.TOP_LEFT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x0028 }
                rk.a$b r1 = rk.a.b.TOP_RIGHT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x0033 }
                rk.a$b r1 = rk.a.b.BOTTOM_LEFT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x003e }
                rk.a$b r1 = rk.a.b.BOTTOM_RIGHT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x0049 }
                rk.a$b r1 = rk.a.b.TOP     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x0054 }
                rk.a$b r1 = rk.a.b.BOTTOM     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x0060 }
                rk.a$b r1 = rk.a.b.LEFT     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x006c }
                rk.a$b r1 = rk.a.b.RIGHT     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x0078 }
                rk.a$b r1 = rk.a.b.OTHER_TOP_LEFT     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x0084 }
                rk.a$b r1 = rk.a.b.OTHER_TOP_RIGHT     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x0090 }
                rk.a$b r1 = rk.a.b.OTHER_BOTTOM_LEFT     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x009c }
                rk.a$b r1 = rk.a.b.OTHER_BOTTOM_RIGHT     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                rk.a$b r1 = rk.a.b.DIAGONAL_FROM_TOP_LEFT     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f39691a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                rk.a$b r1 = rk.a.b.DIAGONAL_FROM_TOP_RIGHT     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: rk.a.C0695a.<clinit>():void");
        }
    }

    public enum b {
        ALL,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT,
        OTHER_TOP_LEFT,
        OTHER_TOP_RIGHT,
        OTHER_BOTTOM_LEFT,
        OTHER_BOTTOM_RIGHT,
        DIAGONAL_FROM_TOP_LEFT,
        DIAGONAL_FROM_TOP_RIGHT
    }

    public a(int i10, int i11, b bVar) {
        this.f39687a = i10;
        this.f39688b = i10 * 2;
        this.f39689c = i11;
        this.f39690d = bVar;
    }

    private void c(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39689c;
        int i11 = this.f39688b;
        RectF rectF = new RectF((float) i10, f11 - ((float) i11), (float) (i10 + i11), f11);
        int i12 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i12, (float) i12, paint);
        int i13 = this.f39689c;
        canvas.drawRect(new RectF((float) i13, (float) i13, (float) (i13 + this.f39688b), f11 - ((float) this.f39687a)), paint);
        int i14 = this.f39689c;
        canvas.drawRect(new RectF((float) (this.f39687a + i14), (float) i14, f10, f11), paint);
    }

    private void d(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39688b;
        RectF rectF = new RectF(f10 - ((float) i10), f11 - ((float) i10), f10, f11);
        int i11 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i11, (float) i11, paint);
        int i12 = this.f39689c;
        canvas.drawRect(new RectF((float) i12, (float) i12, f10 - ((float) this.f39687a), f11), paint);
        int i13 = this.f39687a;
        canvas.drawRect(new RectF(f10 - ((float) i13), (float) this.f39689c, f10, f11 - ((float) i13)), paint);
    }

    private void e(Canvas canvas, Paint paint, float f10, float f11) {
        RectF rectF = new RectF((float) this.f39689c, f11 - ((float) this.f39688b), f10, f11);
        int i10 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i10, (float) i10, paint);
        int i11 = this.f39689c;
        canvas.drawRect(new RectF((float) i11, (float) i11, f10, f11 - ((float) this.f39687a)), paint);
    }

    private void f(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39689c;
        int i11 = this.f39688b;
        RectF rectF = new RectF((float) i10, (float) i10, (float) (i10 + i11), (float) (i10 + i11));
        int i12 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i12, (float) i12, paint);
        int i13 = this.f39688b;
        RectF rectF2 = new RectF(f10 - ((float) i13), f11 - ((float) i13), f10, f11);
        int i14 = this.f39687a;
        canvas.drawRoundRect(rectF2, (float) i14, (float) i14, paint);
        int i15 = this.f39689c;
        int i16 = this.f39687a;
        canvas.drawRect(new RectF((float) i15, (float) (i15 + i16), f10 - ((float) i16), f11), paint);
        int i17 = this.f39689c;
        int i18 = this.f39687a;
        canvas.drawRect(new RectF((float) (i17 + i18), (float) i17, f10, f11 - ((float) i18)), paint);
    }

    private void g(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39688b;
        int i11 = this.f39689c;
        RectF rectF = new RectF(f10 - ((float) i10), (float) i11, f10, (float) (i11 + i10));
        int i12 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i12, (float) i12, paint);
        int i13 = this.f39689c;
        int i14 = this.f39688b;
        RectF rectF2 = new RectF((float) i13, f11 - ((float) i14), (float) (i13 + i14), f11);
        int i15 = this.f39687a;
        canvas.drawRoundRect(rectF2, (float) i15, (float) i15, paint);
        int i16 = this.f39689c;
        int i17 = this.f39687a;
        canvas.drawRect(new RectF((float) i16, (float) i16, f10 - ((float) i17), f11 - ((float) i17)), paint);
        int i18 = this.f39689c;
        int i19 = this.f39687a;
        canvas.drawRect(new RectF((float) (i18 + i19), (float) (i18 + i19), f10, f11), paint);
    }

    private void h(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39689c;
        RectF rectF = new RectF((float) i10, (float) i10, (float) (i10 + this.f39688b), f11);
        int i11 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i11, (float) i11, paint);
        int i12 = this.f39689c;
        canvas.drawRect(new RectF((float) (this.f39687a + i12), (float) i12, f10, f11), paint);
    }

    private void i(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39689c;
        RectF rectF = new RectF((float) i10, (float) i10, f10, (float) (i10 + this.f39688b));
        int i11 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i11, (float) i11, paint);
        RectF rectF2 = new RectF(f10 - ((float) this.f39688b), (float) this.f39689c, f10, f11);
        int i12 = this.f39687a;
        canvas.drawRoundRect(rectF2, (float) i12, (float) i12, paint);
        int i13 = this.f39689c;
        int i14 = this.f39687a;
        canvas.drawRect(new RectF((float) i13, (float) (i13 + i14), f10 - ((float) i14), f11), paint);
    }

    private void j(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39689c;
        RectF rectF = new RectF((float) i10, (float) i10, f10, (float) (i10 + this.f39688b));
        int i11 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i11, (float) i11, paint);
        int i12 = this.f39689c;
        RectF rectF2 = new RectF((float) i12, (float) i12, (float) (i12 + this.f39688b), f11);
        int i13 = this.f39687a;
        canvas.drawRoundRect(rectF2, (float) i13, (float) i13, paint);
        int i14 = this.f39689c;
        int i15 = this.f39687a;
        canvas.drawRect(new RectF((float) (i14 + i15), (float) (i14 + i15), f10, f11), paint);
    }

    private void k(Canvas canvas, Paint paint, float f10, float f11) {
        RectF rectF = new RectF((float) this.f39689c, f11 - ((float) this.f39688b), f10, f11);
        int i10 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i10, (float) i10, paint);
        RectF rectF2 = new RectF(f10 - ((float) this.f39688b), (float) this.f39689c, f10, f11);
        int i11 = this.f39687a;
        canvas.drawRoundRect(rectF2, (float) i11, (float) i11, paint);
        int i12 = this.f39689c;
        int i13 = this.f39687a;
        canvas.drawRect(new RectF((float) i12, (float) i12, f10 - ((float) i13), f11 - ((float) i13)), paint);
    }

    private void l(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39689c;
        RectF rectF = new RectF((float) i10, (float) i10, (float) (i10 + this.f39688b), f11);
        int i11 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i11, (float) i11, paint);
        RectF rectF2 = new RectF((float) this.f39689c, f11 - ((float) this.f39688b), f10, f11);
        int i12 = this.f39687a;
        canvas.drawRoundRect(rectF2, (float) i12, (float) i12, paint);
        int i13 = this.f39689c;
        int i14 = this.f39687a;
        canvas.drawRect(new RectF((float) (i13 + i14), (float) i13, f10, f11 - ((float) i14)), paint);
    }

    private void m(Canvas canvas, Paint paint, float f10, float f11) {
        RectF rectF = new RectF(f10 - ((float) this.f39688b), (float) this.f39689c, f10, f11);
        int i10 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i10, (float) i10, paint);
        int i11 = this.f39689c;
        canvas.drawRect(new RectF((float) i11, (float) i11, f10 - ((float) this.f39687a), f11), paint);
    }

    private void n(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39689c;
        float f12 = f10 - ((float) i10);
        float f13 = f11 - ((float) i10);
        switch (C0695a.f39691a[this.f39690d.ordinal()]) {
            case 1:
                int i11 = this.f39689c;
                RectF rectF = new RectF((float) i11, (float) i11, f12, f13);
                int i12 = this.f39687a;
                canvas.drawRoundRect(rectF, (float) i12, (float) i12, paint);
                return;
            case 2:
                o(canvas, paint, f12, f13);
                return;
            case 3:
                p(canvas, paint, f12, f13);
                return;
            case 4:
                c(canvas, paint, f12, f13);
                return;
            case 5:
                d(canvas, paint, f12, f13);
                return;
            case 6:
                q(canvas, paint, f12, f13);
                return;
            case 7:
                e(canvas, paint, f12, f13);
                return;
            case 8:
                h(canvas, paint, f12, f13);
                return;
            case 9:
                m(canvas, paint, f12, f13);
                return;
            case 10:
                k(canvas, paint, f12, f13);
                return;
            case 11:
                l(canvas, paint, f12, f13);
                return;
            case 12:
                i(canvas, paint, f12, f13);
                return;
            case 13:
                j(canvas, paint, f12, f13);
                return;
            case 14:
                f(canvas, paint, f12, f13);
                return;
            case 15:
                g(canvas, paint, f12, f13);
                return;
            default:
                int i13 = this.f39689c;
                RectF rectF2 = new RectF((float) i13, (float) i13, f12, f13);
                int i14 = this.f39687a;
                canvas.drawRoundRect(rectF2, (float) i14, (float) i14, paint);
                return;
        }
    }

    private void o(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39689c;
        int i11 = this.f39688b;
        RectF rectF = new RectF((float) i10, (float) i10, (float) (i10 + i11), (float) (i10 + i11));
        int i12 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i12, (float) i12, paint);
        int i13 = this.f39689c;
        int i14 = this.f39687a;
        canvas.drawRect(new RectF((float) i13, (float) (i13 + i14), (float) (i13 + i14), f11), paint);
        int i15 = this.f39689c;
        canvas.drawRect(new RectF((float) (this.f39687a + i15), (float) i15, f10, f11), paint);
    }

    private void p(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39688b;
        int i11 = this.f39689c;
        RectF rectF = new RectF(f10 - ((float) i10), (float) i11, f10, (float) (i11 + i10));
        int i12 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i12, (float) i12, paint);
        int i13 = this.f39689c;
        canvas.drawRect(new RectF((float) i13, (float) i13, f10 - ((float) this.f39687a), f11), paint);
        int i14 = this.f39687a;
        canvas.drawRect(new RectF(f10 - ((float) i14), (float) (this.f39689c + i14), f10, f11), paint);
    }

    private void q(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.f39689c;
        RectF rectF = new RectF((float) i10, (float) i10, f10, (float) (i10 + this.f39688b));
        int i11 = this.f39687a;
        canvas.drawRoundRect(rectF, (float) i11, (float) i11, paint);
        int i12 = this.f39689c;
        canvas.drawRect(new RectF((float) i12, (float) (i12 + this.f39687a), f10, f11), paint);
    }

    public String a() {
        return "RoundedTransformation(radius=" + this.f39687a + ", margin=" + this.f39689c + ", diameter=" + this.f39688b + ", cornerType=" + this.f39690d.name() + ")";
    }

    public Bitmap b(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        n(canvas, paint, (float) width, (float) height);
        bitmap.recycle();
        return createBitmap;
    }
}
