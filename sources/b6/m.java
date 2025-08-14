package b6;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.Nullable;
import b6.l;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import n6.f;
import n6.j;
import n6.k;
import r5.g;
import r5.h;
import r5.i;
import u5.v;
import v5.d;

public final class m {

    /* renamed from: f  reason: collision with root package name */
    public static final g<r5.b> f8162f = g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", r5.b.DEFAULT);

    /* renamed from: g  reason: collision with root package name */
    public static final g<i> f8163g = g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", i.SRGB);
    @Deprecated

    /* renamed from: h  reason: collision with root package name */
    public static final g<l> f8164h = l.f8160h;

    /* renamed from: i  reason: collision with root package name */
    public static final g<Boolean> f8165i;

    /* renamed from: j  reason: collision with root package name */
    public static final g<Boolean> f8166j;

    /* renamed from: k  reason: collision with root package name */
    private static final Set<String> f8167k = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"image/vnd.wap.wbmp", "image/x-ico"})));

    /* renamed from: l  reason: collision with root package name */
    private static final b f8168l = new a();

    /* renamed from: m  reason: collision with root package name */
    private static final Set<ImageHeaderParser.ImageType> f8169m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));

    /* renamed from: n  reason: collision with root package name */
    private static final Queue<BitmapFactory.Options> f8170n = k.e(0);

    /* renamed from: a  reason: collision with root package name */
    private final d f8171a;

    /* renamed from: b  reason: collision with root package name */
    private final DisplayMetrics f8172b;

    /* renamed from: c  reason: collision with root package name */
    private final v5.b f8173c;

    /* renamed from: d  reason: collision with root package name */
    private final List<ImageHeaderParser> f8174d;

    /* renamed from: e  reason: collision with root package name */
    private final r f8175e = r.a();

    class a implements b {
        a() {
        }

        public void a(d dVar, Bitmap bitmap) {
        }

        public void b() {
        }
    }

    public interface b {
        void a(d dVar, Bitmap bitmap) throws IOException;

        void b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f8165i = g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f8166j = g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
    }

    public m(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, d dVar, v5.b bVar) {
        this.f8174d = list;
        this.f8172b = (DisplayMetrics) j.d(displayMetrics);
        this.f8171a = (d) j.d(dVar);
        this.f8173c = (v5.b) j.d(bVar);
    }

    private static int a(double d10) {
        int j10 = j(d10);
        int u10 = u(((double) j10) * d10);
        return u((d10 / ((double) (((float) u10) / ((float) j10)))) * ((double) u10));
    }

    private void b(InputStream inputStream, r5.b bVar, boolean z10, boolean z11, BitmapFactory.Options options, int i10, int i11) {
        Bitmap.Config config;
        if (!this.f8175e.e(i10, i11, options, z10, z11)) {
            if (bVar != r5.b.PREFER_ARGB_8888) {
                boolean z12 = false;
                try {
                    z12 = com.bumptech.glide.load.a.b(this.f8174d, inputStream, this.f8173c).hasAlpha();
                } catch (IOException e10) {
                    if (Log.isLoggable("Downsampler", 3)) {
                        Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + bVar, e10);
                    }
                }
                if (z12) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                options.inPreferredConfig = config;
                if (config == Bitmap.Config.RGB_565) {
                    options.inDither = true;
                    return;
                }
                return;
            }
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        }
    }

    private static void c(ImageHeaderParser.ImageType imageType, InputStream inputStream, b bVar, d dVar, l lVar, int i10, int i11, int i12, int i13, int i14, BitmapFactory.Options options) throws IOException {
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        double d10;
        ImageHeaderParser.ImageType imageType2 = imageType;
        l lVar2 = lVar;
        int i21 = i11;
        int i22 = i12;
        int i23 = i13;
        int i24 = i14;
        BitmapFactory.Options options2 = options;
        if (i21 <= 0 || i22 <= 0) {
            String str = "Downsampler";
            String str2 = "x";
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to determine dimensions for: " + imageType2 + " with target [" + i23 + str2 + i24 + "]");
                return;
            }
            return;
        }
        if (o(i10)) {
            i15 = i21;
            i16 = i22;
        } else {
            i16 = i21;
            i15 = i22;
        }
        float b10 = lVar2.b(i16, i15, i23, i24);
        if (b10 > 0.0f) {
            l.g a10 = lVar2.a(i16, i15, i23, i24);
            if (a10 != null) {
                float f10 = (float) i16;
                float f11 = (float) i15;
                int u10 = i16 / u((double) (b10 * f10));
                int u11 = i15 / u((double) (b10 * f11));
                l.g gVar = l.g.MEMORY;
                if (a10 == gVar) {
                    i17 = Math.max(u10, u11);
                } else {
                    i17 = Math.min(u10, u11);
                }
                int i25 = Build.VERSION.SDK_INT;
                String str3 = "x";
                String str4 = "Downsampler";
                if (i25 > 23 || !f8167k.contains(options2.outMimeType)) {
                    int max = Math.max(1, Integer.highestOneBit(i17));
                    if (a10 == gVar && ((float) max) < 1.0f / b10) {
                        max <<= 1;
                    }
                    i18 = max;
                } else {
                    i18 = 1;
                }
                options2.inSampleSize = i18;
                if (imageType2 == ImageHeaderParser.ImageType.JPEG) {
                    float min = (float) Math.min(i18, 8);
                    i19 = (int) Math.ceil((double) (f10 / min));
                    i20 = (int) Math.ceil((double) (f11 / min));
                    int i26 = i18 / 8;
                    if (i26 > 0) {
                        i19 /= i26;
                        i20 /= i26;
                    }
                } else {
                    if (imageType2 == ImageHeaderParser.ImageType.PNG || imageType2 == ImageHeaderParser.ImageType.PNG_A) {
                        float f12 = (float) i18;
                        i19 = (int) Math.floor((double) (f10 / f12));
                        d10 = Math.floor((double) (f11 / f12));
                    } else if (imageType2 == ImageHeaderParser.ImageType.WEBP || imageType2 == ImageHeaderParser.ImageType.WEBP_A) {
                        if (i25 >= 24) {
                            float f13 = (float) i18;
                            i19 = Math.round(f10 / f13);
                            i20 = Math.round(f11 / f13);
                        } else {
                            float f14 = (float) i18;
                            i19 = (int) Math.floor((double) (f10 / f14));
                            d10 = Math.floor((double) (f11 / f14));
                        }
                    } else if (i16 % i18 == 0 && i15 % i18 == 0) {
                        i19 = i16 / i18;
                        i20 = i15 / i18;
                    } else {
                        int[] k10 = k(inputStream, options2, bVar, dVar);
                        i19 = k10[0];
                        i20 = k10[1];
                    }
                    i20 = (int) d10;
                }
                double b11 = (double) lVar2.b(i19, i20, i23, i24);
                options2.inTargetDensity = a(b11);
                options2.inDensity = j(b11);
                if (p(options)) {
                    options2.inScaled = true;
                } else {
                    options2.inTargetDensity = 0;
                    options2.inDensity = 0;
                }
                String str5 = str4;
                if (Log.isLoggable(str5, 2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Calculate scaling, source: [");
                    sb2.append(i11);
                    String str6 = str3;
                    sb2.append(str6);
                    sb2.append(i12);
                    sb2.append("], degreesToRotate: ");
                    sb2.append(i10);
                    sb2.append(", target: [");
                    sb2.append(i23);
                    sb2.append(str6);
                    sb2.append(i24);
                    sb2.append("], power of two scaled: [");
                    sb2.append(i19);
                    sb2.append(str6);
                    sb2.append(i20);
                    sb2.append("], exact scale factor: ");
                    sb2.append(b10);
                    sb2.append(", power of 2 sample size: ");
                    sb2.append(i18);
                    sb2.append(", adjusted scale factor: ");
                    sb2.append(b11);
                    sb2.append(", target density: ");
                    sb2.append(options2.inTargetDensity);
                    sb2.append(", density: ");
                    sb2.append(options2.inDensity);
                    Log.v(str5, sb2.toString());
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        int i27 = i21;
        String str7 = "x";
        throw new IllegalArgumentException("Cannot scale with factor: " + b10 + " from: " + lVar2 + ", source: [" + i27 + str7 + i22 + "], target: [" + i23 + str7 + i24 + "]");
    }

    private Bitmap f(InputStream inputStream, BitmapFactory.Options options, l lVar, r5.b bVar, i iVar, boolean z10, int i10, int i11, boolean z11, b bVar2) throws IOException {
        boolean z12;
        int i12;
        int i13;
        int i14;
        String str;
        int i15;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        int i16;
        int i17;
        float f10;
        InputStream inputStream2 = inputStream;
        BitmapFactory.Options options2 = options;
        b bVar3 = bVar2;
        long b10 = f.b();
        int[] k10 = k(inputStream2, options2, bVar3, this.f8171a);
        boolean z13 = false;
        int i18 = k10[0];
        int i19 = k10[1];
        String str2 = options2.outMimeType;
        if (i18 == -1 || i19 == -1) {
            z12 = false;
        } else {
            z12 = z10;
        }
        int a10 = com.bumptech.glide.load.a.a(this.f8174d, inputStream2, this.f8173c);
        int g10 = x.g(a10);
        boolean j10 = x.j(a10);
        int i20 = i10;
        if (i20 == Integer.MIN_VALUE) {
            i13 = i11;
            if (o(g10)) {
                i12 = i19;
            } else {
                i12 = i18;
            }
        } else {
            i13 = i11;
            i12 = i20;
        }
        if (i13 != Integer.MIN_VALUE) {
            i14 = i13;
        } else if (o(g10)) {
            i14 = i18;
        } else {
            i14 = i19;
        }
        ImageHeaderParser.ImageType b11 = com.bumptech.glide.load.a.b(this.f8174d, inputStream2, this.f8173c);
        ImageHeaderParser.ImageType imageType = b11;
        c(b11, inputStream, bVar2, this.f8171a, lVar, g10, i18, i19, i12, i14, options);
        int i21 = a10;
        String str3 = str2;
        int i22 = i19;
        int i23 = i18;
        b bVar4 = bVar3;
        BitmapFactory.Options options3 = options2;
        b(inputStream, bVar, z12, j10, options, i12, i14);
        int i24 = Build.VERSION.SDK_INT;
        int i25 = options3.inSampleSize;
        if (w(imageType)) {
            if (i23 < 0 || i22 < 0 || !z11) {
                if (p(options)) {
                    f10 = ((float) options3.inTargetDensity) / ((float) options3.inDensity);
                } else {
                    f10 = 1.0f;
                }
                int i26 = options3.inSampleSize;
                float f11 = (float) i26;
                i17 = Math.round(((float) ((int) Math.ceil((double) (((float) i23) / f11)))) * f10);
                i16 = Math.round(((float) ((int) Math.ceil((double) (((float) i22) / f11)))) * f10);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Calculated target [" + i17 + "x" + i16 + "] for source [" + i23 + "x" + i22 + "], sampleSize: " + i26 + ", targetDensity: " + options3.inTargetDensity + ", density: " + options3.inDensity + ", density multiplier: " + f10);
                }
            } else {
                str = "Downsampler";
                i17 = i12;
                i16 = i14;
            }
            if (i17 > 0 && i16 > 0) {
                v(options3, this.f8171a, i17, i16);
            }
        } else {
            str = "Downsampler";
        }
        if (i24 >= 28) {
            if (iVar == i.DISPLAY_P3 && (colorSpace = options3.outColorSpace) != null && colorSpace.isWideGamut()) {
                z13 = true;
            }
            if (z13) {
                named = ColorSpace.Named.DISPLAY_P3;
            } else {
                named = ColorSpace.Named.SRGB;
            }
            options3.inPreferredColorSpace = ColorSpace.get(named);
        } else if (i24 >= 26) {
            options3.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        Bitmap g11 = g(inputStream, options3, bVar4, this.f8171a);
        bVar4.a(this.f8171a, g11);
        if (Log.isLoggable(str, 2)) {
            i15 = i21;
            q(i23, i22, str3, options, g11, i10, i11, b10);
        } else {
            i15 = i21;
        }
        Bitmap bitmap = null;
        if (g11 != null) {
            g11.setDensity(this.f8172b.densityDpi);
            bitmap = x.k(this.f8171a, g11, i15);
            if (!g11.equals(bitmap)) {
                this.f8171a.b(g11);
            }
        }
        return bitmap;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:23|24) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        throw r1;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x005d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.graphics.Bitmap g(java.io.InputStream r6, android.graphics.BitmapFactory.Options r7, b6.m.b r8, v5.d r9) throws java.io.IOException {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r7.inJustDecodeBounds
            if (r1 == 0) goto L_0x000c
            r1 = 10485760(0xa00000, float:1.469368E-38)
            r6.mark(r1)
            goto L_0x000f
        L_0x000c:
            r8.b()
        L_0x000f:
            int r1 = r7.outWidth
            int r2 = r7.outHeight
            java.lang.String r3 = r7.outMimeType
            java.util.concurrent.locks.Lock r4 = b6.x.f()
            r4.lock()
            r4 = 0
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeStream(r6, r4, r7)     // Catch:{ IllegalArgumentException -> 0x0032 }
            java.util.concurrent.locks.Lock r9 = b6.x.f()
            r9.unlock()
            boolean r7 = r7.inJustDecodeBounds
            if (r7 == 0) goto L_0x002f
            r6.reset()
        L_0x002f:
            return r8
        L_0x0030:
            r6 = move-exception
            goto L_0x005f
        L_0x0032:
            r5 = move-exception
            java.io.IOException r1 = r(r5, r1, r2, r3, r7)     // Catch:{ all -> 0x0030 }
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x0043
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch:{ all -> 0x0030 }
        L_0x0043:
            android.graphics.Bitmap r0 = r7.inBitmap     // Catch:{ all -> 0x0030 }
            if (r0 == 0) goto L_0x005e
            r6.reset()     // Catch:{ IOException -> 0x005d }
            android.graphics.Bitmap r0 = r7.inBitmap     // Catch:{ IOException -> 0x005d }
            r9.b(r0)     // Catch:{ IOException -> 0x005d }
            r7.inBitmap = r4     // Catch:{ IOException -> 0x005d }
            android.graphics.Bitmap r6 = g(r6, r7, r8, r9)     // Catch:{ IOException -> 0x005d }
            java.util.concurrent.locks.Lock r7 = b6.x.f()
            r7.unlock()
            return r6
        L_0x005d:
            throw r1     // Catch:{ all -> 0x0030 }
        L_0x005e:
            throw r1     // Catch:{ all -> 0x0030 }
        L_0x005f:
            java.util.concurrent.locks.Lock r7 = b6.x.f()
            r7.unlock()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b6.m.g(java.io.InputStream, android.graphics.BitmapFactory$Options, b6.m$b, v5.d):android.graphics.Bitmap");
    }

    @TargetApi(19)
    @Nullable
    private static String h(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options i() {
        BitmapFactory.Options poll;
        synchronized (m.class) {
            Queue<BitmapFactory.Options> queue = f8170n;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                t(poll);
            }
        }
        return poll;
    }

    private static int j(double d10) {
        if (d10 > 1.0d) {
            d10 = 1.0d / d10;
        }
        return (int) Math.round(d10 * 2.147483647E9d);
    }

    private static int[] k(InputStream inputStream, BitmapFactory.Options options, b bVar, d dVar) throws IOException {
        options.inJustDecodeBounds = true;
        g(inputStream, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String l(BitmapFactory.Options options) {
        return h(options.inBitmap);
    }

    private static boolean o(int i10) {
        return i10 == 90 || i10 == 270;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r1.inDensity;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean p(android.graphics.BitmapFactory.Options r1) {
        /*
            int r0 = r1.inTargetDensity
            if (r0 <= 0) goto L_0x000c
            int r1 = r1.inDensity
            if (r1 <= 0) goto L_0x000c
            if (r0 == r1) goto L_0x000c
            r1 = 1
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b6.m.p(android.graphics.BitmapFactory$Options):boolean");
    }

    private static void q(int i10, int i11, String str, BitmapFactory.Options options, Bitmap bitmap, int i12, int i13, long j10) {
        Log.v("Downsampler", "Decoded " + h(bitmap) + " from [" + i10 + "x" + i11 + "] " + str + " with inBitmap " + l(options) + " for [" + i12 + "x" + i13 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + f.a(j10));
    }

    private static IOException r(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i10 + ", outHeight: " + i11 + ", outMimeType: " + str + ", inBitmap: " + l(options), illegalArgumentException);
    }

    private static void s(BitmapFactory.Options options) {
        t(options);
        Queue<BitmapFactory.Options> queue = f8170n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void t(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int u(double d10) {
        return (int) (d10 + 0.5d);
    }

    @TargetApi(26)
    private static void v(BitmapFactory.Options options, d dVar, int i10, int i11) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig != Bitmap.Config.HARDWARE) {
            config = options.outConfig;
        } else {
            return;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = dVar.e(i10, i11, config);
    }

    private boolean w(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public v<Bitmap> d(InputStream inputStream, int i10, int i11, h hVar) throws IOException {
        return e(inputStream, i10, i11, hVar, f8168l);
    }

    public v<Bitmap> e(InputStream inputStream, int i10, int i11, h hVar, b bVar) throws IOException {
        boolean z10;
        h hVar2 = hVar;
        j.a(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.f8173c.e(65536, byte[].class);
        BitmapFactory.Options i12 = i();
        i12.inTempStorage = bArr;
        r5.b bVar2 = (r5.b) hVar2.c(f8162f);
        i iVar = (i) hVar2.c(f8163g);
        l lVar = (l) hVar2.c(l.f8160h);
        boolean booleanValue = ((Boolean) hVar2.c(f8165i)).booleanValue();
        g gVar = f8166j;
        if (hVar2.c(gVar) == null || !((Boolean) hVar2.c(gVar)).booleanValue()) {
            z10 = false;
        } else {
            z10 = true;
        }
        try {
            return e.d(f(inputStream, i12, lVar, bVar2, iVar, z10, i10, i11, booleanValue, bVar), this.f8171a);
        } finally {
            s(i12);
            this.f8173c.put(bArr);
        }
    }

    public boolean m(InputStream inputStream) {
        return true;
    }

    public boolean n(ByteBuffer byteBuffer) {
        return true;
    }
}
