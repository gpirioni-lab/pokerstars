package o4;

import android.graphics.Path;
import androidx.annotation.Nullable;
import java.util.List;
import n4.s;
import s4.n;
import x4.k;
import y4.a;

public class m extends a<n, Path> {

    /* renamed from: i  reason: collision with root package name */
    private final n f13209i = new n();

    /* renamed from: j  reason: collision with root package name */
    private final Path f13210j = new Path();

    /* renamed from: k  reason: collision with root package name */
    private List<s> f13211k;

    public m(List<a<n>> list) {
        super(list);
    }

    /* renamed from: p */
    public Path i(a<n> aVar, float f10) {
        this.f13209i.c((n) aVar.f16220b, (n) aVar.f16221c, f10);
        n nVar = this.f13209i;
        List<s> list = this.f13211k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                nVar = this.f13211k.get(size).h(nVar);
            }
        }
        k.h(nVar, this.f13210j);
        return this.f13210j;
    }

    public void q(@Nullable List<s> list) {
        this.f13211k = list;
    }
}
