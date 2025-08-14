package b1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi
public class n {

    /* renamed from: a  reason: collision with root package name */
    static final n f7875a = new e(v.f7963g, 0);

    @AutoValue
    static abstract class b extends n {
        b() {
            super();
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract v b();

        /* access modifiers changed from: package-private */
        public abstract int c();
    }

    @NonNull
    public static n a(@NonNull v vVar) {
        return new e(vVar, 1);
    }

    private n() {
    }
}
