package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public class n extends AbstractList<String> implements RandomAccess, o {

    /* renamed from: b  reason: collision with root package name */
    public static final o f42736b = new n().getUnmodifiableView();

    /* renamed from: a  reason: collision with root package name */
    private final List<Object> f42737a;

    public n() {
        this.f42737a = new ArrayList();
    }

    private static d c(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj instanceof String) {
            return d.g((String) obj);
        }
        return d.e((byte[]) obj);
    }

    private static String d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof d) {
            return ((d) obj).w();
        }
        return j.b((byte[]) obj);
    }

    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    /* renamed from: b */
    public void add(int i10, String str) {
        this.f42737a.add(i10, str);
        this.modCount++;
    }

    public void clear() {
        this.f42737a.clear();
        this.modCount++;
    }

    /* renamed from: e */
    public String remove(int i10) {
        Object remove = this.f42737a.remove(i10);
        this.modCount++;
        return d(remove);
    }

    /* renamed from: f */
    public String set(int i10, String str) {
        return d(this.f42737a.set(i10, str));
    }

    public d getByteString(int i10) {
        Object obj = this.f42737a.get(i10);
        d c10 = c(obj);
        if (c10 != obj) {
            this.f42737a.set(i10, c10);
        }
        return c10;
    }

    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.f42737a);
    }

    public o getUnmodifiableView() {
        return new x(this);
    }

    public void m(d dVar) {
        this.f42737a.add(dVar);
        this.modCount++;
    }

    public int size() {
        return this.f42737a.size();
    }

    public boolean addAll(int i10, Collection<? extends String> collection) {
        if (collection instanceof o) {
            collection = ((o) collection).getUnderlyingElements();
        }
        boolean addAll = this.f42737a.addAll(i10, collection);
        this.modCount++;
        return addAll;
    }

    public String get(int i10) {
        Object obj = this.f42737a.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String w10 = dVar.w();
            if (dVar.l()) {
                this.f42737a.set(i10, w10);
            }
            return w10;
        }
        byte[] bArr = (byte[]) obj;
        String b10 = j.b(bArr);
        if (j.a(bArr)) {
            this.f42737a.set(i10, b10);
        }
        return b10;
    }

    public n(o oVar) {
        this.f42737a = new ArrayList(oVar.size());
        addAll(oVar);
    }
}
