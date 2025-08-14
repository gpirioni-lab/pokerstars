package b1;

import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import b1.c;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public static final Range<Integer> f7752a = new Range<>(0, Integer.MAX_VALUE);
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public static final Range<Integer> f7753b = new Range<>(0, Integer.MAX_VALUE);

    /* renamed from: c  reason: collision with root package name */
    public static final a f7754c = a().c(0).a();

    @AutoValue.Builder
    /* renamed from: b1.a$a  reason: collision with other inner class name */
    public static abstract class C0119a {
        C0119a() {
        }

        @NonNull
        public abstract a a();

        @NonNull
        public abstract C0119a b(@NonNull Range<Integer> range);

        @NonNull
        public abstract C0119a c(int i10);

        @NonNull
        public abstract C0119a d(@NonNull Range<Integer> range);

        @NonNull
        public abstract C0119a e(int i10);
    }

    a() {
    }

    @NonNull
    public static C0119a a() {
        return new c.b().f(-1).e(-1).c(-1).b(f7752a).d(f7753b);
    }

    @NonNull
    public abstract Range<Integer> b();

    public abstract int c();

    @NonNull
    public abstract Range<Integer> d();

    public abstract int e();

    public abstract int f();
}
