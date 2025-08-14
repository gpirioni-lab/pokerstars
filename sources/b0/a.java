package b0;

import android.content.Context;
import android.content.Intent;
import org.jetbrains.annotations.NotNull;

public abstract class a<I, O> {

    /* renamed from: b0.a$a  reason: collision with other inner class name */
    public static final class C0117a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final T f7744a;

        public C0117a(T t10) {
            this.f7744a = t10;
        }

        public final T a() {
            return this.f7744a;
        }
    }

    @NotNull
    public abstract Intent createIntent(@NotNull Context context, I i10);

    public C0117a<O> getSynchronousResult(@NotNull Context context, I i10) {
        return null;
    }

    public abstract O parseResult(int i10, Intent intent);
}
