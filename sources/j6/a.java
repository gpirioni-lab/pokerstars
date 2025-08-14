package j6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import r5.d;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final List<C0155a<?>> f11800a = new ArrayList();

    /* renamed from: j6.a$a  reason: collision with other inner class name */
    private static final class C0155a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f11801a;

        /* renamed from: b  reason: collision with root package name */
        final d<T> f11802b;

        C0155a(@NonNull Class<T> cls, @NonNull d<T> dVar) {
            this.f11801a = cls;
            this.f11802b = dVar;
        }

        /* access modifiers changed from: package-private */
        public boolean a(@NonNull Class<?> cls) {
            return this.f11801a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(@NonNull Class<T> cls, @NonNull d<T> dVar) {
        this.f11800a.add(new C0155a(cls, dVar));
    }

    @Nullable
    public synchronized <T> d<T> b(@NonNull Class<T> cls) {
        for (C0155a next : this.f11800a) {
            if (next.a(cls)) {
                return next.f11802b;
            }
        }
        return null;
    }
}
