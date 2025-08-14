package s0;

import a1.n;
import a1.o;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.i;
import androidx.camera.core.n1;
import androidx.camera.core.r1;
import com.google.auto.value.AutoValue;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import java.util.UUID;

@RequiresApi
class r implements n<a, n1.p> {

    @AutoValue
    static abstract class a {
        a() {
        }

        @NonNull
        static a c(@NonNull o<byte[]> oVar, @NonNull n1.o oVar2) {
            return new e(oVar, oVar2);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract n1.o a();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract o<byte[]> b();
    }

    r() {
    }

    private static Uri b(@NonNull File file, @NonNull File file2) throws r1 {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new r1(1, "Failed to overwrite the file: " + file2.getAbsolutePath(), (Throwable) null);
    }

    private static Uri c(@NonNull File file, @NonNull n1.o oVar) throws r1 {
        ContentValues contentValues;
        ContentResolver a10 = oVar.a();
        Objects.requireNonNull(a10);
        ContentResolver contentResolver = a10;
        if (oVar.b() != null) {
            contentValues = new ContentValues(oVar.b());
        } else {
            contentValues = new ContentValues();
        }
        k(contentValues, 1);
        Uri insert = a10.insert(oVar.f(), contentValues);
        if (insert != null) {
            try {
                f(file, insert, a10);
                m(insert, a10, 0);
                return insert;
            } catch (IOException e10) {
                throw new r1(1, "Failed to write to MediaStore URI: " + insert, e10);
            } catch (Throwable th2) {
                m(insert, a10, 0);
                throw th2;
            }
        } else {
            throw new r1(1, "Failed to insert a MediaStore URI.", (Throwable) null);
        }
    }

    private static void d(@NonNull File file, @NonNull OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    outputStream.write(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    return;
                }
            }
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    @Nullable
    private static Uri e(@NonNull File file, @NonNull n1.o oVar) throws r1 {
        if (i(oVar)) {
            return c(file, oVar);
        }
        if (j(oVar)) {
            try {
                OutputStream e10 = oVar.e();
                Objects.requireNonNull(e10);
                OutputStream outputStream = e10;
                d(file, e10);
                return null;
            } catch (IOException unused) {
                throw new r1(1, "Failed to write to OutputStream.", (Throwable) null);
            }
        } else if (h(oVar)) {
            File c10 = oVar.c();
            Objects.requireNonNull(c10);
            File file2 = c10;
            return b(file, c10);
        } else {
            throw new r1(0, "Invalid OutputFileOptions", (Throwable) null);
        }
    }

    private static void f(@NonNull File file, @NonNull Uri uri, @NonNull ContentResolver contentResolver) throws IOException {
        OutputStream openOutputStream = contentResolver.openOutputStream(uri);
        if (openOutputStream != null) {
            try {
                d(file, openOutputStream);
                openOutputStream.close();
                return;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        } else {
            throw new FileNotFoundException(uri + " cannot be resolved.");
        }
        throw th;
    }

    @NonNull
    private static File g(@NonNull n1.o oVar) throws r1 {
        try {
            File c10 = oVar.c();
            if (c10 == null) {
                return File.createTempFile("CameraX", ".tmp");
            }
            String parent = c10.getParent();
            return new File(parent, "CameraX" + UUID.randomUUID().toString() + ".tmp");
        } catch (IOException e10) {
            throw new r1(1, "Failed to create temp file.", e10);
        }
    }

    private static boolean h(n1.o oVar) {
        return oVar.c() != null;
    }

    private static boolean i(n1.o oVar) {
        if (oVar.f() == null || oVar.a() == null || oVar.b() == null) {
            return false;
        }
        return true;
    }

    private static boolean j(n1.o oVar) {
        return oVar.e() != null;
    }

    private static void k(@NonNull ContentValues contentValues, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i10));
        }
    }

    private static void l(@NonNull File file, @NonNull i iVar, @NonNull n1.o oVar, int i10) throws r1 {
        try {
            i h10 = i.h(file);
            iVar.g(h10);
            if (h10.s() == 0 && i10 != 0) {
                h10.z(i10);
            }
            n1.l d10 = oVar.d();
            if (d10.b()) {
                h10.l();
            }
            if (d10.c()) {
                h10.m();
            }
            if (d10.a() != null) {
                h10.b(d10.a());
            }
            h10.A();
        } catch (IOException e10) {
            throw new r1(1, "Failed to update Exif data", e10);
        }
    }

    private static void m(@NonNull Uri uri, @NonNull ContentResolver contentResolver, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            k(contentValues, i10);
            contentResolver.update(uri, contentValues, (String) null, (String[]) null);
        }
    }

    private static void n(@NonNull File file, @NonNull byte[] bArr) throws r1 {
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
            return;
        } catch (IOException e10) {
            throw new r1(1, "Failed to write to temp file", e10);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    @NonNull
    /* renamed from: a */
    public n1.p apply(@NonNull a aVar) throws r1 {
        o<byte[]> b10 = aVar.b();
        n1.o a10 = aVar.a();
        File g10 = g(a10);
        n(g10, b10.c());
        i d10 = b10.d();
        Objects.requireNonNull(d10);
        l(g10, d10, a10, b10.f());
        return new n1.p(e(g10, a10));
    }
}
