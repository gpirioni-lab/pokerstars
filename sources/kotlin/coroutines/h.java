package kotlin.coroutines;

import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.t;

public final class h<T> implements d<T>, e {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final a f39115b = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater<h<?>, Object> f39116c = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "result");
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<T> f39117a;
    private volatile Object result;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public h(@NotNull d<? super T> dVar, Object obj) {
        this.f39117a = dVar;
        this.result = obj;
    }

    public final Object a() {
        Object obj = this.result;
        vk.a aVar = vk.a.UNDECIDED;
        if (obj == aVar) {
            if (b.a(f39116c, this, aVar, d.f())) {
                return d.f();
            }
            obj = this.result;
        }
        if (obj == vk.a.RESUMED) {
            return d.f();
        }
        if (!(obj instanceof t.b)) {
            return obj;
        }
        throw ((t.b) obj).f39791a;
    }

    public e getCallerFrame() {
        d<T> dVar = this.f39117a;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    @NotNull
    public CoroutineContext getContext() {
        return this.f39117a.getContext();
    }

    public void resumeWith(@NotNull Object obj) {
        while (true) {
            Object obj2 = this.result;
            vk.a aVar = vk.a.UNDECIDED;
            if (obj2 == aVar) {
                if (b.a(f39116c, this, aVar, obj)) {
                    return;
                }
            } else if (obj2 != d.f()) {
                throw new IllegalStateException("Already resumed");
            } else if (b.a(f39116c, this, d.f(), vk.a.RESUMED)) {
                this.f39117a.resumeWith(obj);
                return;
            }
        }
    }

    @NotNull
    public String toString() {
        return "SafeContinuation for " + this.f39117a;
    }

    public h(@NotNull d<? super T> dVar) {
        this(dVar, vk.a.UNDECIDED);
    }
}
