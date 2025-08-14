package al;

import java.io.File;
import java.nio.charset.Charset;
import kotlin.text.b;
import org.jetbrains.annotations.NotNull;

class i extends h {
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0019, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0016, code lost:
        al.c.a(r0, r2);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String a(@org.jetbrains.annotations.NotNull java.io.File r2, @org.jetbrains.annotations.NotNull java.nio.charset.Charset r3) {
        /*
            java.io.InputStreamReader r0 = new java.io.InputStreamReader
            java.io.FileInputStream r1 = new java.io.FileInputStream
            r1.<init>(r2)
            r0.<init>(r1, r3)
            java.lang.String r2 = al.m.f(r0)     // Catch:{ all -> 0x0013 }
            r3 = 0
            al.c.a(r0, r3)
            return r2
        L_0x0013:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0015 }
        L_0x0015:
            r3 = move-exception
            al.c.a(r0, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: al.i.a(java.io.File, java.nio.charset.Charset):java.lang.String");
    }

    public static /* synthetic */ String b(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = b.f43366b;
        }
        return a(file, charset);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0015, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0011, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0012, code lost:
        al.c.a(r0, r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void c(@org.jetbrains.annotations.NotNull java.io.File r1, @org.jetbrains.annotations.NotNull byte[] r2) {
        /*
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r1)
            r0.write(r2)     // Catch:{ all -> 0x000f }
            kotlin.Unit r1 = kotlin.Unit.f39065a     // Catch:{ all -> 0x000f }
            r1 = 0
            al.c.a(r0, r1)
            return
        L_0x000f:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0011 }
        L_0x0011:
            r2 = move-exception
            al.c.a(r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: al.i.c(java.io.File, byte[]):void");
    }

    public static final void d(@NotNull File file, @NotNull String str, @NotNull Charset charset) {
        c(file, str.getBytes(charset));
    }

    public static /* synthetic */ void e(File file, String str, Charset charset, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            charset = b.f43366b;
        }
        d(file, str, charset);
    }
}
