package dn;

import java.util.ArrayList;

public final class a extends ArrayList<m> implements l {
    public a(int i10) {
        super(i10);
    }

    public /* bridge */ boolean b(m mVar) {
        return super.contains(mVar);
    }

    public /* bridge */ int c() {
        return super.size();
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        return b((m) obj);
    }

    public /* bridge */ int e(m mVar) {
        return super.indexOf(mVar);
    }

    public /* bridge */ int f(m mVar) {
        return super.lastIndexOf(mVar);
    }

    public /* bridge */ boolean h(m mVar) {
        return super.remove(mVar);
    }

    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof m)) {
            return -1;
        }
        return e((m) obj);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof m)) {
            return -1;
        }
        return f((m) obj);
    }

    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        return h((m) obj);
    }

    public final /* bridge */ int size() {
        return c();
    }
}
