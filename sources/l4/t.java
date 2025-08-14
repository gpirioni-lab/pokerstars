package l4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.p;
import q4.g;
import v4.w;
import w4.c;
import x4.f;
import x4.l;

public class t {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, r0<k>> f12074a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static final Set<s0> f12075b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f12076c = {80, 75, 3, 4};

    public static p0<k> A(@Nullable Context context, ZipInputStream zipInputStream, @Nullable String str, boolean z10) {
        try {
            return B(context, zipInputStream, str);
        } finally {
            if (z10) {
                l.c(zipInputStream);
            }
        }
    }

    private static p0<k> B(Context context, ZipInputStream zipInputStream, @Nullable String str) {
        FileOutputStream fileOutputStream;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            k kVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    kVar = s(c.p(p.d(p.k(zipInputStream))), (String) null, false).b();
                } else {
                    if (!name.contains(".png")) {
                        if (!name.contains(".webp") && !name.contains(".jpg")) {
                            if (!name.contains(".jpeg")) {
                                if (!name.contains(".ttf")) {
                                    if (!name.contains(".otf")) {
                                        zipInputStream.closeEntry();
                                    }
                                }
                                String[] split = name.split("/");
                                String str2 = split[split.length - 1];
                                String str3 = str2.split("\\.")[0];
                                File file = new File(context.getCacheDir(), str2);
                                new FileOutputStream(file);
                                try {
                                    fileOutputStream = new FileOutputStream(file);
                                    byte[] bArr = new byte[4096];
                                    while (true) {
                                        int read = zipInputStream.read(bArr);
                                        if (read == -1) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr, 0, read);
                                    }
                                    fileOutputStream.flush();
                                    fileOutputStream.close();
                                } catch (Throwable th2) {
                                    f.d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th2);
                                }
                                Typeface createFromFile = Typeface.createFromFile(file);
                                if (!file.delete()) {
                                    f.c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                                }
                                hashMap2.put(str3, createFromFile);
                            }
                        }
                    }
                    String[] split2 = name.split("/");
                    hashMap.put(split2[split2.length - 1], BitmapFactory.decodeStream(zipInputStream));
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (kVar == null) {
                return new p0<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                k0 j10 = j(kVar, (String) entry.getKey());
                if (j10 != null) {
                    j10.f(l.l((Bitmap) entry.getValue(), j10.e(), j10.c()));
                }
            }
            for (Map.Entry entry2 : hashMap2.entrySet()) {
                boolean z10 = false;
                for (q4.c next : kVar.g().values()) {
                    if (next.a().equals(entry2.getKey())) {
                        next.e((Typeface) entry2.getValue());
                        z10 = true;
                    }
                }
                if (!z10) {
                    f.c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (hashMap.isEmpty()) {
                for (Map.Entry<String, k0> value : kVar.j().entrySet()) {
                    k0 k0Var = (k0) value.getValue();
                    if (k0Var == null) {
                        return null;
                    }
                    String b10 = k0Var.b();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (b10.startsWith("data:") && b10.indexOf("base64,") > 0) {
                        try {
                            byte[] decode = Base64.decode(b10.substring(b10.indexOf(44) + 1), 0);
                            k0Var.f(BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
                        } catch (IllegalArgumentException e10) {
                            f.d("data URL did not have correct base64 format.", e10);
                            return null;
                        }
                    }
                }
            }
            if (str != null) {
                g.b().c(str, kVar);
            }
            return new p0<>(kVar);
            throw th;
        } catch (IOException e11) {
            return new p0<>((Throwable) e11);
        }
    }

    private static boolean C(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static Boolean D(okio.g gVar) {
        try {
            okio.g peek = gVar.peek();
            for (byte b10 : f12076c) {
                if (peek.readByte() != b10) {
                    return Boolean.FALSE;
                }
            }
            peek.close();
            return Boolean.TRUE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        } catch (Exception e10) {
            f.b("Failed to check zip file header", e10);
            return Boolean.FALSE;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ p0 E(k kVar) throws Exception {
        return new p0(kVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void F(String str, AtomicBoolean atomicBoolean, k kVar) {
        Map<String, r0<k>> map = f12074a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            M(true);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void G(String str, AtomicBoolean atomicBoolean, Throwable th2) {
        Map<String, r0<k>> map = f12074a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            M(true);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ p0 K(WeakReference weakReference, Context context, int i10, String str) throws Exception {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return w(context, i10, str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ p0 L(Context context, String str, String str2) throws Exception {
        p0<k> c10 = e.h(context).c(context, str, str2);
        if (!(str2 == null || c10.b() == null)) {
            g.b().c(str2, c10.b());
        }
        return c10;
    }

    private static void M(boolean z10) {
        ArrayList arrayList = new ArrayList(f12075b);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((s0) arrayList.get(i10)).a(z10);
        }
    }

    private static String N(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(C(context) ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }

    private static r0<k> i(@Nullable String str, Callable<p0<k>> callable, @Nullable Runnable runnable) {
        k kVar;
        r0<k> r0Var = null;
        if (str == null) {
            kVar = null;
        } else {
            kVar = g.b().a(str);
        }
        if (kVar != null) {
            r0Var = new r0<>(new o(kVar));
        }
        if (str != null) {
            Map<String, r0<k>> map = f12074a;
            if (map.containsKey(str)) {
                r0Var = map.get(str);
            }
        }
        if (r0Var != null) {
            if (runnable != null) {
                runnable.run();
            }
            return r0Var;
        }
        r0<k> r0Var2 = new r0<>(callable);
        if (str != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            r0Var2.d(new p(str, atomicBoolean));
            r0Var2.c(new q(str, atomicBoolean));
            if (!atomicBoolean.get()) {
                Map<String, r0<k>> map2 = f12074a;
                map2.put(str, r0Var2);
                if (map2.size() == 1) {
                    M(false);
                }
            }
        }
        return r0Var2;
    }

    @Nullable
    private static k0 j(k kVar, String str) {
        for (k0 next : kVar.j().values()) {
            if (next.b().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public static r0<k> k(Context context, String str) {
        return l(context, str, "asset_" + str);
    }

    public static r0<k> l(Context context, String str, @Nullable String str2) {
        return i(str2, new r(context.getApplicationContext(), str, str2), (Runnable) null);
    }

    public static p0<k> m(Context context, String str) {
        return n(context, str, "asset_" + str);
    }

    public static p0<k> n(Context context, String str, @Nullable String str2) {
        try {
            if (!str.endsWith(".zip")) {
                if (!str.endsWith(".lottie")) {
                    return p(context.getAssets().open(str), str2);
                }
            }
            return z(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e10) {
            return new p0<>((Throwable) e10);
        }
    }

    public static r0<k> o(InputStream inputStream, @Nullable String str) {
        return i(str, new m(inputStream, str), new n(inputStream));
    }

    public static p0<k> p(InputStream inputStream, @Nullable String str) {
        return q(inputStream, str, true);
    }

    public static p0<k> q(InputStream inputStream, @Nullable String str, boolean z10) {
        try {
            return r(c.p(p.d(p.k(inputStream))), str);
        } finally {
            if (z10) {
                l.c(inputStream);
            }
        }
    }

    public static p0<k> r(c cVar, @Nullable String str) {
        return s(cVar, str, true);
    }

    private static p0<k> s(c cVar, @Nullable String str, boolean z10) {
        try {
            k a10 = w.a(cVar);
            if (str != null) {
                g.b().c(str, a10);
            }
            p0<k> p0Var = new p0<>(a10);
            if (z10) {
                l.c(cVar);
            }
            return p0Var;
        } catch (Exception e10) {
            p0<k> p0Var2 = new p0<>((Throwable) e10);
            if (z10) {
                l.c(cVar);
            }
            return p0Var2;
        } catch (Throwable th2) {
            if (z10) {
                l.c(cVar);
            }
            throw th2;
        }
    }

    public static r0<k> t(Context context, int i10) {
        return u(context, i10, N(context, i10));
    }

    public static r0<k> u(Context context, int i10, @Nullable String str) {
        return i(str, new s(new WeakReference(context), context.getApplicationContext(), i10, str), (Runnable) null);
    }

    public static p0<k> v(Context context, int i10) {
        return w(context, i10, N(context, i10));
    }

    public static p0<k> w(Context context, int i10, @Nullable String str) {
        try {
            okio.g d10 = p.d(p.k(context.getResources().openRawResource(i10)));
            if (D(d10).booleanValue()) {
                return z(context, new ZipInputStream(d10.V0()), str);
            }
            return p(d10.V0(), str);
        } catch (Resources.NotFoundException e10) {
            return new p0<>((Throwable) e10);
        }
    }

    public static r0<k> x(Context context, String str) {
        return y(context, str, "url_" + str);
    }

    public static r0<k> y(Context context, String str, @Nullable String str2) {
        return i(str2, new l(context, str, str2), (Runnable) null);
    }

    public static p0<k> z(@Nullable Context context, ZipInputStream zipInputStream, @Nullable String str) {
        return A(context, zipInputStream, str, true);
    }
}
