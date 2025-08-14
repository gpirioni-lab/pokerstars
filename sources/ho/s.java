package ho;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import ko.x;
import no.a;
import no.b;

class s implements a {

    /* renamed from: a  reason: collision with root package name */
    private final char f41932a;

    /* renamed from: b  reason: collision with root package name */
    private int f41933b = 0;

    /* renamed from: c  reason: collision with root package name */
    private LinkedList<a> f41934c = new LinkedList<>();

    s(char c10) {
        this.f41932a = c10;
    }

    private a g(int i10) {
        Iterator<a> it = this.f41934c.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.c() <= i10) {
                return next;
            }
        }
        return this.f41934c.getFirst();
    }

    public int a(b bVar, b bVar2) {
        return g(bVar.length()).a(bVar, bVar2);
    }

    public char b() {
        return this.f41932a;
    }

    public int c() {
        return this.f41933b;
    }

    public char d() {
        return this.f41932a;
    }

    public void e(x xVar, x xVar2, int i10) {
        g(i10).e(xVar, xVar2, i10);
    }

    /* access modifiers changed from: package-private */
    public void f(a aVar) {
        boolean z10;
        int c10;
        int c11 = aVar.c();
        ListIterator<a> listIterator = this.f41934c.listIterator();
        do {
            if (listIterator.hasNext()) {
                c10 = listIterator.next().c();
                if (c11 > c10) {
                    listIterator.previous();
                    listIterator.add(aVar);
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            if (!z10) {
                this.f41934c.add(aVar);
                this.f41933b = c11;
                return;
            }
            return;
        } while (c11 != c10);
        throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.f41932a + "' and minimum length " + c11);
    }
}
