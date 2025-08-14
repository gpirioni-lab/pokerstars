package com.urbanairship.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.urbanairship.AirshipExecutors;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import yi.h;

public class RetryingExecutor implements Executor {
    public static final long INITIAL_BACKOFF_MILLIS = 30000;

    /* renamed from: e  reason: collision with root package name */
    private static final Result f38045e = new Result(Status.FINISHED, -1, (a) null);

    /* renamed from: f  reason: collision with root package name */
    private static final Result f38046f = new Result(Status.CANCEL, -1, (a) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Handler f38047a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Executor f38048b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f38049c = false;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final List<Runnable> f38050d = new ArrayList();

    public interface Operation {
        @NonNull
        Result run();
    }

    public static class Result {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final Status f38051a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final long f38052b;

        /* synthetic */ Result(Status status, long j10, a aVar) {
            this(status, j10);
        }

        private Result(Status status, long j10) {
            this.f38051a = status;
            this.f38052b = j10;
        }
    }

    public enum Status {
        FINISHED,
        RETRY,
        CANCEL
    }

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Operation f38053a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f38054b;

        a(Operation operation, long j10) {
            this.f38053a = operation;
            this.f38054b = j10;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(Operation operation, long j10) {
            RetryingExecutor retryingExecutor = RetryingExecutor.this;
            retryingExecutor.execute(operation, retryingExecutor.h(j10));
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0027, code lost:
            if (com.urbanairship.util.RetryingExecutor.Result.a(r0) != com.urbanairship.util.RetryingExecutor.Status.RETRY) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0031, code lost:
            if (com.urbanairship.util.RetryingExecutor.Result.b(r0) < 0) goto L_0x0038;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0033, code lost:
            r0 = com.urbanairship.util.RetryingExecutor.Result.b(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0038, code lost:
            r0 = r7.f38054b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x003a, code lost:
            com.urbanairship.util.RetryingExecutor.f(r7.f38055c).postAtTime(new com.urbanairship.util.d(r7, r7.f38053a, r0), com.urbanairship.util.RetryingExecutor.e(r7.f38055c), android.os.SystemClock.uptimeMillis() + r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x001b, code lost:
            r0 = r7.f38053a.run();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r7 = this;
                com.urbanairship.util.RetryingExecutor r0 = com.urbanairship.util.RetryingExecutor.this
                java.util.List r0 = r0.f38050d
                monitor-enter(r0)
                com.urbanairship.util.RetryingExecutor r1 = com.urbanairship.util.RetryingExecutor.this     // Catch:{ all -> 0x0056 }
                boolean r1 = r1.f38049c     // Catch:{ all -> 0x0056 }
                if (r1 == 0) goto L_0x001a
                com.urbanairship.util.RetryingExecutor r1 = com.urbanairship.util.RetryingExecutor.this     // Catch:{ all -> 0x0056 }
                java.util.List r1 = r1.f38050d     // Catch:{ all -> 0x0056 }
                r1.add(r7)     // Catch:{ all -> 0x0056 }
                monitor-exit(r0)     // Catch:{ all -> 0x0056 }
                return
            L_0x001a:
                monitor-exit(r0)     // Catch:{ all -> 0x0056 }
                com.urbanairship.util.RetryingExecutor$Operation r0 = r7.f38053a
                com.urbanairship.util.RetryingExecutor$Result r0 = r0.run()
                com.urbanairship.util.RetryingExecutor$Status r1 = r0.f38051a
                com.urbanairship.util.RetryingExecutor$Status r2 = com.urbanairship.util.RetryingExecutor.Status.RETRY
                if (r1 != r2) goto L_0x0055
                long r1 = r0.f38052b
                r3 = 0
                int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r5 < 0) goto L_0x0038
                long r0 = r0.f38052b
                goto L_0x003a
            L_0x0038:
                long r0 = r7.f38054b
            L_0x003a:
                com.urbanairship.util.RetryingExecutor r2 = com.urbanairship.util.RetryingExecutor.this
                android.os.Handler r2 = r2.f38047a
                com.urbanairship.util.RetryingExecutor$Operation r3 = r7.f38053a
                com.urbanairship.util.d r4 = new com.urbanairship.util.d
                r4.<init>(r7, r3, r0)
                com.urbanairship.util.RetryingExecutor r3 = com.urbanairship.util.RetryingExecutor.this
                java.util.concurrent.Executor r3 = r3.f38048b
                long r5 = android.os.SystemClock.uptimeMillis()
                long r5 = r5 + r0
                r2.postAtTime(r4, r3, r5)
            L_0x0055:
                return
            L_0x0056:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0056 }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.util.RetryingExecutor.a.run():void");
        }
    }

    private class b implements Operation {

        /* renamed from: a  reason: collision with root package name */
        private final List<? extends Operation> f38056a;

        b(@NonNull List<? extends Operation> list) {
            this.f38056a = new ArrayList(list);
        }

        @NonNull
        public Result run() {
            if (this.f38056a.isEmpty()) {
                return RetryingExecutor.finishedResult();
            }
            Result run = ((Operation) this.f38056a.get(0)).run();
            if (run.f38051a == Status.FINISHED) {
                this.f38056a.remove(0);
                RetryingExecutor.this.execute((Operation) this);
            }
            return run;
        }
    }

    public RetryingExecutor(@NonNull Handler handler, @NonNull Executor executor) {
        this.f38047a = handler;
        this.f38048b = executor;
    }

    public static Result cancelResult() {
        return f38046f;
    }

    public static Result finishedResult() {
        return f38045e;
    }

    /* access modifiers changed from: private */
    public long h(long j10) {
        if (j10 <= 0) {
            return 30000;
        }
        return Math.min(j10 * 2, 120000);
    }

    public static RetryingExecutor newSerialExecutor(Looper looper) {
        return new RetryingExecutor(new Handler(looper), AirshipExecutors.newSerialExecutor());
    }

    public static Result retryResult() {
        return new Result(Status.RETRY, -1, (a) null);
    }

    public void execute(@NonNull Runnable runnable) {
        execute((Operation) new h(runnable));
    }

    public void setPaused(boolean z10) {
        if (z10 != this.f38049c) {
            synchronized (this.f38050d) {
                this.f38049c = z10;
                if (!z10 && !this.f38050d.isEmpty()) {
                    ArrayList<Runnable> arrayList = new ArrayList<>(this.f38050d);
                    this.f38050d.clear();
                    for (Runnable execute : arrayList) {
                        this.f38048b.execute(execute);
                    }
                }
            }
        }
    }

    public static Result retryResult(long j10) {
        return new Result(Status.RETRY, j10, (a) null);
    }

    public void execute(@NonNull Operation operation) {
        execute(operation, 30000);
    }

    public void execute(@NonNull Operation... operationArr) {
        execute((Operation) new b(Arrays.asList(operationArr)));
    }

    public void execute(@NonNull Operation operation, long j10) {
        this.f38048b.execute(new a(operation, j10));
    }
}
