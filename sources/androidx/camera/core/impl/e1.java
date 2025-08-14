package androidx.camera.core.impl;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z0;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import u0.c;
import u0.f;

@RequiresApi
public final class e1 {

    class a implements c<List<Surface>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f2290a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c.a f2291b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ScheduledFuture f2292c;

        a(boolean z10, c.a aVar, ScheduledFuture scheduledFuture) {
            this.f2290a = z10;
            this.f2291b = aVar;
            this.f2292c = scheduledFuture;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable List<Surface> list) {
            ArrayList arrayList = new ArrayList(list);
            if (this.f2290a) {
                arrayList.removeAll(Collections.singleton((Object) null));
            }
            this.f2291b.c(arrayList);
            this.f2292c.cancel(true);
        }

        public void onFailure(@NonNull Throwable th2) {
            this.f2291b.c(Collections.unmodifiableList(Collections.emptyList()));
            this.f2292c.cancel(true);
        }
    }

    public static void e(@NonNull List<z0> list) {
        for (z0 d10 : list) {
            d10.d();
        }
    }

    public static void f(@NonNull List<z0> list) throws z0.a {
        if (!list.isEmpty()) {
            int i10 = 0;
            do {
                try {
                    list.get(i10).j();
                    i10++;
                } catch (z0.a e10) {
                    for (int i11 = i10 - 1; i11 >= 0; i11--) {
                        list.get(i11).d();
                    }
                    throw e10;
                }
            } while (i10 < list.size());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void g(ListenableFuture listenableFuture, c.a aVar, long j10) {
        if (!listenableFuture.isDone()) {
            aVar.f(new TimeoutException("Cannot complete surfaceList within " + j10));
            listenableFuture.cancel(true);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object j(List list, ScheduledExecutorService scheduledExecutorService, Executor executor, long j10, boolean z10, c.a aVar) throws Exception {
        ListenableFuture n10 = f.n(list);
        ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new c1(executor, n10, aVar, j10), j10, TimeUnit.MILLISECONDS);
        aVar.a(new d1(n10), executor);
        f.b(n10, new a(z10, aVar, schedule), executor);
        return "surfaceList";
    }

    @NonNull
    public static ListenableFuture<List<Surface>> k(@NonNull Collection<z0> collection, boolean z10, long j10, @NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        for (z0 h10 : collection) {
            arrayList.add(f.j(h10.h()));
        }
        return androidx.concurrent.futures.c.a(new b1(arrayList, scheduledExecutorService, executor, j10, z10));
    }
}
