package com.sumsub.sns.core.data.network.interceptor;

import com.sumsub.sns.core.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Interceptor;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0004B\u0015\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/data/network/interceptor/c;", "Lokhttp3/Interceptor;", "Lokhttp3/Request;", "request", "a", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "Lcom/sumsub/sns/core/b;", "", "Lcom/sumsub/sns/core/b;", "tokenProvider", "", "b", "I", "attempts", "<init>", "(Lcom/sumsub/sns/core/b;)V", "c", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c implements Interceptor {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f34135c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b<String> f34136a;

    /* renamed from: b  reason: collision with root package name */
    private int f34137b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/network/interceptor/c$a;", "", "", "MAX_ATTEMPTS", "I", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c(@NotNull b<String> bVar) {
        this.f34136a = bVar;
    }

    private final Request a(Request request) {
        return request.newBuilder().removeHeader("X-Access-Token").addHeader("X-Access-Token", this.f34136a.a()).build();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00f5, code lost:
        return r3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009e A[Catch:{ Exception -> 0x0082 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a0 A[Catch:{ Exception -> 0x0082 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a4 A[Catch:{ Exception -> 0x0082 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e6 A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized okhttp3.Response intercept(@org.jetbrains.annotations.NotNull okhttp3.Interceptor.Chain r21) {
        /*
            r20 = this;
            r1 = r20
            r2 = r21
            monitor-enter(r20)
            okhttp3.Request r0 = r21.request()     // Catch:{ all -> 0x00f6 }
            com.sumsub.sns.core.b<java.lang.String> r3 = r1.f34136a     // Catch:{ all -> 0x00f6 }
            java.lang.Object r3 = r3.a()     // Catch:{ all -> 0x00f6 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x00f6 }
            boolean r3 = com.sumsub.sns.core.common.d0.b(r3)     // Catch:{ all -> 0x00f6 }
            r4 = 401(0x191, float:5.62E-43)
            r5 = 0
            r6 = 0
            if (r3 == 0) goto L_0x0060
            okhttp3.Request r0 = r1.a(r0)     // Catch:{ all -> 0x00f6 }
            okhttp3.Response r3 = r2.proceed(r0)     // Catch:{ all -> 0x00f6 }
            int r7 = r3.code()     // Catch:{ all -> 0x00f6 }
            if (r7 == r4) goto L_0x002d
            r1.f34137b = r6     // Catch:{ all -> 0x00f6 }
            monitor-exit(r20)
            return r3
        L_0x002d:
            com.sumsub.log.a r8 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x00f6 }
            java.lang.String r9 = com.sumsub.log.c.a(r20)     // Catch:{ all -> 0x00f6 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f6 }
            r7.<init>()     // Catch:{ all -> 0x00f6 }
            java.lang.String r10 = "Token is expired. Attempts("
            r7.append(r10)     // Catch:{ all -> 0x00f6 }
            int r10 = r1.f34137b     // Catch:{ all -> 0x00f6 }
            r7.append(r10)     // Catch:{ all -> 0x00f6 }
            java.lang.String r10 = "). Headers are "
            r7.append(r10)     // Catch:{ all -> 0x00f6 }
            okhttp3.Headers r10 = r3.headers()     // Catch:{ all -> 0x00f6 }
            r7.append(r10)     // Catch:{ all -> 0x00f6 }
            java.lang.String r10 = ", try to refresh..."
            r7.append(r10)     // Catch:{ all -> 0x00f6 }
            java.lang.String r10 = r7.toString()     // Catch:{ all -> 0x00f6 }
            r11 = 0
            r12 = 4
            r13 = 0
            wg.a.a(r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x00f6 }
            r7 = r3
            r3 = r0
            goto L_0x0073
        L_0x0060:
            com.sumsub.log.a r14 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x00f6 }
            java.lang.String r15 = com.sumsub.log.c.a(r20)     // Catch:{ all -> 0x00f6 }
            java.lang.String r16 = "Invalid token, try to refresh"
            r17 = 0
            r18 = 4
            r19 = 0
            wg.a.a(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x00f6 }
            r3 = r0
            r7 = r5
        L_0x0073:
            com.sumsub.sns.core.common.b0 r0 = com.sumsub.sns.core.common.b0.f33428a     // Catch:{ Exception -> 0x0082 }
            com.sumsub.sns.core.data.listener.TokenExpirationHandler r0 = r0.getTokenExpirationHandler()     // Catch:{ Exception -> 0x0082 }
            if (r0 == 0) goto L_0x0080
            java.lang.String r0 = r0.onTokenExpired()     // Catch:{ Exception -> 0x0082 }
            goto L_0x0095
        L_0x0080:
            r0 = r5
            goto L_0x0095
        L_0x0082:
            r0 = move-exception
            com.sumsub.log.a r8 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x00f6 }
            java.lang.String r9 = com.sumsub.log.c.a(r20)     // Catch:{ all -> 0x00f6 }
            java.lang.String r10 = r0.getMessage()     // Catch:{ all -> 0x00f6 }
            if (r10 != 0) goto L_0x0091
            java.lang.String r10 = ""
        L_0x0091:
            r8.e(r9, r10, r0)     // Catch:{ all -> 0x00f6 }
            goto L_0x0080
        L_0x0095:
            r8 = 1
            if (r0 == 0) goto L_0x00a0
            boolean r9 = com.sumsub.sns.core.common.d0.b(r0)     // Catch:{ all -> 0x00f6 }
            if (r9 != r8) goto L_0x00a0
            r9 = 1
            goto L_0x00a1
        L_0x00a0:
            r9 = 0
        L_0x00a1:
            r10 = 3
            if (r9 == 0) goto L_0x00df
            com.sumsub.log.a r11 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x00f6 }
            java.lang.String r12 = com.sumsub.log.c.a(r20)     // Catch:{ all -> 0x00f6 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f6 }
            r9.<init>()     // Catch:{ all -> 0x00f6 }
            java.lang.String r13 = "New token is available. Token is "
            r9.append(r13)     // Catch:{ all -> 0x00f6 }
            r9.append(r0)     // Catch:{ all -> 0x00f6 }
            java.lang.String r13 = r9.toString()     // Catch:{ all -> 0x00f6 }
            r14 = 0
            r15 = 4
            r16 = 0
            wg.a.a(r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x00f6 }
            com.sumsub.sns.core.b<java.lang.String> r9 = r1.f34136a     // Catch:{ all -> 0x00f6 }
            r9.a(r0)     // Catch:{ all -> 0x00f6 }
            okhttp3.Request r0 = r1.a(r3)     // Catch:{ all -> 0x00f6 }
            if (r7 == 0) goto L_0x00d0
            r7.close()     // Catch:{ all -> 0x00f6 }
        L_0x00d0:
            okhttp3.Response r3 = r2.proceed(r0)     // Catch:{ all -> 0x00f6 }
            int r7 = r3.code()     // Catch:{ all -> 0x00f6 }
            if (r7 == r4) goto L_0x00dd
            r1.f34137b = r6     // Catch:{ all -> 0x00f6 }
            goto L_0x00e8
        L_0x00dd:
            r7 = r3
            r3 = r0
        L_0x00df:
            int r0 = r1.f34137b     // Catch:{ all -> 0x00f6 }
            int r0 = r0 + r8
            r1.f34137b = r0     // Catch:{ all -> 0x00f6 }
            if (r0 < r10) goto L_0x0073
            r0 = r3
            r3 = r7
        L_0x00e8:
            int r4 = r1.f34137b     // Catch:{ all -> 0x00f6 }
            if (r4 < r10) goto L_0x00ee
            r1.f34137b = r6     // Catch:{ all -> 0x00f6 }
        L_0x00ee:
            if (r3 != 0) goto L_0x00f4
            okhttp3.Response r3 = r2.proceed(r0)     // Catch:{ all -> 0x00f6 }
        L_0x00f4:
            monitor-exit(r20)
            return r3
        L_0x00f6:
            r0 = move-exception
            monitor-exit(r20)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.network.interceptor.c.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
