package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.jetbrains.annotations.NotNull;

public class c extends d0 {
    @NotNull
    public static final a Companion = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static final long IDLE_TIMEOUT_MILLIS;
    /* access modifiers changed from: private */
    public static final long IDLE_TIMEOUT_NANOS;
    private static final int TIMEOUT_WRITE_SIZE = 65536;
    /* access modifiers changed from: private */
    @NotNull
    public static final Condition condition;
    /* access modifiers changed from: private */
    public static c head;
    /* access modifiers changed from: private */
    @NotNull
    public static final ReentrantLock lock;
    /* access modifiers changed from: private */
    public boolean inQueue;
    /* access modifiers changed from: private */
    public c next;
    /* access modifiers changed from: private */
    public long timeoutAt;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final boolean d(c cVar) {
            ReentrantLock f10 = c.Companion.f();
            f10.lock();
            try {
                if (!cVar.inQueue) {
                    return false;
                }
                cVar.inQueue = false;
                for (c access$getHead$cp = c.head; access$getHead$cp != null; access$getHead$cp = access$getHead$cp.next) {
                    if (access$getHead$cp.next == cVar) {
                        access$getHead$cp.next = cVar.next;
                        cVar.next = null;
                        f10.unlock();
                        return false;
                    }
                }
                f10.unlock();
                return true;
            } finally {
                f10.unlock();
            }
        }

        /* access modifiers changed from: private */
        public final void g(c cVar, long j10, boolean z10) {
            ReentrantLock f10 = c.Companion.f();
            f10.lock();
            try {
                if (!cVar.inQueue) {
                    cVar.inQueue = true;
                    if (c.head == null) {
                        c.head = new c();
                        new b().start();
                    }
                    long nanoTime = System.nanoTime();
                    int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
                    if (i10 != 0 && z10) {
                        cVar.timeoutAt = Math.min(j10, cVar.deadlineNanoTime() - nanoTime) + nanoTime;
                    } else if (i10 != 0) {
                        cVar.timeoutAt = j10 + nanoTime;
                    } else if (z10) {
                        cVar.timeoutAt = cVar.deadlineNanoTime();
                    } else {
                        throw new AssertionError();
                    }
                    long access$remainingNanos = cVar.remainingNanos(nanoTime);
                    c access$getHead$cp = c.head;
                    while (true) {
                        if (access$getHead$cp.next == null) {
                            break;
                        } else if (access$remainingNanos < access$getHead$cp.next.remainingNanos(nanoTime)) {
                            break;
                        } else {
                            access$getHead$cp = access$getHead$cp.next;
                        }
                    }
                    cVar.next = access$getHead$cp.next;
                    access$getHead$cp.next = cVar;
                    if (access$getHead$cp == c.head) {
                        c.Companion.e().signal();
                    }
                    Unit unit = Unit.f39065a;
                    return;
                }
                throw new IllegalStateException("Unbalanced enter/exit".toString());
            } finally {
                f10.unlock();
            }
        }

