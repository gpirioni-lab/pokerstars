package com.urbanairship.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import yi.d;

public final class ImageUtils {

    public static final class DrawableResult {
        public final long bytes;
        public final Drawable drawable;

        private DrawableResult(Drawable drawable2, long j10) {
            this.drawable = drawable2;
            this.bytes = j10;
        }
    }

    private interface b<T> {
        T a(File file) throws IOException;
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        final int f38025a;

        /* renamed from: b  reason: collision with root package name */
        final int f38026b;

        c(int i10, int i11) {
            this.f38025a = i10;
            this.f38026b = i11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f38025a == cVar.f38025a && this.f38026b == cVar.f38026b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return androidx.core.util.c.b(Integer.valueOf(this.f38025a), Integer.valueOf(this.f38026b));
        }
    }

    private ImageUtils() {
    }

    public static int calculateInSampleSize(int i10, int i11, int i12, int i13) {
        int i14 = 1;
        if (i11 > i13 || i10 > i12) {
            int i15 = i11 / 2;
            int i16 = i10 / 2;
            while (true) {
                if (i15 / i14 <= i13 && i16 / i14 <= i12) {
                    break;
                }
                i14 *= 2;
            }
        }
        return i14;
    }

    @NonNull
    public static c calculateTargetSize(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i10 == 0 || i11 == 0) {
            throw new IllegalArgumentException("Failed to calculate target size! width and height must be greater than zero.");
        } else if (i12 == 0 && i13 == 0) {
            throw new IllegalArgumentException("Failed to calculate target size! reqWidth and reqHeight may not both be zero.");
        } else {
            if (i12 != 0) {
                i14 = i12;
            } else if (i14 <= 0) {
                i14 = (int) (((double) i13) * (((double) i10) / ((double) i11)));
            }
            if (i13 == 0) {
                if (i15 > 0) {
                    i13 = i15;
                } else {
                    i13 = (int) (((double) i12) * (((double) i11) / ((double) i10)));
                }
            }
            return new c(i14, i13);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00bd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static <T> T e(@androidx.annotation.NonNull android.content.Context r7, @androidx.annotation.NonNull java.net.URL r8, com.urbanairship.util.ImageUtils.b<T> r9) throws java.io.IOException {
        /*
            java.lang.String r0 = "Deleted temp file: %s"
            java.lang.String r1 = "Failed to delete temp file: %s"
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r4 = 0
            r3[r4] = r8
            java.lang.String r5 = "Fetching image from: %s"
            com.urbanairship.UALog.v((java.lang.String) r5, (java.lang.Object[]) r3)
            r3 = 0
            java.lang.String r5 = r8.toString()     // Catch:{ URISyntaxException -> 0x0083, all -> 0x0080 }
            boolean r5 = android.webkit.URLUtil.isFileUrl(r5)     // Catch:{ URISyntaxException -> 0x0083, all -> 0x0080 }
            if (r5 == 0) goto L_0x0025
            java.io.File r7 = new java.io.File     // Catch:{ URISyntaxException -> 0x0083, all -> 0x0080 }
            java.net.URI r5 = r8.toURI()     // Catch:{ URISyntaxException -> 0x0083, all -> 0x0080 }
            r7.<init>(r5)     // Catch:{ URISyntaxException -> 0x0083, all -> 0x0080 }
            r5 = 0
            goto L_0x005b
        L_0x0025:
            java.lang.String r5 = "ua_"
            java.lang.String r6 = ".temp"
            java.io.File r7 = r7.getCacheDir()     // Catch:{ URISyntaxException -> 0x0083, all -> 0x0080 }
            java.io.File r7 = java.io.File.createTempFile(r5, r6, r7)     // Catch:{ URISyntaxException -> 0x0083, all -> 0x0080 }
            com.urbanairship.util.FileUtils$DownloadResult r5 = com.urbanairship.util.FileUtils.downloadFile(r8, r7)     // Catch:{ URISyntaxException -> 0x007e, all -> 0x0079 }
            boolean r5 = r5.isSuccess     // Catch:{ URISyntaxException -> 0x007e, all -> 0x0079 }
            if (r5 != 0) goto L_0x005a
            java.lang.String r9 = "Failed to fetch image from: %s"
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ URISyntaxException -> 0x007e, all -> 0x0079 }
            r5[r4] = r8     // Catch:{ URISyntaxException -> 0x007e, all -> 0x0079 }
            com.urbanairship.UALog.v((java.lang.String) r9, (java.lang.Object[]) r5)     // Catch:{ URISyntaxException -> 0x007e, all -> 0x0079 }
            if (r7 == 0) goto L_0x0059
            boolean r8 = r7.delete()
            if (r8 == 0) goto L_0x0052
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r4] = r7
            com.urbanairship.UALog.v((java.lang.String) r0, (java.lang.Object[]) r8)
            goto L_0x0059
        L_0x0052:
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r4] = r7
            com.urbanairship.UALog.v((java.lang.String) r1, (java.lang.Object[]) r8)
        L_0x0059:
            return r3
        L_0x005a:
            r5 = 1
        L_0x005b:
            java.lang.Object r8 = r9.a(r7)     // Catch:{ URISyntaxException -> 0x0085 }
            if (r5 == 0) goto L_0x0078
            if (r7 == 0) goto L_0x0078
            boolean r9 = r7.delete()
            if (r9 == 0) goto L_0x0071
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r9[r4] = r7
            com.urbanairship.UALog.v((java.lang.String) r0, (java.lang.Object[]) r9)
            goto L_0x0078
        L_0x0071:
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r9[r4] = r7
            com.urbanairship.UALog.v((java.lang.String) r1, (java.lang.Object[]) r9)
        L_0x0078:
            return r8
        L_0x0079:
            r8 = move-exception
            r3 = r7
            r7 = r8
            r5 = 1
            goto L_0x00ab
        L_0x007e:
            r5 = 1
            goto L_0x0085
        L_0x0080:
            r7 = move-exception
            r5 = 0
            goto L_0x00ab
        L_0x0083:
            r7 = r3
            r5 = 0
        L_0x0085:
            java.lang.String r9 = "ImageUtils - Invalid URL: %s "
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch:{ all -> 0x00a8 }
            r6[r4] = r8     // Catch:{ all -> 0x00a8 }
            com.urbanairship.UALog.e((java.lang.String) r9, (java.lang.Object[]) r6)     // Catch:{ all -> 0x00a8 }
            if (r5 == 0) goto L_0x00a7
            if (r7 == 0) goto L_0x00a7
            boolean r8 = r7.delete()
            if (r8 == 0) goto L_0x00a0
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r4] = r7
            com.urbanairship.UALog.v((java.lang.String) r0, (java.lang.Object[]) r8)
            goto L_0x00a7
        L_0x00a0:
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r4] = r7
            com.urbanairship.UALog.v((java.lang.String) r1, (java.lang.Object[]) r8)
        L_0x00a7:
            return r3
        L_0x00a8:
            r8 = move-exception
            r3 = r7
            r7 = r8
        L_0x00ab:
            if (r5 == 0) goto L_0x00c4
            if (r3 == 0) goto L_0x00c4
            boolean r8 = r3.delete()
            if (r8 == 0) goto L_0x00bd
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r4] = r3
            com.urbanairship.UALog.v((java.lang.String) r0, (java.lang.Object[]) r8)
            goto L_0x00c4
        L_0x00bd:
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r4] = r3
            com.urbanairship.UALog.v((java.lang.String) r1, (java.lang.Object[]) r8)
        L_0x00c4:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.util.ImageUtils.e(android.content.Context, java.net.URL, com.urbanairship.util.ImageUtils$b):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void f(int i10, int i11, int i12, int i13, ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        int width = imageInfo.getSize().getWidth();
        int height = imageInfo.getSize().getHeight();
        c calculateTargetSize = calculateTargetSize(width, height, i10, i11, i12, i13);
        imageDecoder.setTargetSampleSize(calculateInSampleSize(width, height, calculateTargetSize.f38025a, calculateTargetSize.f38026b));
    }

    @Nullable
    public static Bitmap fetchScaledBitmap(@NonNull Context context, @NonNull URL url, int i10, int i11) throws IOException {
        return fetchScaledBitmap(context, url, i10, i11, -1, -1);
    }

    @Nullable
    public static DrawableResult fetchScaledDrawable(@NonNull Context context, @NonNull URL url, int i10, int i11) throws IOException {
        return fetchScaledDrawable(context, url, i10, i11, -1, -1);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Bitmap g(int i10, int i11, int i12, int i13, File file) throws IOException {
        if (Build.VERSION.SDK_INT >= 28) {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(file), new d(i10, i11, i12, i13));
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i14 = options.outWidth;
        int i15 = options.outHeight;
        c calculateTargetSize = calculateTargetSize(i14, i15, i10, i11, i12, i13);
        options.inSampleSize = calculateInSampleSize(i14, i15, calculateTargetSize.f38025a, calculateTargetSize.f38026b);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(file.getAbsolutePath(), options);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void h(int i10, int i11, int i12, int i13, ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        int width = imageInfo.getSize().getWidth();
        int height = imageInfo.getSize().getHeight();
        c calculateTargetSize = calculateTargetSize(width, height, i10, i11, i12, i13);
        imageDecoder.setTargetSampleSize(calculateInSampleSize(width, height, calculateTargetSize.f38025a, calculateTargetSize.f38026b));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DrawableResult i(int i10, int i11, int i12, int i13, File file) throws IOException {
        long j10;
        Drawable decodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(file), new yi.c(i10, i11, i12, i13));
        if (decodeDrawable instanceof BitmapDrawable) {
            j10 = (long) ((BitmapDrawable) decodeDrawable).getBitmap().getByteCount();
        } else {
            j10 = file.length();
        }
        return new DrawableResult(decodeDrawable, j10);
    }

    @Nullable
    public static Bitmap fetchScaledBitmap(@NonNull Context context, @NonNull URL url, int i10, int i11, int i12, int i13) throws IOException {
        Bitmap bitmap = (Bitmap) e(context, url, new a(i10, i11, i12, i13));
        if (bitmap != null) {
            UALog.d("Fetched image from: %s. Original image size: %dx%d. Requested image size: %dx%d. Bitmap size: %dx%d.", url, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        }
        return bitmap;
    }

    @Nullable
    public static DrawableResult fetchScaledDrawable(@NonNull Context context, @NonNull URL url, int i10, int i11, int i12, int i13) throws IOException {
        if (Build.VERSION.SDK_INT >= 28) {
            return (DrawableResult) e(context, url, new b(i10, i11, i12, i13));
        }
        Bitmap fetchScaledBitmap = fetchScaledBitmap(context, url, i10, i11, i12, i13);
        if (fetchScaledBitmap == null) {
            return null;
        }
        return new DrawableResult(new BitmapDrawable(context.getResources(), fetchScaledBitmap), (long) fetchScaledBitmap.getByteCount());
    }
}
