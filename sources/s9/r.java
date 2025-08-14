package s9;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.liveperson.infra.i;
import com.plaid.internal.f;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.UUID;
import u7.c;

public class r {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f27929a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                s9.r$b[] r0 = s9.r.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f27929a = r0
                s9.r$b r1 = s9.r.b.PREVIEW     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f27929a     // Catch:{ NoSuchFieldError -> 0x001d }
                s9.r$b r1 = s9.r.b.FULL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: s9.r.a.<clinit>():void");
        }
    }

    public enum b {
        PREVIEW,
        FULL
    }

    private static byte[] a(String str) {
        if (str == null) {
            return null;
        }
        c.f17176a.a("ImageUtils", "base64ToByteArray: converting base64 to byte array");
        return Base64.decode(str.replaceFirst("data.*base64,", ""), 0);
    }

    public static String b(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        c cVar = c.f17176a;
        cVar.a("ImageUtils", "bitmapToBase64: Bitmap size: " + (byteArray.length / 1000) + " kb");
        return Base64.encodeToString(byteArray, 0);
    }

    public static String c(byte[] bArr) {
        c cVar = c.f17176a;
        cVar.a("ImageUtils", "bitmapToBase64: Bitmap size: " + (bArr.length / 1000) + " kb");
        return Base64.encodeToString(bArr, 0);
    }

    public static void d(Context context) {
        i0.a(context).d("picasso_lp");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:6|7|8) */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0041, code lost:
        return s9.i0.a(r4).p(r5).w("picasso_lp").h();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0042, code lost:
        return null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0031 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap e(android.content.Context r4, java.lang.String r5, int r6, int r7) {
        /*
            java.lang.String r0 = "picasso_lp"
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            r2 = 0
            if (r1 == 0) goto L_0x000a
            return r2
        L_0x000a:
            com.squareup.picasso.u r1 = s9.i0.a(r4)     // Catch:{ Exception -> 0x0031 }
            com.squareup.picasso.y r1 = r1.p(r5)     // Catch:{ Exception -> 0x0031 }
            com.squareup.picasso.y r1 = r1.w(r0)     // Catch:{ Exception -> 0x0031 }
            r3 = 250(0xfa, float:3.5E-43)
            int r6 = java.lang.Math.max(r6, r3)     // Catch:{ Exception -> 0x0031 }
            int r7 = java.lang.Math.max(r7, r3)     // Catch:{ Exception -> 0x0031 }
            com.squareup.picasso.y r6 = r1.t(r6, r7)     // Catch:{ Exception -> 0x0031 }
            com.squareup.picasso.y r6 = r6.a()     // Catch:{ Exception -> 0x0031 }
            com.squareup.picasso.y r6 = r6.q()     // Catch:{ Exception -> 0x0031 }
            android.graphics.Bitmap r4 = r6.h()     // Catch:{ Exception -> 0x0031 }
            return r4
        L_0x0031:
            com.squareup.picasso.u r4 = s9.i0.a(r4)     // Catch:{ Exception -> 0x0042 }
            com.squareup.picasso.y r4 = r4.p(r5)     // Catch:{ Exception -> 0x0042 }
            com.squareup.picasso.y r4 = r4.w(r0)     // Catch:{ Exception -> 0x0042 }
            android.graphics.Bitmap r4 = r4.h()     // Catch:{ Exception -> 0x0042 }
            return r4
        L_0x0042:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: s9.r.e(android.content.Context, java.lang.String, int, int):android.graphics.Bitmap");
    }

    public static Bitmap f(int i10, Bitmap bitmap) {
        int i11;
        int[] iArr;
        if (i10 < 0) {
            i11 = 0;
        } else {
            i11 = i10;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i12 = width * height;
        int[] iArr2 = new int[i12];
        bitmap.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i13 = width - 1;
        int i14 = height - 1;
        int i15 = i11 + i11 + 1;
        int[] iArr3 = new int[i12];
        int[] iArr4 = new int[i12];
        int[] iArr5 = new int[i12];
        int[] iArr6 = new int[Math.max(width, height)];
        int i16 = (i15 + 1) >> 1;
        int i17 = i16 * i16;
        int i18 = i17 * 256;
        int[] iArr7 = new int[i18];
        for (int i19 = 0; i19 < i18; i19++) {
            iArr7[i19] = i19 / i17;
        }
        int[] iArr8 = new int[2];
        iArr8[1] = 3;
        iArr8[0] = i15;
        int[][] iArr9 = (int[][]) Array.newInstance(Integer.TYPE, iArr8);
        int i20 = i11 + 1;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i21 < height) {
            int i24 = -i11;
            int i25 = 0;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            int i30 = 0;
            int i31 = 0;
            int i32 = 0;
            int i33 = 0;
            while (i24 <= i11) {
                int i34 = i14;
                int i35 = height;
                int i36 = iArr2[i22 + Math.min(i13, Math.max(i24, 0))];
                int[] iArr10 = iArr9[i24 + i11];
                iArr10[0] = (i36 & 16711680) >> 16;
                iArr10[1] = (i36 & 65280) >> 8;
                iArr10[2] = i36 & 255;
                int abs = i20 - Math.abs(i24);
                int i37 = iArr10[0];
                i25 += i37 * abs;
                int i38 = iArr10[1];
                i26 += i38 * abs;
                int i39 = iArr10[2];
                i27 += abs * i39;
                if (i24 > 0) {
                    i31 += i37;
                    i32 += i38;
                    i33 += i39;
                } else {
                    i28 += i37;
                    i29 += i38;
                    i30 += i39;
                }
                i24++;
                height = i35;
                i14 = i34;
            }
            int i40 = i14;
            int i41 = height;
            int i42 = i11;
            int i43 = 0;
            while (i43 < width) {
                iArr3[i22] = iArr7[i25];
                iArr4[i22] = iArr7[i26];
                iArr5[i22] = iArr7[i27];
                int i44 = i25 - i28;
                int i45 = i26 - i29;
                int i46 = i27 - i30;
                int[] iArr11 = iArr9[((i42 - i11) + i15) % i15];
                int i47 = i28 - iArr11[0];
                int i48 = i29 - iArr11[1];
                int i49 = i30 - iArr11[2];
                if (i21 == 0) {
                    iArr = iArr7;
                    iArr6[i43] = Math.min(i43 + i11 + 1, i13);
                } else {
                    iArr = iArr7;
                }
                int i50 = iArr2[i23 + iArr6[i43]];
                int i51 = (i50 & 16711680) >> 16;
                iArr11[0] = i51;
                int i52 = (i50 & 65280) >> 8;
                iArr11[1] = i52;
                int i53 = i50 & 255;
                iArr11[2] = i53;
                int i54 = i31 + i51;
                int i55 = i32 + i52;
                int i56 = i33 + i53;
                i25 = i44 + i54;
                i26 = i45 + i55;
                i27 = i46 + i56;
                i42 = (i42 + 1) % i15;
                int[] iArr12 = iArr9[i42 % i15];
                int i57 = iArr12[0];
                i28 = i47 + i57;
                int i58 = iArr12[1];
                i29 = i48 + i58;
                int i59 = iArr12[2];
                i30 = i49 + i59;
                i31 = i54 - i57;
                i32 = i55 - i58;
                i33 = i56 - i59;
                i22++;
                i43++;
                iArr7 = iArr;
            }
            int[] iArr13 = iArr7;
            i23 += width;
            i21++;
            height = i41;
            i14 = i40;
        }
        int i60 = i14;
        int i61 = height;
        int[] iArr14 = iArr7;
        int i62 = 0;
        while (i62 < width) {
            int i63 = -i11;
            int i64 = i63 * width;
            int i65 = 0;
            int i66 = 0;
            int i67 = 0;
            int i68 = 0;
            int i69 = 0;
            int i70 = 0;
            int i71 = 0;
            int i72 = 0;
            int i73 = 0;
            while (i63 <= i11) {
                int[] iArr15 = iArr6;
                int max = Math.max(0, i64) + i62;
                int[] iArr16 = iArr9[i63 + i11];
                iArr16[0] = iArr3[max];
                iArr16[1] = iArr4[max];
                iArr16[2] = iArr5[max];
                int abs2 = i20 - Math.abs(i63);
                i65 += iArr3[max] * abs2;
                i66 += iArr4[max] * abs2;
                i67 += iArr5[max] * abs2;
                if (i63 > 0) {
                    i71 += iArr16[0];
                    i72 += iArr16[1];
                    i73 += iArr16[2];
                } else {
                    i68 += iArr16[0];
                    i69 += iArr16[1];
                    i70 += iArr16[2];
                }
                int i74 = i60;
                if (i63 < i74) {
                    i64 += width;
                }
                i63++;
                i60 = i74;
                iArr6 = iArr15;
            }
            int[] iArr17 = iArr6;
            int i75 = i60;
            int i76 = i11;
            int i77 = i62;
            int i78 = i61;
            int i79 = 0;
            while (i79 < i78) {
                iArr2[i77] = (iArr2[i77] & -16777216) | (iArr14[i65] << 16) | (iArr14[i66] << 8) | iArr14[i67];
                int i80 = i65 - i68;
                int i81 = i66 - i69;
                int i82 = i67 - i70;
                int[] iArr18 = iArr9[((i76 - i11) + i15) % i15];
                int i83 = i68 - iArr18[0];
                int i84 = i69 - iArr18[1];
                int i85 = i70 - iArr18[2];
                int i86 = i11;
                if (i62 == 0) {
                    iArr17[i79] = Math.min(i79 + i20, i75) * width;
                }
                int i87 = iArr17[i79] + i62;
                int i88 = iArr3[i87];
                iArr18[0] = i88;
                int i89 = iArr4[i87];
                iArr18[1] = i89;
                int i90 = iArr5[i87];
                iArr18[2] = i90;
                int i91 = i71 + i88;
                int i92 = i72 + i89;
                int i93 = i73 + i90;
                i65 = i80 + i91;
                i66 = i81 + i92;
                i67 = i82 + i93;
                i76 = (i76 + 1) % i15;
                int[] iArr19 = iArr9[i76];
                int i94 = iArr19[0];
                i68 = i83 + i94;
                int i95 = iArr19[1];
                i69 = i84 + i95;
                int i96 = iArr19[2];
                i70 = i85 + i96;
                i71 = i91 - i94;
                i72 = i92 - i95;
                i73 = i93 - i96;
                i77 += width;
                i79++;
                i11 = i86;
            }
            int i97 = i11;
            i62++;
            i61 = i78;
            i60 = i75;
            iArr6 = iArr17;
        }
        Bitmap copy = bitmap.copy(bitmap.getConfig(), true);
        copy.setPixels(iArr2, 0, width, 0, 0, width, i61);
        return copy;
    }

    public static Uri g(Context context, String str) throws IOException {
        File filesDir = context.getFilesDir();
        File file = new File(filesDir, "images/" + str + "/" + "full/");
        file.mkdirs();
        return c.h(context, file);
    }

    @SuppressLint({"ResourceType"})
    public static Drawable h(Activity activity, WindowManager windowManager, Bitmap bitmap) {
        TypedArray i10 = c.i(activity, 16843499);
        i10.recycle();
        int c10 = c.c(windowManager);
        int d10 = c.d(windowManager);
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, d10, c10 - ((int) i10.getDimension(0, 0.0f)), false);
        Bitmap createBitmap = Bitmap.createBitmap(d10, c10, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawBitmap(createScaledBitmap, (float) (d10 - createScaledBitmap.getWidth()), (float) (c10 - createScaledBitmap.getHeight()), (Paint) null);
        return new BitmapDrawable(c.f(), createBitmap);
    }

    public static Bitmap i(Context context, Uri uri, int i10, int i11, boolean z10) throws IOException {
        Bitmap h10 = i0.a(context).n(uri).w("picasso_lp").t(i10, i10).q().c().h();
        Matrix matrix = new Matrix();
        matrix.postRotate((float) j(i11, z10));
        return Bitmap.createBitmap(h10, 0, 0, h10.getWidth(), h10.getHeight(), matrix, true);
    }

    private static int j(int i10, boolean z10) {
        return o(z10, i10 != 3 ? i10 != 6 ? i10 != 8 ? 0 : 270 : 90 : f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE);
    }

    @NonNull
    public static Bitmap k(String str) {
        Bitmap decodeFile = BitmapFactory.decodeFile(str, new BitmapFactory.Options());
        return Bitmap.createScaledBitmap(decodeFile, decodeFile.getWidth(), decodeFile.getHeight(), true);
    }

    public static String l(Context context, Uri uri) {
        String uri2;
        String scheme = uri.getScheme();
        String str = null;
        if (scheme != null && scheme.equals("content")) {
            String authority = uri.getAuthority();
            String packageName = context.getPackageName();
            if (authority != null) {
                if (authority.equals(i.getFileProviderAuthorityPrefix() + packageName)) {
                    uri2 = new File(context.getFilesDir(), uri.getPath()).getAbsolutePath();
                    str = uri2;
                }
            }
            String[] strArr = {"_data"};
            Cursor query = context.getContentResolver().query(uri, strArr, (String) null, (String[]) null, (String) null);
            if (query != null) {
                query.moveToFirst();
                String string = query.getString(query.getColumnIndex(strArr[0]));
                query.close();
                if (TextUtils.isEmpty(string)) {
                    uri2 = uri.toString();
                    str = uri2;
                } else {
                    str = string;
                }
            }
        } else if (scheme == null || !scheme.equals("file")) {
            c cVar = c.f17176a;
            r7.a aVar = r7.a.ERR_00000018;
            cVar.d("ImageUtils", aVar, "getImagePath: Unknown scheme: " + scheme + ". Cannot get image path");
        } else {
            c.f17176a.a("ImageUtils", "getImagePath: Uri scheme is file. We get the path of the file");
            str = uri.getPath();
        }
        c cVar2 = c.f17176a;
        cVar2.a("ImageUtils", "getImagePath: path = " + str);
        return str;
    }

    public static int m(String str, boolean z10) {
        try {
            return j(new androidx.exifinterface.media.a(str).i("Orientation", 1), z10);
        } catch (IOException unused) {
            c.f17176a.i("ImageUtils", "getImageRotation: cannot get exif information on image. Return rotation 0");
            return 0;
        }
    }

    public static byte[] n(Bitmap bitmap, int i10, String str) {
        try {
            c cVar = c.f17176a;
            cVar.a("ImageUtils", "getOutputStreamFromBitmap: file extension: " + str);
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (str.toLowerCase().equals("png")) {
                compressFormat = Bitmap.CompressFormat.PNG;
            }
            cVar.a("ImageUtils", "getOutputStreamFromBitmap: compressing bitmap to byte array");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(compressFormat, i10, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e10) {
            c.f17176a.q("ImageUtils", "getOutputStreamFromBitmap: ", e10);
            return null;
        }
    }

    private static int o(boolean z10, int i10) {
        String e10 = c.e();
        if (z10 || !e10.equalsIgnoreCase("samsung")) {
            return i10;
        }
        return 0;
    }

    public static String p(Context context, String str, String str2) {
        byte[] a10;
        if (str == null || (a10 = a(str)) == null) {
            return null;
        }
        return r(context, a10, str2, b.PREVIEW, (String) null);
    }

    private static String q(Context context, byte[] bArr, String str, String str2, b bVar) {
        String str3;
        int i10 = a.f27929a[bVar.ordinal()];
        if (i10 == 1) {
            str3 = "preview/";
        } else if (i10 != 2) {
            str3 = "";
        } else {
            str3 = "full/";
        }
        File f10 = p.f(context, "/images/" + str + "/" + str3, str2);
        if (f10 == null) {
            return null;
        }
        return s(bArr, f10);
    }

    public static String r(Context context, byte[] bArr, String str, b bVar, String str2) {
        if (str2 == null) {
            str2 = "jpg";
        }
        return q(context, bArr, str, UUID.randomUUID().toString() + "." + str2, bVar);
    }

    public static String s(byte[] bArr, File file) {
        FileOutputStream fileOutputStream;
        c cVar = c.f17176a;
        cVar.a("ImageUtils", "saveBitmapToDisk: filePath: " + file.getAbsolutePath());
        try {
            fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (FileNotFoundException e10) {
            c.f17176a.e("ImageUtils", r7.a.ERR_00000019, "saveBitmapToDisk: File not found", e10);
            return null;
        } catch (IOException e11) {
            c.f17176a.e("ImageUtils", r7.a.ERR_0000001A, "saveBitmapToDisk: IOException", e11);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        c cVar2 = c.f17176a;
        cVar2.a("ImageUtils", "saveBitmapToDisk: file absolute path: " + file.getAbsolutePath());
        return file.getAbsolutePath();
        throw th;
    }
}
