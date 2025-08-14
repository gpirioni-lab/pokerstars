package j6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import r5.k;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private final List<a<?>> f11814a = new ArrayList();

    private static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f11815a;

        /* renamed from: b  reason: collision with root package name */
        final k<T> f11816b;

        a(@NonNull Class<T> cls, @NonNull k<T> kVar) {
            this.f11815a = cls;
            this.f11816b = kVar;
        }

        /* access modifiers changed from: package-private */
        public boolean a(@NonNull Class<?> cls) {
            return this.f11815a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(@NonNull Class<Z> cls, @NonNull k<Z> kVar) {
        this.f11814a.add(new a(cls, kVar));
    }

    @Nullable
    public synchronized <Z> k<Z> b(@NonNull Class<Z> cls) {
        int size = this.f11814a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = this.f11814a.get(i10);
            if (aVar.a(cls)) {
                return aVar.f11816b;
            }
        }
        return null;
    }
}