        public final c c() throws InterruptedException {
            c access$getNext$p = c.head.next;
            if (access$getNext$p == null) {
                long nanoTime = System.nanoTime();
                e().await(c.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
                if (c.head.next != null || System.nanoTime() - nanoTime < c.IDLE_TIMEOUT_NANOS) {
                    return null;
                }
                return c.head;
            }
            long access$remainingNanos = access$getNext$p.remainingNanos(System.nanoTime());
            if (access$remainingNanos > 0) {
                e().await(access$remainingNanos, TimeUnit.NANOSECONDS);
                return null;
            }
            c.head.next = access$getNext$p.next;
            access$getNext$p.next = null;
            return access$getNext$p;
        }

        @NotNull
        public final Condition e() {
            return c.condition;
        }

        @NotNull
        public final ReentrantLock f() {
            return c.lock;
        }
    }

    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|(5:5|6|7|19|8)(5:9|10|11|12|(2:14|23)(1:22))|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0026, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0027, code lost:
            r1.unlock();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
            throw r0;
         */
        /* JADX WARNING: Missing exception handler attribute for start block: B:0:0x0000 */
        /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:18:0x0000, LOOP_START, MTH_ENTER_BLOCK, SYNTHETIC, Splitter:B:0:0x0000] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r3 = this;
            L_0x0000:
                okio.c$a r0 = okio.c.Companion     // Catch:{ InterruptedException -> 0x0000 }
                java.util.concurrent.locks.ReentrantLock r1 = r0.f()     // Catch:{ InterruptedException -> 0x0000 }
                r1.lock()     // Catch:{ InterruptedException -> 0x0000 }
                okio.c r0 = r0.c()     // Catch:{ all -> 0x0026 }
                okio.c r2 = okio.c.head     // Catch:{ all -> 0x0026 }
                if (r0 != r2) goto L_0x001b
                r0 = 0
                okio.c.head = r0     // Catch:{ all -> 0x0026 }
                r1.unlock()     // Catch:{ InterruptedException -> 0x0000 }
                return
            L_0x001b:
                kotlin.Unit r2 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0026 }
                r1.unlock()     // Catch:{ InterruptedException -> 0x0000 }
                if (r0 == 0) goto L_0x0000
                r0.timedOut()     // Catch:{ InterruptedException -> 0x0000 }
                goto L_0x0000
            L_0x0026:
                r0 = move-exception
                r1.unlock()     // Catch:{ InterruptedException -> 0x0000 }
                throw r0     // Catch:{ InterruptedException -> 0x0000 }
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.c.b.run():void");
        }
    }

    /* renamed from: okio.c$c  reason: collision with other inner class name */
    public static final class C0822c implements a0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f44217a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a0 f44218b;

        C0822c(c cVar, a0 a0Var) {
            this.f44217a = cVar;
            this.f44218b = a0Var;
        }

        @NotNull
        /* renamed from: a */
        public c timeout() {
            return this.f44217a;
        }

        public void close() {
            c cVar = this.f44217a;
            a0 a0Var = this.f44218b;
            cVar.enter();
            try {
                a0Var.close();
                Unit unit = Unit.f39065a;
                if (cVar.exit()) {
                    throw cVar.access$newTimeoutException((IOException) null);
                }
            } catch (IOException e10) {
                e = e10;
                if (cVar.exit()) {
                    e = cVar.access$newTimeoutException(e);
                }
                throw e;
            } finally {
                boolean exit = cVar.exit();
            }
        }

        public void flush() {
            c cVar = this.f44217a;
            a0 a0Var = this.f44218b;
            cVar.enter();
            try {
                a0Var.flush();
                Unit unit = Unit.f39065a;
                if (cVar.exit()) {
                    throw cVar.access$newTimeoutException((IOException) null);
                }
            } catch (IOException e10) {
                e = e10;
                if (cVar.exit()) {
                    e = cVar.access$newTimeoutException(e);
                }
                throw e;
            } finally {
                boolean exit = cVar.exit();
            }
        }

        @NotNull
        public String toString() {
            return "AsyncTimeout.sink(" + this.f44218b + ')';
        }

        public void write(@NotNull e eVar, long j10) {
            b.b(eVar.size(), 0, j10);
            while (true) {
                long j11 = 0;
                if (j10 > 0) {
                    x xVar = eVar.f44221a;
                    while (true) {
                        if (j11 >= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                            break;
                        }
                        j11 += (long) (xVar.f44274c - xVar.f44273b);
                        if (j11 >= j10) {
                            j11 = j10;
                            break;
                        }
                        xVar = xVar.f44277f;
                    }
                    c cVar = this.f44217a;
                    a0 a0Var = this.f44218b;
                    cVar.enter();
                    try {
                        a0Var.write(eVar, j11);
                        Unit unit = Unit.f39065a;
                        if (!cVar.exit()) {
                            j10 -= j11;
                        } else {
                            throw cVar.access$newTimeoutException((IOException) null);
                        }
                    } catch (IOException e10) {
                        e = e10;
                        if (cVar.exit()) {
                            e = cVar.access$newTimeoutException(e);
                        }
                        throw e;
                    } finally {
                        boolean exit = cVar.exit();
                    }
                } else {
                    return;
                }
            }
        }
    }

    public static final class d implements c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f44219a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c0 f44220b;

        d(c cVar, c0 c0Var) {
            this.f44219a = cVar;
            this.f44220b = c0Var;
        }

        @NotNull
        /* renamed from: a */
        public c timeout() {
            return this.f44219a;
        }

        public void close() {
            c cVar = this.f44219a;
            c0 c0Var = this.f44220b;
            cVar.enter();
            try {
                c0Var.close();
                Unit unit = Unit.f39065a;
                if (cVar.exit()) {
                    throw cVar.access$newTimeoutException((IOException) null);
                }
            } catch (IOException e10) {
                e = e10;
                if (cVar.exit()) {
                    e = cVar.access$newTimeoutException(e);
                }
                throw e;
            } finally {
                boolean exit = cVar.exit();
            }
        }

        public long read(@NotNull e eVar, long j10) {
            c cVar = this.f44219a;
            c0 c0Var = this.f44220b;
            cVar.enter();
            try {
                long read = c0Var.read(eVar, j10);
                if (!cVar.exit()) {
                    return read;
                }
                throw cVar.access$newTimeoutException((IOException) null);
            } catch (IOException e10) {
                e = e10;
                if (cVar.exit()) {
                    e = cVar.access$newTimeoutException(e);
                }
                throw e;
            } finally {
                boolean exit = cVar.exit();
            }
        }

        @NotNull
        public String toString() {
            return "AsyncTimeout.source(" + this.f44220b + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        lock = reentrantLock;
        condition = reentrantLock.newCondition();
        long millis = TimeUnit.SECONDS.toMillis(60);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* access modifiers changed from: private */
    public final long remainingNanos(long j10) {
        return this.timeoutAt - j10;
    }

    @NotNull
    public final IOException access$newTimeoutException(IOException iOException) {
        return newTimeoutException(iOException);
    }

    public final void enter() {
        long timeoutNanos = timeoutNanos();
        boolean hasDeadline = hasDeadline();
        if (timeoutNanos != 0 || hasDeadline) {
            Companion.g(this, timeoutNanos, hasDeadline);
        }
    }

    public final boolean exit() {
        return Companion.d(this);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public IOException newTimeoutException(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    @NotNull
    public final a0 sink(@NotNull a0 a0Var) {
        return new C0822c(this, a0Var);
    }

    @NotNull
    public final c0 source(@NotNull c0 c0Var) {
        return new d(this, c0Var);
    }

    /* access modifiers changed from: protected */
    public void timedOut() {
    }

    public final <T> T withTimeout(@NotNull Function0<? extends T> function0) {
        enter();
        try {
            T invoke = function0.invoke();
            q.b(1);
            if (!exit()) {
                q.a(1);
                return invoke;
            }
            throw access$newTimeoutException((IOException) null);
        } catch (IOException e10) {
            e = e10;
            if (exit()) {
                e = access$newTimeoutException(e);
            }
            throw e;
        } catch (Throwable th2) {
            q.b(1);
            boolean exit = exit();
            q.a(1);
            throw th2;
        }
    }
}
