package z3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.p;
import okio.c0;
import okio.e;
import okio.g;
import okio.k;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0003\u001c\u001b&B\u000f\u0012\u0006\u0010#\u001a\u00020!¢\u0006\u0004\b$\u0010%J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J$\u0010\u0015\u001a\u00020\u0014*\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J0\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u001a\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u001a2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J3\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lz3/a;", "Lz3/f;", "Lx3/a;", "pool", "Lokio/c0;", "source", "Lg4/g;", "size", "Lz3/j;", "options", "Lz3/c;", "f", "", "mimeType", "", "g", "Landroid/graphics/BitmapFactory$Options;", "isFlipped", "", "rotationDegrees", "Landroid/graphics/Bitmap$Config;", "e", "Landroid/graphics/Bitmap;", "inBitmap", "config", "d", "Lokio/g;", "b", "a", "(Lx3/a;Lokio/g;Lg4/g;Lz3/j;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "Landroid/content/Context;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "c", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class a implements f {

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f16355c = {"image/jpeg", MimeTypes.IMAGE_WEBP, MimeTypes.IMAGE_HEIC, MimeTypes.IMAGE_HEIF};

    /* renamed from: d  reason: collision with root package name */
    public static final C0229a f16356d = new C0229a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Paint f16357a = new Paint(3);

    /* renamed from: b  reason: collision with root package name */
    private final Context f16358b;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lz3/a$a;", "", "", "MIME_TYPE_HEIC", "Ljava/lang/String;", "MIME_TYPE_HEIF", "MIME_TYPE_JPEG", "MIME_TYPE_WEBP", "", "SUPPORTED_EXIF_MIME_TYPES", "[Ljava/lang/String;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: z3.a$a  reason: collision with other inner class name */
    public static final class C0229a {
        private C0229a() {
        }

        public /* synthetic */ C0229a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R4\u0010\r\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\u000e\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b8\u0006@BX\u000e¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0012"}, d2 = {"Lz3/a$b;", "Lokio/k;", "Lokio/e;", "sink", "", "byteCount", "read", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<set-?>", "a", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "exception", "Lokio/c0;", "delegate", "<init>", "(Lokio/c0;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    private static final class b extends k {

        /* renamed from: a  reason: collision with root package name */
        private Exception f16359a;

        public b(@NotNull c0 c0Var) {
            super(c0Var);
        }

        public final Exception a() {
            return this.f16359a;
        }

        public long read(@NotNull e eVar, long j10) {
            try {
                return super.read(eVar, j10);
            } catch (Exception e10) {
                this.f16359a = e10;
                throw e10;
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J \u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lz3/a$c;", "Ljava/io/InputStream;", "", "read", "", "b", "off", "len", "", "n", "skip", "available", "", "close", "readlimit", "mark", "reset", "", "markSupported", "a", "Ljava/io/InputStream;", "delegate", "<init>", "(Ljava/io/InputStream;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    private static final class c extends InputStream {

        /* renamed from: a  reason: collision with root package name */
        private final InputStream f16360a;

        public c(@NotNull InputStream inputStream) {
            this.f16360a = inputStream;
        }

        public int available() {
            return 1073741824;
        }

        public void close() {
            this.f16360a.close();
        }

        public void mark(int i10) {
            this.f16360a.mark(i10);
        }

        public boolean markSupported() {
            return this.f16360a.markSupported();
        }

        public int read() {
            return this.f16360a.read();
        }

        public void reset() {
            this.f16360a.reset();
        }

        public long skip(long j10) {
            return this.f16360a.skip(j10);
        }

        public int read(@NotNull byte[] bArr) {
            return this.f16360a.read(bArr);
        }

        public int read(@NotNull byte[] bArr, int i10, int i11) {
            return this.f16360a.read(bArr, i10, i11);
        }
    }

    public a(@NotNull Context context) {
        this.f16358b = context;
    }

    private final Bitmap d(x3.a aVar, Bitmap bitmap, Bitmap.Config config, boolean z10, int i10) {
        boolean z11;
        Bitmap bitmap2;
        if (i10 > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z10 && !z11) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width = ((float) bitmap.getWidth()) / 2.0f;
        float height = ((float) bitmap.getHeight()) / 2.0f;
        if (z10) {
            matrix.postScale(-1.0f, 1.0f, width, height);
        }
        if (z11) {
            matrix.postRotate((float) i10, width, height);
        }
        RectF rectF = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight());
        matrix.mapRect(rectF);
        float f10 = rectF.left;
        if (!(f10 == 0.0f && rectF.top == 0.0f)) {
            matrix.postTranslate(-f10, -rectF.top);
        }
        if (i10 == 90 || i10 == 270) {
            bitmap2 = aVar.c(bitmap.getHeight(), bitmap.getWidth(), config);
        } else {
            bitmap2 = aVar.c(bitmap.getWidth(), bitmap.getHeight(), config);
        }
        new Canvas(bitmap2).drawBitmap(bitmap, matrix, this.f16357a);
        aVar.b(bitmap);
        return bitmap2;
    }

    private final Bitmap.Config e(BitmapFactory.Options options, j jVar, boolean z10, int i10) {
        Bitmap.Config d10 = jVar.d();
        if (z10 || i10 > 0) {
            d10 = k4.a.e(d10);
        }
        if (jVar.b() && d10 == Bitmap.Config.ARGB_8888 && Intrinsics.a(options.outMimeType, "image/jpeg")) {
            d10 = Bitmap.Config.RGB_565;
        }
        if (Build.VERSION.SDK_INT < 26 || options.outConfig != Bitmap.Config.RGBA_F16 || d10 == Bitmap.Config.HARDWARE) {
            return d10;
        }
        return Bitmap.Config.RGBA_F16;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x01c1, code lost:
        r2.b(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01c4, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01b1, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01b2, code lost:
        r6 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:?, code lost:
        al.c.a(r3, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01b6, code lost:
        throw r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01b7, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01b8, code lost:
        if (r4 != null) goto L_0x01ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01ba, code lost:
        r2.b(r4);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:65:0x0161, B:89:0x01b0] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final z3.c f(x3.a r26, okio.c0 r27, g4.g r28, z3.j r29) {
        /*
            r25 = this;
            r7 = r25
            r2 = r26
            r0 = r28
            android.graphics.BitmapFactory$Options r8 = new android.graphics.BitmapFactory$Options
            r8.<init>()
            z3.a$b r1 = new z3.a$b
            r3 = r27
            r1.<init>(r3)
            okio.g r3 = okio.p.d(r1)
            r9 = 1
            r8.inJustDecodeBounds = r9
            okio.g r4 = r3.peek()
            java.io.InputStream r4 = r4.V0()
            r5 = 0
            android.graphics.BitmapFactory.decodeStream(r4, r5, r8)
            java.lang.Exception r4 = r1.a()
            if (r4 != 0) goto L_0x01c5
            r10 = 0
            r8.inJustDecodeBounds = r10
            java.lang.String r4 = r8.outMimeType
            boolean r4 = r7.g(r4)
            if (r4 == 0) goto L_0x0052
            androidx.exifinterface.media.a r4 = new androidx.exifinterface.media.a
            z3.a$c r6 = new z3.a$c
            okio.g r11 = r3.peek()
            java.io.InputStream r11 = r11.V0()
            r6.<init>(r11)
            r4.<init>((java.io.InputStream) r6)
            boolean r6 = r4.D()
            int r4 = r4.s()
            r11 = r4
            goto L_0x0054
        L_0x0052:
            r6 = 0
            r11 = 0
        L_0x0054:
            r4 = 90
            if (r11 == r4) goto L_0x005f
            r4 = 270(0x10e, float:3.78E-43)
            if (r11 != r4) goto L_0x005d
            goto L_0x005f
        L_0x005d:
            r4 = 0
            goto L_0x0060
        L_0x005f:
            r4 = 1
        L_0x0060:
            if (r4 == 0) goto L_0x0065
            int r12 = r8.outHeight
            goto L_0x0067
        L_0x0065:
            int r12 = r8.outWidth
        L_0x0067:
            if (r4 == 0) goto L_0x006c
            int r4 = r8.outWidth
            goto L_0x006e
        L_0x006c:
            int r4 = r8.outHeight
        L_0x006e:
            r13 = r29
            android.graphics.Bitmap$Config r14 = r7.e(r8, r13, r6, r11)
            r8.inPreferredConfig = r14
            int r14 = android.os.Build.VERSION.SDK_INT
            r15 = 26
            if (r14 < r15) goto L_0x0088
            android.graphics.ColorSpace r15 = r29.c()
            if (r15 == 0) goto L_0x0088
            android.graphics.ColorSpace r15 = r29.c()
            r8.inPreferredColorSpace = r15
        L_0x0088:
            r15 = 24
            if (r14 >= r15) goto L_0x008e
            r14 = 1
            goto L_0x008f
        L_0x008e:
            r14 = 0
        L_0x008f:
            r8.inMutable = r14
            r8.inScaled = r10
            int r15 = r8.outWidth
            if (r15 <= 0) goto L_0x014d
            int r5 = r8.outHeight
            if (r5 > 0) goto L_0x009d
            goto L_0x014d
        L_0x009d:
            boolean r10 = r0 instanceof g4.c
            if (r10 != 0) goto L_0x00b2
            r8.inSampleSize = r9
            r0 = 0
            r8.inScaled = r0
            if (r14 == 0) goto L_0x0156
            android.graphics.Bitmap$Config r0 = r8.inPreferredConfig
            android.graphics.Bitmap r0 = r2.e(r15, r5, r0)
            r8.inBitmap = r0
            goto L_0x0156
        L_0x00b2:
            g4.c r0 = (g4.c) r0
            int r5 = r0.a()
            int r0 = r0.b()
            g4.f r10 = r29.i()
            int r10 = z3.e.a(r12, r4, r5, r0, r10)
            r8.inSampleSize = r10
            double r14 = (double) r12
            double r12 = (double) r10
            double r16 = r14 / r12
            double r12 = (double) r4
            double r14 = (double) r10
            double r18 = r12 / r14
            double r4 = (double) r5
            double r12 = (double) r0
            g4.f r24 = r29.i()
            r20 = r4
            r22 = r12
            double r4 = z3.e.c(r16, r18, r20, r22, r24)
            boolean r0 = r29.a()
            r12 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r0 == 0) goto L_0x00e8
            double r4 = hl.m.f(r4, r12)
        L_0x00e8:
            int r0 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r0 == 0) goto L_0x00ee
            r0 = 1
            goto L_0x00ef
        L_0x00ee:
            r0 = 0
        L_0x00ef:
            r8.inScaled = r0
            if (r0 == 0) goto L_0x0111
            double r12 = (double) r9
            r0 = 2147483647(0x7fffffff, float:NaN)
            int r10 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r10 <= 0) goto L_0x0106
            double r12 = (double) r0
            double r12 = r12 / r4
            int r10 = el.c.a(r12)
            r8.inDensity = r10
            r8.inTargetDensity = r0
            goto L_0x0111
        L_0x0106:
            r8.inDensity = r0
            double r12 = (double) r0
            double r12 = r12 * r4
            int r0 = el.c.a(r12)
            r8.inTargetDensity = r0
        L_0x0111:
            boolean r0 = r8.inMutable
            if (r0 == 0) goto L_0x0156
            int r0 = r8.inSampleSize
            if (r0 != r9) goto L_0x0128
            boolean r10 = r8.inScaled
            if (r10 != 0) goto L_0x0128
            int r0 = r8.outWidth
            int r4 = r8.outHeight
            android.graphics.Bitmap$Config r5 = r8.inPreferredConfig
            android.graphics.Bitmap r0 = r2.e(r0, r4, r5)
            goto L_0x014a
        L_0x0128:
            int r10 = r8.outWidth
            double r12 = (double) r10
            double r14 = (double) r0
            double r12 = r12 / r14
            int r10 = r8.outHeight
            double r14 = (double) r10
            double r9 = (double) r0
            double r14 = r14 / r9
            double r12 = r12 * r4
            r9 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r12 = r12 + r9
            double r12 = java.lang.Math.ceil(r12)
            int r0 = (int) r12
            double r4 = r4 * r14
            double r4 = r4 + r9
            double r4 = java.lang.Math.ceil(r4)
            int r4 = (int) r4
            android.graphics.Bitmap$Config r5 = r8.inPreferredConfig
            android.graphics.Bitmap r0 = r2.e(r0, r4, r5)
        L_0x014a:
            r8.inBitmap = r0
            goto L_0x0156
        L_0x014d:
            r0 = 1
            r8.inSampleSize = r0
            r0 = 0
            r8.inScaled = r0
            r4 = 0
            r8.inBitmap = r4
        L_0x0156:
            android.graphics.Bitmap r4 = r8.inBitmap
            java.io.InputStream r0 = r3.V0()     // Catch:{ all -> 0x01ad }
            r5 = 0
            android.graphics.Bitmap r9 = android.graphics.BitmapFactory.decodeStream(r0, r5, r8)     // Catch:{ all -> 0x01ab }
            al.c.a(r3, r5)     // Catch:{ all -> 0x01b7 }
            java.lang.Exception r0 = r1.a()     // Catch:{ all -> 0x01a8 }
            if (r0 != 0) goto L_0x01a7
            if (r9 == 0) goto L_0x019b
            android.graphics.Bitmap$Config r4 = r8.inPreferredConfig
            r1 = r25
            r2 = r26
            r3 = r9
            r5 = r6
            r6 = r11
            android.graphics.Bitmap r0 = r1.d(r2, r3, r4, r5, r6)
            r1 = 0
            r0.setDensity(r1)
            z3.c r2 = new z3.c
            android.content.Context r3 = r7.f16358b
            android.content.res.Resources r3 = r3.getResources()
            android.graphics.drawable.BitmapDrawable r4 = new android.graphics.drawable.BitmapDrawable
            r4.<init>(r3, r0)
            int r0 = r8.inSampleSize
            r3 = 1
            if (r0 > r3) goto L_0x0196
            boolean r0 = r8.inScaled
            if (r0 == 0) goto L_0x0194
            goto L_0x0196
        L_0x0194:
            r9 = 0
            goto L_0x0197
        L_0x0196:
            r9 = 1
        L_0x0197:
            r2.<init>(r4, r9)
            return r2
        L_0x019b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "BitmapFactory returned a null Bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network or disk) as it's not encoded as a valid image format."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01a7:
            throw r0     // Catch:{ all -> 0x01a8 }
        L_0x01a8:
            r0 = move-exception
            r5 = r9
            goto L_0x01b8
        L_0x01ab:
            r0 = move-exception
            goto L_0x01af
        L_0x01ad:
            r0 = move-exception
            r5 = 0
        L_0x01af:
            r1 = r0
            throw r1     // Catch:{ all -> 0x01b1 }
        L_0x01b1:
            r0 = move-exception
            r6 = r0
            al.c.a(r3, r1)     // Catch:{ all -> 0x01b7 }
            throw r6     // Catch:{ all -> 0x01b7 }
        L_0x01b7:
            r0 = move-exception
        L_0x01b8:
            if (r4 == 0) goto L_0x01bd
            r2.b(r4)
        L_0x01bd:
            if (r5 == r4) goto L_0x01c4
            if (r5 == 0) goto L_0x01c4
            r2.b(r5)
        L_0x01c4:
            throw r0
        L_0x01c5:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.a.f(x3.a, okio.c0, g4.g, z3.j):z3.c");
    }

    private final boolean g(String str) {
        return str != null && m.z(f16355c, str);
    }

    public Object a(@NotNull x3.a aVar, @NotNull g gVar, @NotNull g4.g gVar2, @NotNull j jVar, @NotNull d<? super c> dVar) {
        i iVar;
        p pVar = new p(c.d(dVar), 1);
        pVar.C();
        try {
            iVar = new i(pVar, gVar);
            pVar.resumeWith(t.b(f(aVar, iVar, gVar2, jVar)));
            iVar.a();
            Object z10 = pVar.z();
            if (z10 == d.f()) {
                h.c(dVar);
            }
            return z10;
        } catch (Exception e10) {
            if ((e10 instanceof InterruptedException) || (e10 instanceof InterruptedIOException)) {
                throw new CancellationException("Blocking call was interrupted due to parent cancellation.").initCause(e10);
            }
            throw e10;
        } catch (Throwable th2) {
            iVar.a();
            throw th2;
        }
    }

    public boolean b(@NotNull g gVar, String str) {
        return true;
    }
}
