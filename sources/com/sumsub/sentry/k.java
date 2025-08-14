package com.sumsub.sentry;

import java.net.InetAddress;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0002\u000e\u0005B!\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u001f\u0010 B\t\b\u0012¢\u0006\u0004\b\u001f\u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u001c\u0010\u001b\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001e\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001d¨\u0006\""}, d2 = {"Lcom/sumsub/sentry/k;", "", "", "g", "e", "c", "", "d", "", "a", "J", "cacheDuration", "Ljava/util/concurrent/Callable;", "Ljava/net/InetAddress;", "b", "Ljava/util/concurrent/Callable;", "getLocalhost", "Ljava/lang/String;", "hostname", "expirationTimestamp", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "updateRunning", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "f", "Ljava/util/concurrent/ExecutorService;", "executorService", "", "()Z", "isClosed", "<init>", "(JLjava/util/concurrent/Callable;)V", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class k {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final b f32887g = new b((DefaultConstructorMarker) null);

    /* renamed from: h  reason: collision with root package name */
    private static final long f32888h = TimeUnit.HOURS.toMillis(5);

    /* renamed from: i  reason: collision with root package name */
    private static final long f32889i = TimeUnit.SECONDS.toMillis(1);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final m<k> f32890j = o.a(a.f32897a);

    /* renamed from: a  reason: collision with root package name */
    private final long f32891a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Callable<InetAddress> f32892b;

    /* renamed from: c  reason: collision with root package name */
    private volatile String f32893c;

    /* renamed from: d  reason: collision with root package name */
    private volatile long f32894d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final AtomicBoolean f32895e;

    /* renamed from: f  reason: collision with root package name */
    private final ExecutorService f32896f;

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/sumsub/sentry/k;", "a", "()Lcom/sumsub/sentry/k;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function0<k> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f32897a = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final k invoke() {
            return new k((DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sentry/k$b;", "", "Lcom/sumsub/sentry/k;", "instance$delegate", "Lsk/m;", "a", "()Lcom/sumsub/sentry/k;", "instance", "", "GET_HOSTNAME_TIMEOUT", "J", "HOSTNAME_CACHE_DURATION", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final k a() {
            return (k) k.f32890j.getValue();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/sumsub/sentry/k$c;", "Ljava/util/concurrent/ThreadFactory;", "Ljava/lang/Runnable;", "r", "Ljava/lang/Thread;", "newThread", "", "a", "I", "cnt", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class c implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private int f32898a;

        @NotNull
        public Thread newThread(@NotNull Runnable runnable) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SentryHostnameCache-");
            int i10 = this.f32898a;
            this.f32898a = i10 + 1;
            sb2.append(i10);
            Thread thread = new Thread(runnable, sb2.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    public k(long j10) {
        this(j10, (Callable) null, 2, (DefaultConstructorMarker) null);
    }

    public k(long j10, @NotNull Callable<InetAddress> callable) {
        this.f32891a = j10;
        this.f32892b = callable;
        this.f32895e = new AtomicBoolean(false);
        this.f32896f = Executors.newSingleThreadExecutor(new c());
        g();
    }

    public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* access modifiers changed from: private */
    public static final InetAddress a() {
        return InetAddress.getLocalHost();
    }

    private final void e() {
        this.f32894d = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(1);
    }

    private final void g() {
        try {
            this.f32896f.submit(new s0(this)).get(f32889i, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            e();
        } catch (ExecutionException unused2) {
            e();
        } catch (TimeoutException unused3) {
            e();
        } catch (RuntimeException unused4) {
            e();
        }
    }

    public final void c() {
        this.f32896f.shutdown();
    }

    public final String d() {
        if (this.f32894d < System.currentTimeMillis() && this.f32895e.compareAndSet(false, true)) {
            g();
        }
        return this.f32893c;
    }

    public final boolean f() {
        return this.f32896f.isShutdown();
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: private */
    public static final Void a(k kVar) {
        try {
            kVar.f32893c = kVar.f32892b.call().getCanonicalHostName();
            kVar.f32894d = System.currentTimeMillis() + kVar.f32891a;
            kVar.f32895e.set(false);
            return null;
        } catch (Throwable th2) {
            kVar.f32895e.set(false);
            throw th2;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ k(long r1, java.util.concurrent.Callable r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
        /*
            r0 = this;
            r4 = r4 & 2
            if (r4 == 0) goto L_0x0009
            com.sumsub.sentry.t0 r3 = new com.sumsub.sentry.t0
            r3.<init>()
        L_0x0009:
            r0.<init>(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.k.<init>(long, java.util.concurrent.Callable, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private k() {
        this(f32888h, (Callable) null, 2, (DefaultConstructorMarker) null);
    }
}
