package z0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import z0.c;

public class a<T> implements c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f16346a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayDeque<T> f16347b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f16348c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    final c.a<T> f16349d;

    public a(int i10) {
        this(i10, (c.a) null);
    }

    @NonNull
    public T a() {
        T removeLast;
        synchronized (this.f16348c) {
            removeLast = this.f16347b.removeLast();
        }
        return removeLast;
    }

    public void b(@NonNull T t10) {
        Object obj;
        synchronized (this.f16348c) {
            if (this.f16347b.size() >= this.f16346a) {
                obj = a();
            } else {
                obj = null;
            }
            this.f16347b.addFirst(t10);
        }
        c.a<T> aVar = this.f16349d;
        if (aVar != null && obj != null) {
            aVar.a(obj);
        }
    }

    public boolean isEmpty() {
        boolean isEmpty;
        synchronized (this.f16348c) {
            isEmpty = this.f16347b.isEmpty();
        }
        return isEmpty;
    }

    public a(int i10, @Nullable c.a<T> aVar) {
        this.f16348c = new Object();
        this.f16346a = i10;
        this.f16347b = new ArrayDeque<>(i10);
        this.f16349d = aVar;
    }
}
