package qg;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import ig.c;
import ig.f;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import ug.b;

public class r {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, q> f39558a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<q, String> f39559b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, List<q>> f39560c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final HashMap<String, List<q>> f39561d = new HashMap<>();

    /* renamed from: e  reason: collision with root package name */
    private final HashMap<String, List<q>> f39562e = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    final c0 f39563f = new c0();

    private void c(Map<String, List<q>> map, List<String> list, q qVar) {
        for (String next : list) {
            List list2 = map.get(next);
            if (list2 == null) {
                list2 = new LinkedList();
                map.put(next, list2);
            }
            list2.add(qVar);
        }
    }

    private void e(Map<String, List<q>> map, List<String> list, q qVar) {
        for (String str : list) {
            List list2 = map.get(str);
            if (list2 != null) {
                list2.remove(qVar);
            }
        }
    }

    public synchronized void a(@NonNull q qVar, @NonNull String str) {
        q qVar2 = this.f39558a.get(str);
        if (qVar2 != null) {
            if (!qVar.getClass().equals(qVar2.getClass())) {
                f(str);
            } else {
                return;
            }
        }
        this.f39558a.put(str, qVar);
        this.f39559b.put(qVar, str);
        c(this.f39560c, qVar.a(), qVar);
        c(this.f39561d, qVar.f(), qVar);
        c(this.f39562e, qVar.b(), qVar);
    }

    public synchronized boolean b(@NonNull b bVar) {
        boolean z10;
        LinkedList<q> linkedList = new LinkedList<>();
        List list = this.f39562e.get(bVar.b());
        if (list != null) {
            linkedList.addAll(list);
        }
        List list2 = this.f39562e.get(StyleConstants.SpecialSymbols.WILD_CARD);
        if (list2 != null) {
            linkedList.addAll(list2);
        }
        z10 = false;
        int i10 = 0;
        for (q qVar : linkedList) {
            Map<String, Object> d10 = qVar.d(bVar, bVar.getState().a(this.f39559b.get(qVar)));
            if (d10 != null && !bVar.a(d10)) {
                i10++;
            }
        }
        if (i10 == 0) {
            z10 = true;
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public synchronized List<tg.b> d(@NonNull b bVar) {
        LinkedList linkedList;
        linkedList = new LinkedList();
        LinkedList<q> linkedList2 = new LinkedList<>();
        List list = this.f39561d.get(bVar.b());
        if (list != null) {
            linkedList2.addAll(list);
        }
        List list2 = this.f39561d.get(StyleConstants.SpecialSymbols.WILD_CARD);
        if (list2 != null) {
            linkedList2.addAll(list2);
        }
        for (q qVar : linkedList2) {
            List<tg.b> c10 = qVar.c(bVar, bVar.getState().a(this.f39559b.get(qVar)));
            if (c10 != null) {
                linkedList.addAll(c10);
            }
        }
        return linkedList;
    }

    public synchronized boolean f(@NonNull String str) {
        q remove = this.f39558a.remove(str);
        if (remove == null) {
            return false;
        }
        this.f39559b.remove(remove);
        this.f39563f.e(str);
        e(this.f39560c, remove.a(), remove);
        e(this.f39561d, remove.f(), remove);
        e(this.f39562e, remove.b(), remove);
        return true;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public synchronized d0 g(@NonNull f fVar) {
        if (fVar instanceof c) {
            c cVar = (c) fVar;
            LinkedList<q> linkedList = new LinkedList<>();
            List list = this.f39560c.get(cVar.h());
            if (list != null) {
                linkedList.addAll(list);
            }
            List list2 = this.f39560c.get(StyleConstants.SpecialSymbols.WILD_CARD);
            if (list2 != null) {
                linkedList.addAll(list2);
            }
            for (q qVar : linkedList) {
                String str = this.f39559b.get(qVar);
                p pVar = new p(cVar, this.f39563f.c(str), qVar);
                this.f39563f.d(str, pVar);
                pVar.a();
            }
        }
        return this.f39563f.b();
    }
}
