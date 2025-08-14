package o4;

import java.util.List;
import s4.d;
import y4.a;

public class e extends g<d> {

    /* renamed from: i  reason: collision with root package name */
    private final d f13197i;

    public e(List<a<d>> list) {
        super(list);
        int i10 = 0;
        d dVar = (d) list.get(0).f16220b;
        i10 = dVar != null ? dVar.e() : i10;
        this.f13197i = new d(new float[i10], new int[i10]);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: p */
    public d i(a<d> aVar, float f10) {
        this.f13197i.f((d) aVar.f16220b, (d) aVar.f16221c, f10);
        return this.f13197i;
    }
}
