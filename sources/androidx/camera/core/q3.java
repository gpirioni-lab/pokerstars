package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import java.util.ArrayList;
import java.util.List;

@RequiresApi
public final class q3 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final x3 f2690a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final List<p3> f2691b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final List<o> f2692c;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private x3 f2693a;

        /* renamed from: b  reason: collision with root package name */
        private final List<p3> f2694b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private final List<o> f2695c = new ArrayList();

        @NonNull
        public a a(@NonNull p3 p3Var) {
            this.f2694b.add(p3Var);
            return this;
        }

        @NonNull
        public q3 b() {
            i.b(!this.f2694b.isEmpty(), "UseCase must not be empty.");
            return new q3(this.f2693a, this.f2694b, this.f2695c);
        }
    }

    q3(@Nullable x3 x3Var, @NonNull List<p3> list, @NonNull List<o> list2) {
        this.f2690a = x3Var;
        this.f2691b = list;
        this.f2692c = list2;
    }

    @NonNull
    public List<o> a() {
        return this.f2692c;
    }

    @NonNull
    public List<p3> b() {
        return this.f2691b;
    }

    @Nullable
    public x3 c() {
        return this.f2690a;
    }
}
