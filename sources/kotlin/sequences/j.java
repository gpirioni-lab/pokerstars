package kotlin.sequences;

import dl.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.coroutines.jvm.internal.h;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

final class j<T> extends k<T> implements Iterator<T>, d<Unit>, a {

    /* renamed from: a  reason: collision with root package name */
    private int f43328a;

    /* renamed from: b  reason: collision with root package name */
    private T f43329b;

    /* renamed from: c  reason: collision with root package name */
    private Iterator<? extends T> f43330c;

    /* renamed from: d  reason: collision with root package name */
    private d<? super Unit> f43331d;

    private final Throwable j() {
        int i10 = this.f43328a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f43328a);
    }

    private final T k() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    public Object c(T t10, @NotNull d<? super Unit> dVar) {
        this.f43329b = t10;
        this.f43328a = 3;
        this.f43331d = dVar;
        Object f10 = d.f();
        if (f10 == d.f()) {
            h.c(dVar);
        }
        if (f10 == d.f()) {
            return f10;
        }
        return Unit.f39065a;
    }

    public Object d(@NotNull Iterator<? extends T> it, @NotNull d<? super Unit> dVar) {
        if (!it.hasNext()) {
            return Unit.f39065a;
        }
        this.f43330c = it;
        this.f43328a = 2;
        this.f43331d = dVar;
        Object f10 = d.f();
        if (f10 == d.f()) {
            h.c(dVar);
        }
        if (f10 == d.f()) {
            return f10;
        }
        return Unit.f39065a;
    }

    @NotNull
    public CoroutineContext getContext() {
        return g.f39114a;
    }

    public boolean hasNext() {
        while (true) {
            int i10 = this.f43328a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw j();
                } else if (this.f43330c.hasNext()) {
                    this.f43328a = 2;
                    return true;
                } else {
                    this.f43330c = null;
                }
            }
            this.f43328a = 5;
            d<? super Unit> dVar = this.f43331d;
            this.f43331d = null;
            t.a aVar = t.f39789b;
            dVar.resumeWith(t.b(Unit.f39065a));
        }
    }

    public final void l(d<? super Unit> dVar) {
        this.f43331d = dVar;
    }

    public T next() {
        int i10 = this.f43328a;
        if (i10 == 0 || i10 == 1) {
            return k();
        }
        if (i10 == 2) {
            this.f43328a = 1;
            return this.f43330c.next();
        } else if (i10 == 3) {
            this.f43328a = 0;
            T t10 = this.f43329b;
            this.f43329b = null;
            return t10;
        } else {
            throw j();
        }
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void resumeWith(@NotNull Object obj) {
        u.b(obj);
        this.f43328a = 4;
    }
}
