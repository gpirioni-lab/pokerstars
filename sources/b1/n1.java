package b1;

import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import b1.m;
import com.google.auto.value.AutoValue;
import java.util.Arrays;

@RequiresApi
@AutoValue
public abstract class n1 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public static final Range<Integer> f7879a = new Range<>(0, Integer.MAX_VALUE);
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public static final Range<Integer> f7880b = new Range<>(0, Integer.MAX_VALUE);
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public static final w f7881c;

    @AutoValue.Builder
    public static abstract class a {
        a() {
        }

        @NonNull
        public abstract n1 a();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract a b(int i10);

        @NonNull
        public abstract a c(@NonNull Range<Integer> range);

        @NonNull
        public abstract a d(@NonNull Range<Integer> range);

        @NonNull
        public abstract a e(@NonNull w wVar);
    }

    static {
        v vVar = v.f7959c;
        f7881c = w.e(Arrays.asList(new v[]{vVar, v.f7958b, v.f7957a}), n.a(vVar));
    }

    n1() {
    }

    @NonNull
    public static a a() {
        return new m.b().e(f7881c).d(f7879a).c(f7880b).b(-1);
    }

    /* access modifiers changed from: package-private */
    public abstract int b();

    @NonNull
    public abstract Range<Integer> c();

    @NonNull
    public abstract Range<Integer> d();

    @NonNull
    public abstract w e();

    @NonNull
    public abstract a f();
}
