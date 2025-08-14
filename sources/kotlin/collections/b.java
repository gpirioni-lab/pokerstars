package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

public abstract class b<T> implements Iterator<T>, dl.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private w0 f39070a = w0.NotReady;

    /* renamed from: b  reason: collision with root package name */
    private T f39071b;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39072a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                kotlin.collections.w0[] r0 = kotlin.collections.w0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.collections.w0 r1 = kotlin.collections.w0.Done     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                kotlin.collections.w0 r1 = kotlin.collections.w0.Ready     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f39072a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.b.a.<clinit>():void");
        }
    }

    private final boolean e() {
        this.f39070a = w0.Failed;
        b();
        if (this.f39070a == w0.Ready) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public abstract void b();

    /* access modifiers changed from: protected */
    public final void c() {
        this.f39070a = w0.Done;
    }

    /* access modifiers changed from: protected */
    public final void d(T t10) {
        this.f39071b = t10;
        this.f39070a = w0.Ready;
    }

    public boolean hasNext() {
        boolean z10;
        w0 w0Var = this.f39070a;
        if (w0Var != w0.Failed) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i10 = a.f39072a[w0Var.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 != 2) {
                return e();
            }
            return true;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public T next() {
        if (hasNext()) {
            this.f39070a = w0.NotReady;
            return this.f39071b;
        }
        throw new NoSuchElementException();
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
