package q0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.s2;
import java.util.ArrayList;
import java.util.List;
import p0.l;
import p0.p;

@RequiresApi
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final p f13748a = ((p) l.a(p.class));

    @NonNull
    public List<s2> a(@NonNull String str, int i10) {
        p pVar = this.f13748a;
        if (pVar == null) {
            return new ArrayList();
        }
        return pVar.d(str, i10);
    }
}
