package com.sumsub.sns.core.common;

import com.sumsub.log.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m0;
import ln.c2;
import nn.r;
import nn.u;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lokhttp3/OkHttpClient;", "httpClient", "", "url", "Lon/f;", "a", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class z0 {

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lnn/r;", "", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.common.WebSocketFlowKt$webSocketFlow$1", f = "WebSocketFlow.kt", l = {72, 59}, m = "invokeSuspend")
    static final class a extends l implements Function2<r<? super String>, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f33586a;

        /* renamed from: b  reason: collision with root package name */
        Object f33587b;

        /* renamed from: c  reason: collision with root package name */
        int f33588c;

        /* renamed from: d  reason: collision with root package name */
        private /* synthetic */ Object f33589d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f33590e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ OkHttpClient f33591f;

        @Metadata(bv = {}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016J \u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0016¨\u0006\u0011"}, d2 = {"com/sumsub/sns/core/common/z0$a$a", "Lokhttp3/WebSocketListener;", "Lokhttp3/WebSocket;", "webSocket", "", "t", "Lokhttp3/Response;", "response", "", "onFailure", "", "text", "onMessage", "", "code", "reason", "onClosed", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.common.z0$a$a  reason: collision with other inner class name */
        public static final class C0541a extends WebSocketListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ m0<d<Unit>> f33592a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ r<String> f33593b;

            C0541a(m0<d<Unit>> m0Var, r<? super String> rVar) {
                this.f33592a = m0Var;
                this.f33593b = rVar;
            }

            public void onClosed(@NotNull WebSocket webSocket, int i10, @NotNull String str) {
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                wg.a.a(aVar, "webSocketFlow", "WebSocketListener.onClosed: code=" + i10 + " reason=" + str, (Throwable) null, 4, (Object) null);
                u.a.a(this.f33593b.d(), (Throwable) null, 1, (Object) null);
            }

            public void onFailure(@NotNull WebSocket webSocket, @NotNull Throwable th2, Response response) {
                CoroutineContext context;
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                wg.a.b(aVar, "webSocketFlow", "WebSocketListener.onFailure: \n" + th2 + 10 + response, (Throwable) null, 4, (Object) null);
                d dVar = (d) this.f33592a.f39149a;
                boolean z10 = true;
                if (dVar == null || (context = dVar.getContext()) == null || !c2.k(context)) {
                    z10 = false;
                }
                if (z10) {
                    try {
                        d dVar2 = (d) this.f33592a.f39149a;
                        if (dVar2 != null) {
                            t.a aVar2 = t.f39789b;
                            dVar2.resumeWith(t.b(Unit.f39065a));
                        }
                    } catch (Exception e10) {
                        b.b(com.sumsub.log.a.f32454a, "webSocketFlow", "Failed to resume", e10);
                    }
                    this.f33593b.k("");
                }
            }

            public void onMessage(@NotNull WebSocket webSocket, @NotNull String str) {
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                wg.a.a(aVar, "webSocketFlow", "WebSocketListener.onMessage: text=" + str, (Throwable) null, 4, (Object) null);
                this.f33593b.k(str);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, OkHttpClient okHttpClient, d<? super a> dVar) {
            super(2, dVar);
            this.f33590e = str;
            this.f33591f = okHttpClient;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull r<? super String> rVar, d<? super Unit> dVar) {
            return ((a) create(rVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f33590e, this.f33591f, dVar);
            aVar.f33589d = obj;
            return aVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x009e A[Catch:{ all -> 0x003b }] */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x00a4 A[Catch:{ all -> 0x003b }] */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x00c3 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r13.f33588c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x003e
                if (r1 == r3) goto L_0x002a
                if (r1 != r2) goto L_0x0022
                java.lang.Object r1 = r13.f33587b
                com.sumsub.sns.core.common.z0$a$a r1 = (com.sumsub.sns.core.common.z0.a.C0541a) r1
                java.lang.Object r4 = r13.f33586a
                okhttp3.WebSocket r4 = (okhttp3.WebSocket) r4
                java.lang.Object r5 = r13.f33589d
                kotlin.jvm.internal.m0 r5 = (kotlin.jvm.internal.m0) r5
                sk.u.b(r14)     // Catch:{ all -> 0x003b }
                r14 = r13
            L_0x001e:
                r12 = r5
                r5 = r1
                r1 = r12
                goto L_0x005d
            L_0x0022:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L_0x002a:
                java.lang.Object r1 = r13.f33587b
                com.sumsub.sns.core.common.z0$a$a r1 = (com.sumsub.sns.core.common.z0.a.C0541a) r1
                java.lang.Object r4 = r13.f33586a
                okhttp3.WebSocket r4 = (okhttp3.WebSocket) r4
                java.lang.Object r5 = r13.f33589d
                kotlin.jvm.internal.m0 r5 = (kotlin.jvm.internal.m0) r5
                sk.u.b(r14)     // Catch:{ all -> 0x003b }
                r14 = r13
                goto L_0x00a7
            L_0x003b:
                r14 = move-exception
                goto L_0x00c4
            L_0x003e:
                sk.u.b(r14)
                java.lang.Object r14 = r13.f33589d
                nn.r r14 = (nn.r) r14
                kotlin.jvm.internal.m0 r1 = new kotlin.jvm.internal.m0
                r1.<init>()
                r4 = 0
                com.sumsub.sns.core.common.z0$a$a r5 = new com.sumsub.sns.core.common.z0$a$a
                r5.<init>(r1, r14)
                com.sumsub.log.a r6 = com.sumsub.log.a.f32454a
                r9 = 0
                r10 = 4
                r11 = 0
                java.lang.String r7 = "webSocketFlow"
                java.lang.String r8 = "Start WebSocket flow"
                wg.a.a(r6, r7, r8, r9, r10, r11)
                r14 = r13
            L_0x005d:
                com.sumsub.log.a r6 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x003b }
                java.lang.String r7 = "webSocketFlow"
                java.lang.String r8 = "WebSocket newWebSocket"
                r9 = 0
                r10 = 4
                r11 = 0
                wg.a.a(r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x003b }
                okhttp3.Request$Builder r6 = new okhttp3.Request$Builder     // Catch:{ all -> 0x003b }
                r6.<init>()     // Catch:{ all -> 0x003b }
                java.lang.String r7 = r14.f33590e     // Catch:{ all -> 0x003b }
                okhttp3.Request$Builder r6 = r6.url((java.lang.String) r7)     // Catch:{ all -> 0x003b }
                okhttp3.Request r6 = r6.build()     // Catch:{ all -> 0x003b }
                okhttp3.OkHttpClient r7 = r14.f33591f     // Catch:{ all -> 0x003b }
                okhttp3.WebSocket r4 = r7.newWebSocket(r6, r5)     // Catch:{ all -> 0x003b }
                r14.f33589d = r1     // Catch:{ all -> 0x003b }
                r14.f33586a = r4     // Catch:{ all -> 0x003b }
                r14.f33587b = r5     // Catch:{ all -> 0x003b }
                r14.f33588c = r3     // Catch:{ all -> 0x003b }
                ln.p r6 = new ln.p     // Catch:{ all -> 0x003b }
                kotlin.coroutines.d r7 = vk.c.d(r14)     // Catch:{ all -> 0x003b }
                r6.<init>(r7, r3)     // Catch:{ all -> 0x003b }
                r6.C()     // Catch:{ all -> 0x003b }
                r1.f39149a = r6     // Catch:{ all -> 0x003b }
                java.lang.Object r6 = r6.z()     // Catch:{ all -> 0x003b }
                java.lang.Object r7 = vk.d.f()     // Catch:{ all -> 0x003b }
                if (r6 != r7) goto L_0x00a1
                kotlin.coroutines.jvm.internal.h.c(r14)     // Catch:{ all -> 0x003b }
            L_0x00a1:
                if (r6 != r0) goto L_0x00a4
                return r0
            L_0x00a4:
                r12 = r5
                r5 = r1
                r1 = r12
            L_0x00a7:
                com.sumsub.log.a r6 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x003b }
                java.lang.String r7 = "webSocketFlow"
                java.lang.String r8 = "WebSocket flow delay reconnect"
                r9 = 0
                r10 = 4
                r11 = 0
                wg.a.a(r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x003b }
                r6 = 10000(0x2710, double:4.9407E-320)
                r14.f33589d = r5     // Catch:{ all -> 0x003b }
                r14.f33586a = r4     // Catch:{ all -> 0x003b }
                r14.f33587b = r1     // Catch:{ all -> 0x003b }
                r14.f33588c = r2     // Catch:{ all -> 0x003b }
                java.lang.Object r6 = ln.w0.a(r6, r14)     // Catch:{ all -> 0x003b }
                if (r6 != r0) goto L_0x001e
                return r0
            L_0x00c4:
                com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
                r8 = 0
                r9 = 4
                r10 = 0
                java.lang.String r6 = "webSocketFlow"
                java.lang.String r7 = "WebSocket finalization"
                r5 = r0
                wg.a.a(r5, r6, r7, r8, r9, r10)
                if (r4 == 0) goto L_0x00de
                r1 = 1000(0x3e8, float:1.401E-42)
                java.lang.String r2 = "finalization"
                boolean r1 = r4.close(r1, r2)
                kotlin.coroutines.jvm.internal.b.a(r1)
            L_0x00de:
                r8 = 0
                r9 = 4
                r10 = 0
                java.lang.String r6 = "webSocketFlow"
                java.lang.String r7 = "Stop WebSocket flow"
                r5 = r0
                wg.a.a(r5, r6, r7, r8, r9, r10)
                throw r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.z0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @NotNull
    public static final on.f<String> a(@NotNull OkHttpClient okHttpClient, @NotNull String str) {
        return h.e(new a(str, okHttpClient, (d<? super a>) null));
    }
}
