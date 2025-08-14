package u0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@RequiresApi
class b<I, O> extends d<O> implements Runnable {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private a<? super I, ? extends O> f15349c;

    /* renamed from: d  reason: collision with root package name */
    private final BlockingQueue<Boolean> f15350d = new LinkedBlockingQueue(1);

    /* renamed from: e  reason: collision with root package name */
    private final CountDownLatch f15351e = new CountDownLatch(1);
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private ListenableFuture<? extends I> f15352f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    volatile ListenableFuture<? extends O> f15353g;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ListenableFuture f15354a;

        a(ListenableFuture listenableFuture) {
            this.f15354a = listenableFuture;
        }

        public void run() {
            try {
                b.this.b(f.e(this.f15354a));
            } catch (CancellationException unused) {
                b.this.cancel(false);
                b.this.f15353g = null;
                return;
            } catch (ExecutionException e10) {
                b.this.c(e10.getCause());
            } catch (Throwable th2) {
                b.this.f15353g = null;
                throw th2;
            }
            b.this.f15353g = null;
        }
    }

    b(@NonNull a<? super I, ? extends O> aVar, @NonNull ListenableFuture<? extends I> listenableFuture) {
        this.f15349c = (a) i.g(aVar);
        this.f15352f = (ListenableFuture) i.g(listenableFuture);
    }

    private void f(@Nullable Future<?> future, boolean z10) {
        if (future != null) {
            future.cancel(z10);
        }
    }

    private <E> void g(@NonNull BlockingQueue<E> blockingQueue, @NonNull E e10) {
        boolean z10 = false;
        while (true) {
            try {
                blockingQueue.put(e10);
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private <E> E h(@NonNull BlockingQueue<E> blockingQueue) {
        E take;
        boolean z10 = false;
        while (true) {
            try {
                take = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return take;
    }

    public boolean cancel(boolean z10) {
        if (!super.cancel(z10)) {
            return false;
        }
        g(this.f15350d, Boolean.valueOf(z10));
        f(this.f15352f, z10);
        f(this.f15353g, z10);
        return true;
    }

    @Nullable
    public O get() throws InterruptedException, ExecutionException {
        if (!isDone()) {
            ListenableFuture<? extends I> listenableFuture = this.f15352f;
            if (listenableFuture != null) {
                listenableFuture.get();
            }
            this.f15351e.await();
            ListenableFuture<? extends O> listenableFuture2 = this.f15353g;
            if (listenableFuture2 != null) {
                listenableFuture2.get();
            }
        }
        return super.get();
    }

    public void run() {
        try {
            try {
                ListenableFuture<? extends O> apply = this.f15349c.apply(f.e(this.f15352f));
                this.f15353g = apply;
                if (isCancelled()) {
                    apply.cancel(((Boolean) h(this.f15350d)).booleanValue());
                    this.f15353g = null;
                    this.f15349c = null;
                    this.f15352f = null;
                    this.f15351e.countDown();
                    return;
                }
                apply.addListener(new a(apply), t0.a.a());
                this.f15349c = null;
                this.f15352f = null;
                this.f15351e.countDown();
            } catch (UndeclaredThrowableException e10) {
                c(e10.getCause());
            } catch (Exception e11) {
                c(e11);
            } catch (Error e12) {
                c(e12);
            } catch (Throwable th2) {
                this.f15349c = null;
                this.f15352f = null;
                this.f15351e.countDown();
                throw th2;
            }
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e13) {
            c(e13.getCause());
        }
    }

    @Nullable
    public O get(long j10, @NonNull TimeUnit timeUnit) throws TimeoutException, ExecutionException, InterruptedException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            ListenableFuture<? extends I> listenableFuture = this.f15352f;
            if (listenableFuture != null) {
                long nanoTime = System.nanoTime();
                listenableFuture.get(j10, timeUnit);
                j10 -= Math.max(0, System.nanoTime() - nanoTime);
            }
            long nanoTime2 = System.nanoTime();
            if (this.f15351e.await(j10, timeUnit)) {
                j10 -= Math.max(0, System.nanoTime() - nanoTime2);
                ListenableFuture<? extends O> listenableFuture2 = this.f15353g;
                if (listenableFuture2 != null) {
                    listenableFuture2.get(j10, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return super.get(j10, timeUnit);
    }
}
