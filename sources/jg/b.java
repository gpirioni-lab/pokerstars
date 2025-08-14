package jg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Objects;

public class b {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private a f39008a;

    class a extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f39009a;

        a(List list) {
            this.f39009a = list;
        }

        @Nullable
        public List<tg.b> a(@NonNull ug.b bVar) {
            return this.f39009a;
        }
    }

    public b(@NonNull List<tg.b> list) {
        Objects.requireNonNull(list);
        this.f39008a = new a(list);
    }

    @NonNull
    public List<tg.b> a(@NonNull ug.b bVar) {
        return this.f39008a.a(bVar);
    }
}
