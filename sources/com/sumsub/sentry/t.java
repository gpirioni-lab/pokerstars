package com.sumsub.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0017\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0003\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sentry/t;", "", "", "a", "Landroid/content/Context;", "context", "", "Lcom/sumsub/sentry/z;", "event", "(Lcom/sumsub/sentry/z;)V", "", "b", "Ljava/lang/String;", "TAG", "c", "Z", "isInitialized", "d", "proguardUuid", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class t {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final t f32981a = new t();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f32982b = "Sentry";

    /* renamed from: c  reason: collision with root package name */
    private static boolean f32983c;

    /* renamed from: d  reason: collision with root package name */
    private static String f32984d;

    private t() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004e, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        al.c.a(r2, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0052, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@org.jetbrains.annotations.NotNull android.content.Context r10) {
        /*
            r9 = this;
            boolean r0 = r9.a()
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            r0 = 0
            android.content.res.AssetManager r10 = r10.getAssets()     // Catch:{ Exception -> 0x0053 }
            java.lang.String r1 = "sentry/build_uuid.prop"
            java.io.InputStream r10 = r10.open(r1)     // Catch:{ Exception -> 0x0053 }
            java.nio.charset.Charset r1 = kotlin.text.b.f43366b     // Catch:{ Exception -> 0x0053 }
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x0053 }
            r2.<init>(r10, r1)     // Catch:{ Exception -> 0x0053 }
            r10 = 8192(0x2000, float:1.14794E-41)
            boolean r1 = r2 instanceof java.io.BufferedReader     // Catch:{ Exception -> 0x0053 }
            if (r1 == 0) goto L_0x0022
            java.io.BufferedReader r2 = (java.io.BufferedReader) r2     // Catch:{ Exception -> 0x0053 }
            goto L_0x0028
        L_0x0022:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch:{ Exception -> 0x0053 }
            r1.<init>(r2, r10)     // Catch:{ Exception -> 0x0053 }
            r2 = r1
        L_0x0028:
            java.lang.String r10 = al.m.f(r2)     // Catch:{ all -> 0x004c }
            al.c.a(r2, r0)     // Catch:{ Exception -> 0x0053 }
            com.sumsub.log.a r3 = com.sumsub.log.a.f32454a     // Catch:{ Exception -> 0x0053 }
            java.lang.String r4 = "Sentry"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0053 }
            r1.<init>()     // Catch:{ Exception -> 0x0053 }
            java.lang.String r2 = "SDK build UUID read from assets: "
            r1.append(r2)     // Catch:{ Exception -> 0x0053 }
            r1.append(r10)     // Catch:{ Exception -> 0x0053 }
            java.lang.String r5 = r1.toString()     // Catch:{ Exception -> 0x0053 }
            r6 = 0
            r7 = 4
            r8 = 0
            wg.a.a(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0053 }
            r0 = r10
            goto L_0x005d
        L_0x004c:
            r10 = move-exception
            throw r10     // Catch:{ all -> 0x004e }
        L_0x004e:
            r1 = move-exception
            al.c.a(r2, r10)     // Catch:{ Exception -> 0x0053 }
            throw r1     // Catch:{ Exception -> 0x0053 }
        L_0x0053:
            r10 = move-exception
            com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
            java.lang.String r2 = "Sentry"
            java.lang.String r3 = "Failed to read build UUID"
            r1.e(r2, r3, r10)
        L_0x005d:
            f32984d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.t.a(android.content.Context):void");
    }

    public final void a(@NotNull z zVar) {
        String str = f32984d;
        if (str != null) {
            f fVar = new f((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Long) null, (String) null, 511, (DefaultConstructorMarker) null);
            fVar.a(f.f32812j);
            fVar.b(str);
            zVar.B().a().add(fVar);
        }
    }

    private final boolean a() {
        boolean z10 = f32983c;
        f32983c = true;
        return z10;
    }
}
