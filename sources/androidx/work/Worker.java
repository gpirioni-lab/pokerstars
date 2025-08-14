package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.impl.utils.futures.c;
import androidx.work.o;
import com.google.common.util.concurrent.ListenableFuture;

public abstract class Worker extends o {
    c<o.a> mFuture;

    class a implements Runnable {
        a() {
        }

        public void run() {
            try {
                Worker.this.mFuture.o(Worker.this.doWork());
            } catch (Throwable th2) {
                Worker.this.mFuture.p(th2);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f7322a;

        b(c cVar) {
            this.f7322a = cVar;
        }

        public void run() {
            try {
                this.f7322a.o(Worker.this.getForegroundInfo());
            } catch (Throwable th2) {
                this.f7322a.p(th2);
            }
        }
    }

    public Worker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @NonNull
    public abstract o.a doWork();

    @NonNull
    public h getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }

    @NonNull
    public ListenableFuture<h> getForegroundInfoAsync() {
        c s10 = c.s();
        getBackgroundExecutor().execute(new b(s10));
        return s10;
    }

    @NonNull
    public final ListenableFuture<o.a> startWork() {
        this.mFuture = c.s();
        getBackgroundExecutor().execute(new a());
        return this.mFuture;
    }
}
