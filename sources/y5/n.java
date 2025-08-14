package y5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;
import n6.j;
import r5.f;
import r5.h;
import s5.d;

public interface n<Model, Data> {

    public static class a<Data> {

        /* renamed from: a  reason: collision with root package name */
        public final f f16297a;

        /* renamed from: b  reason: collision with root package name */
        public final List<f> f16298b;

        /* renamed from: c  reason: collision with root package name */
        public final d<Data> f16299c;

        public a(@NonNull f fVar, @NonNull d<Data> dVar) {
            this(fVar, Collections.emptyList(), dVar);
        }

        public a(@NonNull f fVar, @NonNull List<f> list, @NonNull d<Data> dVar) {
            this.f16297a = (f) j.d(fVar);
            this.f16298b = (List) j.d(list);
            this.f16299c = (d) j.d(dVar);
        }
    }

    boolean a(@NonNull Model model);

    @Nullable
    a<Data> b(@NonNull Model model, int i10, int i11, @NonNull h hVar);
}
