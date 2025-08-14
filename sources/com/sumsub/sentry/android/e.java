package com.sumsub.sentry.android;

import android.content.Context;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.File;
import java.nio.charset.Charset;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\u0005\u0010\n\"\u0004\b\u0005\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\tR\u001c\u0010\u0013\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sentry/android/e;", "", "Landroid/content/Context;", "context", "", "a", "Ljava/io/File;", "installation", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "deviceId", "c", "INSTALLATION", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "d", "Ljava/nio/charset/Charset;", "UTF_8", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f32760a = new e();

    /* renamed from: b  reason: collision with root package name */
    private static String f32761b = null;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f32762c = "SNS_INSTALLATION";

    /* renamed from: d  reason: collision with root package name */
    private static final Charset f32763d = Charset.forName(WebComponentsConstants.UTF_8);

    private e() {
    }

    public final String a() {
        return f32761b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0024, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0020, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0021, code lost:
        al.c.a(r0, r3);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b(@org.jetbrains.annotations.NotNull java.io.File r3) throws java.io.IOException {
        /*
            r2 = this;
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r3)
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch:{ all -> 0x001e }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x001e }
            java.nio.charset.Charset r1 = f32763d     // Catch:{ all -> 0x001e }
            byte[] r1 = r3.getBytes(r1)     // Catch:{ all -> 0x001e }
            r0.write(r1)     // Catch:{ all -> 0x001e }
            r0.flush()     // Catch:{ all -> 0x001e }
            r1 = 0
            al.c.a(r0, r1)
            return r3
        L_0x001e:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0020 }
        L_0x0020:
            r1 = move-exception
            al.c.a(r0, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.android.e.b(java.io.File):java.lang.String");
    }

    public final void a(String str) {
        f32761b = str;
    }

    public final synchronized String a(@NotNull Context context) throws RuntimeException {
        if (f32761b == null) {
            File file = new File(context.getFilesDir(), f32762c);
            try {
                if (!file.exists()) {
                    String b10 = b(file);
                    f32761b = b10;
                    return b10;
                }
                f32761b = a(file);
            } catch (Throwable th2) {
                throw new RuntimeException(th2);
            }
        }
        return f32761b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0023, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001f, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        al.c.a(r0, r4);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(@org.jetbrains.annotations.NotNull java.io.File r4) throws java.io.IOException {
        /*
            r3 = this;
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile
            java.lang.String r1 = "r"
            r0.<init>(r4, r1)
            long r1 = r0.length()     // Catch:{ all -> 0x001d }
            int r4 = (int) r1     // Catch:{ all -> 0x001d }
            byte[] r4 = new byte[r4]     // Catch:{ all -> 0x001d }
            r0.readFully(r4)     // Catch:{ all -> 0x001d }
            java.nio.charset.Charset r1 = f32763d     // Catch:{ all -> 0x001d }
            java.lang.String r2 = new java.lang.String     // Catch:{ all -> 0x001d }
            r2.<init>(r4, r1)     // Catch:{ all -> 0x001d }
            r4 = 0
            al.c.a(r0, r4)
            return r2
        L_0x001d:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x001f }
        L_0x001f:
            r1 = move-exception
            al.c.a(r0, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.android.e.a(java.io.File):java.lang.String");
    }
}
