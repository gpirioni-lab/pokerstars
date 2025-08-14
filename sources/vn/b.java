package vn;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function1;
import ln.o;
import ln.p;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

public final class b {

    static final class a<TResult> implements OnCompleteListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o<T> f46684a;

        a(o<? super T> oVar) {
            this.f46684a = oVar;
        }

        public final void onComplete(@NotNull Task<T> task) {
            Exception exception = task.getException();
            if (exception != null) {
                o<T> oVar = this.f46684a;
                t.a aVar = t.f39789b;
                oVar.resumeWith(t.b(u.a(exception)));
            } else if (task.isCanceled()) {
                o.a.a(this.f46684a, (Throwable) null, 1, (Object) null);
            } else {
                o<T> oVar2 = this.f46684a;
                t.a aVar2 = t.f39789b;
                oVar2.resumeWith(t.b(task.getResult()));
            }
        }
    }

    /* renamed from: vn.b$b  reason: collision with other inner class name */
    static final class C0870b extends kotlin.jvm.internal.t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ CancellationTokenSource f46685l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0870b(CancellationTokenSource cancellationTokenSource) {
            super(1);
            this.f46685l = cancellationTokenSource;
        }

        public final void b(Throwable th2) {
            this.f46685l.cancel();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    public static final <T> Object a(@NotNull Task<T> task, @NotNull d<? super T> dVar) {
        return b(task, (CancellationTokenSource) null, dVar);
    }

    private static final <T> Object b(Task<T> task, CancellationTokenSource cancellationTokenSource, d<? super T> dVar) {
        if (task.isComplete()) {
            Exception exception = task.getException();
            if (exception != null) {
                throw exception;
            } else if (!task.isCanceled()) {
                return task.getResult();
            } else {
                throw new CancellationException("Task " + task + " was cancelled normally.");
            }
        } else {
            p pVar = new p(c.d(dVar), 1);
            pVar.C();
            task.addOnCompleteListener((Executor) a.f46683a, (OnCompleteListener<T>) new a(pVar));
            if (cancellationTokenSource != null) {
                pVar.e(new C0870b(cancellationTokenSource));
            }
            Object z10 = pVar.z();
            if (z10 == d.f()) {
                h.c(dVar);
            }
            return z10;
        }
    }
}
