package o4;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import s4.n;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private final List<a<n, Path>> f13198a;

    /* renamed from: b  reason: collision with root package name */
    private final List<a<Integer, Integer>> f13199b;

    /* renamed from: c  reason: collision with root package name */
    private final List<s4.h> f13200c;

    public h(List<s4.h> list) {
        this.f13200c = list;
        this.f13198a = new ArrayList(list.size());
        this.f13199b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f13198a.add(list.get(i10).b().a());
            this.f13199b.add(list.get(i10).c().a());
        }
    }

    public List<a<n, Path>> a() {
        return this.f13198a;
    }

    public List<s4.h> b() {
        return this.f13200c;
    }

    public List<a<Integer, Integer>> c() {
        return this.f13199b;
    }
}
