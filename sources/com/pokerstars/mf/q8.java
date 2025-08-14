package com.pokerstars.mf;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import java.io.File;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ld.f0;
import ln.c1;
import ln.i;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;
import sk.y;

public abstract class q8 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public y1 f31562a;

    @f(c = "com.pokerstars.mf.MfUpdateDownloadAndInstallTask", f = "MfUpdateDownloadAndInstallTask.kt", l = {55}, m = "download")
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f31563q;

        /* renamed from: r  reason: collision with root package name */
        Object f31564r;

        /* renamed from: s  reason: collision with root package name */
        Object f31565s;

        /* renamed from: t  reason: collision with root package name */
        Object f31566t;

        /* renamed from: u  reason: collision with root package name */
        /* synthetic */ Object f31567u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ q8 f31568v;

        /* renamed from: w  reason: collision with root package name */
        int f31569w;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(q8 q8Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f31568v = q8Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f31567u = obj;
            this.f31569w |= Integer.MIN_VALUE;
            return this.f31568v.h((URL[]) null, this);
        }
    }

    @f(c = "com.pokerstars.mf.MfUpdateDownloadAndInstallTask$download$4", f = "MfUpdateDownloadAndInstallTask.kt", l = {86, 96}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Boolean>, Object> {
        long A;
        long B;
        int C;
        int D;
        final /* synthetic */ URL E;
        final /* synthetic */ q8 F;
        final /* synthetic */ File G;

        /* renamed from: q  reason: collision with root package name */
        Object f31570q;

        /* renamed from: r  reason: collision with root package name */
        Object f31571r;

        /* renamed from: s  reason: collision with root package name */
        Object f31572s;

        /* renamed from: t  reason: collision with root package name */
        Object f31573t;

        /* renamed from: u  reason: collision with root package name */
        Object f31574u;

        /* renamed from: v  reason: collision with root package name */
        Object f31575v;

        /* renamed from: w  reason: collision with root package name */
        Object f31576w;

        /* renamed from: x  reason: collision with root package name */
        Object f31577x;

        /* renamed from: y  reason: collision with root package name */
        Object f31578y;

        /* renamed from: z  reason: collision with root package name */
        long f31579z;

        static final class a extends t implements Function1<MfAppHealthClient, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Map<String, Object> f31580l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Map<String, Object> map) {
                super(1);
                this.f31580l = map;
            }

            public final void a(@NotNull MfAppHealthClient mfAppHealthClient) {
                mfAppHealthClient.x(com.pokerstars.casinog.analytics.reporting.b.UpdaterError, this.f31580l);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((MfAppHealthClient) obj);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(URL url, q8 q8Var, File file, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.E = url;
            this.F = q8Var;
            this.G = file;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.E, this.F, this.G, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Boolean> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:174:0x0318 A[Catch:{ all -> 0x0344 }] */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x0155 A[SYNTHETIC, Splitter:B:50:0x0155] */
        /* JADX WARNING: Removed duplicated region for block: B:83:0x0211  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r31) {
            /*
                r30 = this;
                r7 = r30
                java.lang.Object r0 = vk.d.f()
                int r1 = r7.D
                r8 = 0
                r9 = 2
                r11 = 1
                if (r1 == 0) goto L_0x00a8
                if (r1 == r11) goto L_0x0070
                if (r1 != r9) goto L_0x0068
                long r1 = r7.B
                long r3 = r7.A
                int r5 = r7.C
                long r12 = r7.f31579z
                java.lang.Object r6 = r7.f31578y
                okio.f r6 = (okio.f) r6
                java.lang.Object r8 = r7.f31577x
                java.io.Closeable r8 = (java.io.Closeable) r8
                java.lang.Object r14 = r7.f31576w
                okio.g r14 = (okio.g) r14
                java.lang.Object r15 = r7.f31575v
                java.io.Closeable r15 = (java.io.Closeable) r15
                java.lang.Object r9 = r7.f31574u
                java.io.Closeable r9 = (java.io.Closeable) r9
                java.lang.Object r10 = r7.f31573t
                com.pokerstars.mf.q8 r10 = (com.pokerstars.mf.q8) r10
                java.lang.Object r11 = r7.f31572s
                java.io.Closeable r11 = (java.io.Closeable) r11
                r17 = r1
                java.lang.Object r1 = r7.f31571r
                kotlin.jvm.internal.l0 r1 = (kotlin.jvm.internal.l0) r1
                java.lang.Object r2 = r7.f31570q
                kotlin.jvm.internal.i0 r2 = (kotlin.jvm.internal.i0) r2
                sk.u.b(r31)     // Catch:{ all -> 0x0063 }
                r31 = r0
                r16 = r1
                r0 = r17
                r17 = r15
                r15 = r6
                r24 = r3
                r4 = r2
                r3 = r7
                r26 = r14
                r14 = r5
                r5 = r24
                r27 = r12
                r13 = r8
                r12 = r10
                r7 = r27
                r10 = r26
                r29 = r11
                r11 = r9
                r9 = r29
                goto L_0x01b5
            L_0x0063:
                r0 = move-exception
                r4 = r0
                r3 = r7
                goto L_0x026f
            L_0x0068:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0070:
                long r1 = r7.A
                int r3 = r7.C
                long r4 = r7.f31579z
                java.lang.Object r6 = r7.f31576w
                okhttp3.ResponseBody r6 = (okhttp3.ResponseBody) r6
                java.lang.Object r9 = r7.f31575v
                java.io.Closeable r9 = (java.io.Closeable) r9
                java.lang.Object r10 = r7.f31574u
                java.io.File r10 = (java.io.File) r10
                java.lang.Object r11 = r7.f31573t
                com.pokerstars.mf.q8 r11 = (com.pokerstars.mf.q8) r11
                java.lang.Object r12 = r7.f31572s
                java.io.Closeable r12 = (java.io.Closeable) r12
                java.lang.Object r13 = r7.f31571r
                kotlin.jvm.internal.l0 r13 = (kotlin.jvm.internal.l0) r13
                java.lang.Object r14 = r7.f31570q
                kotlin.jvm.internal.i0 r14 = (kotlin.jvm.internal.i0) r14
                sk.u.b(r31)     // Catch:{ all -> 0x00a2 }
                r17 = r1
                r1 = r13
                r2 = r14
                r24 = r4
                r5 = r3
                r3 = r11
                r11 = r12
                r12 = r24
                goto L_0x011c
            L_0x00a2:
                r0 = move-exception
                r1 = r0
                r11 = r3
                r3 = r7
                goto L_0x02de
            L_0x00a8:
                sk.u.b(r31)
                kotlin.jvm.internal.i0 r14 = new kotlin.jvm.internal.i0
                r14.<init>()
                kotlin.jvm.internal.l0 r13 = new kotlin.jvm.internal.l0
                r13.<init>()
                okhttp3.Request$Builder r1 = new okhttp3.Request$Builder
                r1.<init>()
                java.net.URL r2 = r7.E
                okhttp3.Request$Builder r1 = r1.url((java.net.URL) r2)
                okhttp3.Request r1 = r1.build()
                okhttp3.OkHttpClient r2 = new okhttp3.OkHttpClient
                r2.<init>()
                okhttp3.Call r1 = r2.newCall(r1)
                r2 = 0
                long r9 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0303 }
                okhttp3.Response r12 = com.google.firebase.perf.network.FirebasePerfOkHttpClient.execute(r1)     // Catch:{ Exception -> 0x02fc }
                com.pokerstars.mf.q8 r11 = r7.F     // Catch:{ Exception -> 0x02fc }
                java.io.File r15 = r7.G     // Catch:{ Exception -> 0x02fc }
                okhttp3.ResponseBody r6 = r12.body()     // Catch:{ all -> 0x02eb }
                boolean r1 = r12.isSuccessful()     // Catch:{ all -> 0x02d3 }
                if (r1 == 0) goto L_0x02b3
                if (r6 == 0) goto L_0x02b3
                long r4 = r6.contentLength()     // Catch:{ all -> 0x02d3 }
                long r2 = r13.f39148a     // Catch:{ all -> 0x02d3 }
                r7.f31570q = r14     // Catch:{ all -> 0x02d3 }
                r7.f31571r = r13     // Catch:{ all -> 0x02d3 }
                r7.f31572s = r12     // Catch:{ all -> 0x02d3 }
                r7.f31573t = r11     // Catch:{ all -> 0x02d3 }
                r7.f31574u = r15     // Catch:{ all -> 0x02d3 }
                r7.f31575v = r6     // Catch:{ all -> 0x02d3 }
                r7.f31576w = r6     // Catch:{ all -> 0x02d3 }
                r7.f31579z = r9     // Catch:{ all -> 0x02d3 }
                r1 = 1
                r7.C = r1     // Catch:{ all -> 0x02af }
                r7.A = r4     // Catch:{ all -> 0x02af }
                r7.D = r1     // Catch:{ all -> 0x02af }
                r1 = r11
                r17 = r4
                r19 = r6
                r6 = r30
                java.lang.Object r1 = r1.o(r2, r4, r6)     // Catch:{ all -> 0x02ad }
                if (r1 != r0) goto L_0x0112
                return r0
            L_0x0112:
                r3 = r11
                r11 = r12
                r1 = r13
                r2 = r14
                r6 = r19
                r5 = 1
                r12 = r9
                r10 = r15
                r9 = r6
            L_0x011c:
                okio.g r15 = r6.source()     // Catch:{ all -> 0x029d }
                r4 = 0
                r6 = 1
                okio.a0 r8 = okio.q.g(r10, r8, r6, r4)     // Catch:{ all -> 0x0284 }
                okio.f r8 = okio.p.c(r8)     // Catch:{ all -> 0x0284 }
                r4 = r0
                r31 = r1
                r0 = 8192(0x2000, double:4.0474E-320)
                okio.e r6 = r8.c()     // Catch:{ all -> 0x0269 }
                long r19 = r15.read(r6, r0)     // Catch:{ all -> 0x0269 }
                r14 = r5
                r10 = r15
                r5 = r17
                r17 = r0
                r0 = r4
                r1 = r31
                r4 = r2
                r15 = r8
                r2 = r10
                r24 = r12
                r12 = r3
                r3 = r7
                r13 = r15
                r7 = r24
                r26 = r11
                r11 = r9
                r9 = r26
            L_0x014f:
                r21 = -1
                int r23 = (r19 > r21 ? 1 : (r19 == r21 ? 0 : -1))
                if (r23 == 0) goto L_0x0211
                r15.t()     // Catch:{ all -> 0x01f9 }
                r21 = r5
                long r5 = r1.f39148a     // Catch:{ all -> 0x01f9 }
                long r5 = r5 + r19
                r1.f39148a = r5     // Catch:{ all -> 0x01f9 }
                r3.f31570q = r4     // Catch:{ all -> 0x01f9 }
                r3.f31571r = r1     // Catch:{ all -> 0x01f9 }
                r3.f31572s = r9     // Catch:{ all -> 0x01f9 }
                r3.f31573t = r12     // Catch:{ all -> 0x01f9 }
                r3.f31574u = r11     // Catch:{ all -> 0x01f9 }
                r3.f31575v = r2     // Catch:{ all -> 0x01f9 }
                r3.f31576w = r10     // Catch:{ all -> 0x01f9 }
                r3.f31577x = r13     // Catch:{ all -> 0x01f9 }
                r3.f31578y = r15     // Catch:{ all -> 0x01f9 }
                r3.f31579z = r7     // Catch:{ all -> 0x01f9 }
                r3.C = r14     // Catch:{ all -> 0x01f9 }
                r19 = r1
                r20 = r2
                r1 = r21
                r3.A = r1     // Catch:{ all -> 0x01e6 }
                r21 = r14
                r31 = r15
                r14 = r17
                r3.B = r14     // Catch:{ all -> 0x01de }
                r17 = r7
                r7 = 2
                r3.D = r7     // Catch:{ all -> 0x01dc }
                r8 = r12
                r16 = r9
                r22 = r10
                r9 = r5
                r6 = r11
                r5 = r12
                r11 = r1
                r7 = r13
                r13 = r3
                java.lang.Object r8 = r8.o(r9, r11, r13)     // Catch:{ all -> 0x01da }
                if (r8 != r0) goto L_0x019d
                return r0
            L_0x019d:
                r12 = r5
                r11 = r6
                r13 = r7
                r9 = r16
                r7 = r17
                r16 = r19
                r17 = r20
                r10 = r22
                r5 = r1
                r24 = r14
                r15 = r31
                r31 = r0
                r0 = r24
                r14 = r21
            L_0x01b5:
                okio.e r2 = r15.c()     // Catch:{ all -> 0x01c6 }
                long r19 = r10.read(r2, r0)     // Catch:{ all -> 0x01c6 }
                r2 = r17
                r17 = r0
                r1 = r16
                r0 = r31
                goto L_0x014f
            L_0x01c6:
                r0 = move-exception
                r2 = r4
                r5 = r14
                r1 = r16
                r15 = r17
                r4 = r0
                r24 = r11
                r11 = r9
                r9 = r24
                r25 = r7
                r8 = r13
                r12 = r25
                goto L_0x026f
            L_0x01da:
                r0 = move-exception
                goto L_0x01ef
            L_0x01dc:
                r0 = move-exception
                goto L_0x01e1
            L_0x01de:
                r0 = move-exception
                r17 = r7
            L_0x01e1:
                r16 = r9
                r6 = r11
                r7 = r13
                goto L_0x01ef
            L_0x01e6:
                r0 = move-exception
                r17 = r7
                r16 = r9
                r6 = r11
                r7 = r13
                r21 = r14
            L_0x01ef:
                r2 = r4
                r9 = r6
                r8 = r7
                r11 = r16
                r12 = r17
                r1 = r19
                goto L_0x020d
            L_0x01f9:
                r0 = move-exception
                r19 = r1
                r20 = r2
                r17 = r7
                r16 = r9
                r6 = r11
                r7 = r13
                r21 = r14
                r2 = r4
                r9 = r6
                r8 = r7
                r11 = r16
                r12 = r17
            L_0x020d:
                r15 = r20
                goto L_0x0265
            L_0x0211:
                r19 = r1
                r20 = r2
                r17 = r7
                r16 = r9
                r6 = r11
                r7 = r13
                r21 = r14
                r31 = r15
                r31.flush()     // Catch:{ all -> 0x0259 }
                kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0259 }
                r0 = 0
                al.c.a(r7, r0)     // Catch:{ all -> 0x024a }
                r15 = r20
                al.c.a(r15, r0)     // Catch:{ all -> 0x023c }
                r1 = 1
                r4.f39142a = r1     // Catch:{ all -> 0x023c }
                r14 = r4
                r9 = r6
                r12 = r16
                r4 = r17
                r13 = r19
                r8 = r21
                goto L_0x02bc
            L_0x023c:
                r0 = move-exception
                r1 = r0
                r14 = r4
                r9 = r6
                r12 = r16
                r4 = r17
                r13 = r19
                r11 = r21
                goto L_0x02de
            L_0x024a:
                r0 = move-exception
                r15 = r20
                r1 = r0
                r14 = r4
                r9 = r6
                r12 = r16
                r4 = r17
                r13 = r19
                r11 = r21
                goto L_0x0293
            L_0x0259:
                r0 = move-exception
                r15 = r20
                r2 = r4
                r9 = r6
                r8 = r7
                r11 = r16
                r12 = r17
                r1 = r19
            L_0x0265:
                r5 = r21
            L_0x0267:
                r4 = r0
                goto L_0x026f
            L_0x0269:
                r0 = move-exception
                r3 = r30
                r1 = r31
                goto L_0x0267
            L_0x026f:
                throw r4     // Catch:{ all -> 0x0270 }
            L_0x0270:
                r0 = move-exception
                r6 = r0
                al.c.a(r8, r4)     // Catch:{ all -> 0x0276 }
                throw r6     // Catch:{ all -> 0x0276 }
            L_0x0276:
                r0 = move-exception
                r14 = r2
                r24 = r1
                r1 = r0
                r25 = r12
                r13 = r24
                r12 = r11
                r11 = r5
                r4 = r25
                goto L_0x0293
            L_0x0284:
                r0 = move-exception
                r31 = r1
                r3 = r30
                r1 = r0
                r14 = r2
                r24 = r12
                r13 = r31
                r12 = r11
                r11 = r5
                r4 = r24
            L_0x0293:
                throw r1     // Catch:{ all -> 0x0294 }
            L_0x0294:
                r0 = move-exception
                r2 = r0
                al.c.a(r15, r1)     // Catch:{ all -> 0x029a }
                throw r2     // Catch:{ all -> 0x029a }
            L_0x029a:
                r0 = move-exception
                r1 = r0
                goto L_0x02de
            L_0x029d:
                r0 = move-exception
                r31 = r1
                r3 = r30
                r1 = r0
                r14 = r2
                r24 = r12
                r13 = r31
                r12 = r11
                r11 = r5
                r4 = r24
                goto L_0x02de
            L_0x02ad:
                r0 = move-exception
                goto L_0x02d6
            L_0x02af:
                r0 = move-exception
                r19 = r6
                goto L_0x02d7
            L_0x02b3:
                r19 = r6
                r1 = 1
                r3 = r30
                r4 = r9
                r9 = r19
                r8 = 1
            L_0x02bc:
                kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x02cf }
                r0 = 0
                al.c.a(r9, r0)     // Catch:{ all -> 0x02cb }
                al.c.a(r12, r0)     // Catch:{ Exception -> 0x02c7 }
                goto L_0x0344
            L_0x02c7:
                r0 = move-exception
                r1 = r3
                r2 = r4
                goto L_0x02fa
            L_0x02cb:
                r0 = move-exception
                r1 = r3
                r2 = r4
                goto L_0x02e9
            L_0x02cf:
                r0 = move-exception
                r1 = r0
                r11 = r8
                goto L_0x02de
            L_0x02d3:
                r0 = move-exception
                r19 = r6
            L_0x02d6:
                r1 = 1
            L_0x02d7:
                r3 = r30
                r1 = r0
                r4 = r9
                r9 = r19
                r11 = 1
            L_0x02de:
                throw r1     // Catch:{ all -> 0x02df }
            L_0x02df:
                r0 = move-exception
                r2 = r0
                al.c.a(r9, r1)     // Catch:{ all -> 0x02e5 }
                throw r2     // Catch:{ all -> 0x02e5 }
            L_0x02e5:
                r0 = move-exception
                r1 = r3
                r2 = r4
                r8 = r11
            L_0x02e9:
                r4 = r0
                goto L_0x02f2
            L_0x02eb:
                r0 = move-exception
                r1 = 1
                r1 = r30
                r4 = r0
                r2 = r9
                r8 = 1
            L_0x02f2:
                throw r4     // Catch:{ all -> 0x02f3 }
            L_0x02f3:
                r0 = move-exception
                r5 = r0
                al.c.a(r12, r4)     // Catch:{ Exception -> 0x02f9 }
                throw r5     // Catch:{ Exception -> 0x02f9 }
            L_0x02f9:
                r0 = move-exception
            L_0x02fa:
                r9 = r8
                goto L_0x0307
            L_0x02fc:
                r0 = move-exception
                r1 = 1
                r1 = r30
                r2 = r9
                r9 = 1
                goto L_0x0307
            L_0x0303:
                r0 = move-exception
                r9 = 0
                r1 = r30
            L_0x0307:
                com.pokerstars.mf.d1.f(r0)     // Catch:{ all -> 0x0344 }
                long r4 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0344 }
                long r7 = r4 - r2
                com.pokerstars.mf.q8 r4 = r1.F     // Catch:{ all -> 0x0344 }
                java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0344 }
                if (r0 != 0) goto L_0x031a
                java.lang.String r0 = "updater exception"
            L_0x031a:
                r5 = r0
                java.net.URL r6 = r1.E     // Catch:{ all -> 0x0344 }
                long r10 = r13.f39148a     // Catch:{ all -> 0x0344 }
                java.util.Map r0 = r4.q(r5, r6, r7, r9, r10)     // Catch:{ all -> 0x0344 }
                java.lang.String r1 = "UPDATER_LOG"
                java.util.Collection r2 = r0.values()     // Catch:{ all -> 0x0344 }
                java.lang.String r3 = ";"
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 62
                r10 = 0
                java.lang.String r2 = kotlin.collections.z.r0(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0344 }
                com.pokerstars.mf.d1.e(r1, r2)     // Catch:{ all -> 0x0344 }
                com.pokerstars.casinog.analytics.reporting.MfAppHealthClient$c r1 = com.pokerstars.casinog.analytics.reporting.MfAppHealthClient.f23736g     // Catch:{ all -> 0x0344 }
                com.pokerstars.mf.q8$b$a r2 = new com.pokerstars.mf.q8$b$a     // Catch:{ all -> 0x0344 }
                r2.<init>(r0)     // Catch:{ all -> 0x0344 }
                r1.g(r2)     // Catch:{ all -> 0x0344 }
            L_0x0344:
                boolean r0 = r14.f39142a
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.b.a(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.q8.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @f(c = "com.pokerstars.mf.MfUpdateDownloadAndInstallTask$execute$1", f = "MfUpdateDownloadAndInstallTask.kt", l = {33, 34}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f31581q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ q8 f31582r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ URL[] f31583s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(q8 q8Var, URL[] urlArr, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f31582r = q8Var;
            this.f31583s = urlArr;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f31582r, this.f31583s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f31581q;
            if (i10 == 0) {
                u.b(obj);
                q8 q8Var = this.f31582r;
                URL[] urlArr = this.f31583s;
                this.f31581q = 1;
                obj = q8Var.h(urlArr, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else if (i10 == 2) {
                u.b(obj);
                this.f31582r.f31562a = null;
                return Unit.f39065a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q8 q8Var2 = this.f31582r;
            this.f31581q = 2;
            if (q8Var2.n((Intent) obj, this) == f10) {
                return f10;
            }
            this.f31582r.f31562a = null;
            return Unit.f39065a;
        }
    }

    @f(c = "com.pokerstars.mf.MfUpdateDownloadAndInstallTask$onPostExecute$2", f = "MfUpdateDownloadAndInstallTask.kt", l = {}, m = "invokeSuspend")
    static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f31584q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Intent f31585r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ q8 f31586s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Intent intent, q8 q8Var, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f31585r = intent;
            this.f31586s = q8Var;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f31585r, this.f31586s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f31584q == 0) {
                u.b(obj);
                Intent intent = this.f31585r;
                if (intent != null) {
                    this.f31586s.p(intent);
                } else {
                    this.f31586s.m();
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @f(c = "com.pokerstars.mf.MfUpdateDownloadAndInstallTask$onProgressUpdate$2", f = "MfUpdateDownloadAndInstallTask.kt", l = {}, m = "invokeSuspend")
    static final class e extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f31587q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ q8 f31588r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ long f31589s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ long f31590t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(q8 q8Var, long j10, long j11, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f31588r = q8Var;
            this.f31589s = j10;
            this.f31590t = j11;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f31588r, this.f31589s, this.f31590t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f31587q == 0) {
                u.b(obj);
                this.f31588r.l((int) this.f31589s, (int) this.f31590t);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final Object g(URL url, File file, kotlin.coroutines.d<? super Boolean> dVar) {
        return i.g(c1.b(), new b(url, this, file, (kotlin.coroutines.d<? super b>) null), dVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object h(java.net.URL[] r8, kotlin.coroutines.d<? super android.content.Intent> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.pokerstars.mf.q8.a
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.pokerstars.mf.q8$a r0 = (com.pokerstars.mf.q8.a) r0
            int r1 = r0.f31569w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f31569w = r1
            goto L_0x0018
        L_0x0013:
            com.pokerstars.mf.q8$a r0 = new com.pokerstars.mf.q8$a
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f31567u
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f31569w
            r3 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 != r3) goto L_0x0039
            java.lang.Object r8 = r0.f31566t
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r2 = r0.f31565s
            java.io.File r2 = (java.io.File) r2
            java.lang.Object r4 = r0.f31564r
            java.net.URL[] r4 = (java.net.URL[]) r4
            java.lang.Object r5 = r0.f31563q
            com.pokerstars.mf.q8 r5 = (com.pokerstars.mf.q8) r5
            sk.u.b(r9)
            goto L_0x009c
        L_0x0039:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0041:
            sk.u.b(r9)
            if (r8 == 0) goto L_0x00ab
            android.content.Context r9 = ld.f0.y0()
            r2 = 24
            int r4 = android.os.Build.VERSION.SDK_INT
            if (r2 > r4) goto L_0x0055
            java.io.File r9 = r9.getCacheDir()
            goto L_0x0059
        L_0x0055:
            java.io.File r9 = r9.getExternalCacheDir()
        L_0x0059:
            java.io.File r2 = new java.io.File
            java.lang.String r4 = "updates"
            r2.<init>(r9, r4)
            boolean r9 = r2.exists()
            if (r9 != 0) goto L_0x006c
            boolean r9 = r2.mkdirs()
            if (r9 == 0) goto L_0x00ab
        L_0x006c:
            java.io.File r9 = new java.io.File
            java.lang.String r4 = "update.apk"
            r9.<init>(r2, r4)
            java.util.Iterator r2 = kotlin.jvm.internal.c.a(r8)
            r5 = r7
            r6 = r9
            r9 = r8
            r8 = r2
            r2 = r6
        L_0x007c:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L_0x00ab
            java.lang.Object r4 = r8.next()
            java.net.URL r4 = (java.net.URL) r4
            r0.f31563q = r5
            r0.f31564r = r9
            r0.f31565s = r2
            r0.f31566t = r8
            r0.f31569w = r3
            java.lang.Object r4 = r5.g(r4, r2, r0)
            if (r4 != r1) goto L_0x0099
            return r1
        L_0x0099:
            r6 = r4
            r4 = r9
            r9 = r6
        L_0x009c:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x00a9
            android.content.Intent r8 = r5.j(r2)
            return r8
        L_0x00a9:
            r9 = r4
            goto L_0x007c
        L_0x00ab:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.q8.h(java.net.URL[], kotlin.coroutines.d):java.lang.Object");
    }

    @NonNull
    private final Intent j(File file) {
        Intent intent;
        if (24 <= Build.VERSION.SDK_INT) {
            Uri uriForFile = FileProvider.getUriForFile(f0.y0(), w.f31748c.f(), file);
            intent = new Intent("android.intent.action.INSTALL_PACKAGE");
            intent.setData(uriForFile);
            intent.addFlags(1);
        } else {
            Uri fromFile = Uri.fromFile(file);
            intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(fromFile, "application/vnd.android.package-archive");
        }
        intent.addFlags(268435456);
        return intent;
    }

    /* access modifiers changed from: private */
    public final Object n(Intent intent, kotlin.coroutines.d<? super Unit> dVar) {
        Object g10 = i.g(c1.c(), new d(intent, this, (kotlin.coroutines.d<? super d>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }

    /* access modifiers changed from: private */
    public final Object o(long j10, long j11, kotlin.coroutines.d<? super Unit> dVar) {
        Object g10 = i.g(c1.c(), new e(this, j10, j11, (kotlin.coroutines.d<? super e>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }

    /* access modifiers changed from: private */
    public final Map<String, Object> q(String str, URL url, long j10, int i10, long j11) {
        return n0.m(y.a("UPDATER_ERROR", str), y.a("UPDATER_URL", url.toString()), y.a("UPDATER_TIME_TAKEN", String.valueOf(j10)), y.a("UPDATER_ATTEMPT", String.valueOf(i10)), y.a("UPDATER_DOWNLOADED_BYTES_SO_FAR", String.valueOf(j11)), y.a("UPDATER_SELECTED_COUNTRY", MfRAMService.R1().q2().c()), y.a("UPDATER_GEO_COUNTRY", MfRAMService.R1().M1()), y.a("UPDATER_IP_COUNTRY", MfRAMService.R1().S1()));
    }

    public final Unit f() {
        y1 y1Var = this.f31562a;
        if (y1Var == null) {
            return null;
        }
        y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        return Unit.f39065a;
    }

    public final void i(@NotNull URL[] urlArr) {
        k();
        this.f31562a = k.d(n0.a(c1.a()), (CoroutineContext) null, (o0) null, new c(this, urlArr, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
    }

    /* access modifiers changed from: protected */
    public abstract void k();

    /* access modifiers changed from: protected */
    public abstract void l(int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract void m();

    /* access modifiers changed from: protected */
    public abstract void p(@NotNull Intent intent);
}
