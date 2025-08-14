package b1;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi
public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    private final b f7944a;

    static abstract class a<T extends s, B> {

        /* renamed from: a  reason: collision with root package name */
        final b.a<?> f7945a;

        a(@NonNull b.a<?> aVar) {
            this.f7945a = aVar;
            aVar.a(0);
        }
    }

    static abstract class b {

        static abstract class a<B> {
            a() {
            }

            /* access modifiers changed from: package-private */
            @NonNull
            public abstract B a(long j10);
        }

        b() {
        }

        /* access modifiers changed from: package-private */
        public abstract long a();

        /* access modifiers changed from: package-private */
        @Nullable
        public abstract Location b();
    }

    s(@NonNull b bVar) {
        this.f7944a = bVar;
    }

    public long a() {
        return this.f7944a.a();
    }

    @Nullable
    public Location b() {
        return this.f7944a.b();
    }
}
