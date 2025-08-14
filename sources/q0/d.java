package q0;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;
import p0.l;
import p0.n;

@RequiresApi
public class d {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f13747a;

    public d(@NonNull String str) {
        this.f13747a = str;
    }

    @NonNull
    public List<Size> a(int i10) {
        n nVar = (n) l.a(n.class);
        if (nVar == null) {
            return new ArrayList();
        }
        return nVar.b(this.f13747a, i10);
    }
}
