package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.h;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public final class c<T> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Executor f6345a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f6346b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final h.f<T> f6347c;

    public static final class a<T> {

        /* renamed from: d  reason: collision with root package name */
        private static final Object f6348d = new Object();

        /* renamed from: e  reason: collision with root package name */
        private static Executor f6349e;
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Executor f6350a;

        /* renamed from: b  reason: collision with root package name */
        private Executor f6351b;

        /* renamed from: c  reason: collision with root package name */
        private final h.f<T> f6352c;

        public a(@NonNull h.f<T> fVar) {
            this.f6352c = fVar;
        }

        @NonNull
        public c<T> a() {
            if (this.f6351b == null) {
                synchronized (f6348d) {
                    if (f6349e == null) {
                        f6349e = Executors.newFixedThreadPool(2);
                    }
                }
                this.f6351b = f6349e;
            }
            return new c<>(this.f6350a, this.f6351b, this.f6352c);
        }
    }

    c(@Nullable Executor executor, @NonNull Executor executor2, @NonNull h.f<T> fVar) {
        this.f6345a = executor;
        this.f6346b = executor2;
        this.f6347c = fVar;
    }

    @NonNull
    public Executor a() {
        return this.f6346b;
    }

    @NonNull
    public h.f<T> b() {
        return this.f6347c;
    }

    @Nullable
    public Executor c() {
        return this.f6345a;
    }
}
