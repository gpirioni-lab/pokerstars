package n4;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import x4.l;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final List<u> f12658a = new ArrayList();

    /* access modifiers changed from: package-private */
    public void a(u uVar) {
        this.f12658a.add(uVar);
    }

    public void b(Path path) {
        for (int size = this.f12658a.size() - 1; size >= 0; size--) {
            l.b(path, this.f12658a.get(size));
        }
    }
}
