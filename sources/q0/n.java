package q0;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.impl.t2;
import java.util.ArrayList;
import java.util.List;
import p0.l;
import p0.o;

@RequiresApi
public class n {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final o f13757a;

    public n() {
        this((o) l.a(o.class));
    }

    @NonNull
    public List<Size> a(@NonNull t2.b bVar, @NonNull List<Size> list) {
        Size b10;
        o oVar = this.f13757a;
        if (oVar == null || (b10 = oVar.b(bVar)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(b10);
        for (Size next : list) {
            if (!next.equals(b10)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @VisibleForTesting
    n(@Nullable o oVar) {
        this.f13757a = oVar;
    }
}
