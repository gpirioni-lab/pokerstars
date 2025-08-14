package b1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.w0;
import com.google.auto.value.AutoValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@RequiresApi
@AutoValue
public abstract class z0 {

    /* renamed from: a  reason: collision with root package name */
    static final z0 f7980a = c(0, a.INACTIVE);

    /* renamed from: b  reason: collision with root package name */
    static final Set<Integer> f7981b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Integer[]{0, -1})));

    /* renamed from: c  reason: collision with root package name */
    static final d2<z0> f7982c = w0.g(c(0, a.ACTIVE));

    enum a {
        ACTIVE,
        INACTIVE
    }

    z0() {
    }

    @NonNull
    static z0 c(int i10, @NonNull a aVar) {
        return new l(i10, aVar);
    }

    public abstract int a();

    @NonNull
    public abstract a b();
}
