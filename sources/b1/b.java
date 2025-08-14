package b1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@RequiresApi
@AutoValue
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<Integer> f7761a = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Integer[]{2, 3})));

    b() {
    }

    @NonNull
    static b c(int i10, @Nullable Throwable th2) {
        return new d(i10, th2);
    }

    public abstract int a();

    @Nullable
    public abstract Throwable b();
}
