package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public class f0 extends c<String> implements g0, RandomAccess {

    /* renamed from: c  reason: collision with root package name */
    private static final f0 f5030c;

    /* renamed from: d  reason: collision with root package name */
    public static final g0 f5031d;

    /* renamed from: b  reason: collision with root package name */
    private final List<Object> f5032b;

    static {
        f0 f0Var = new f0();
        f5030c = f0Var;
        f0Var.makeImmutable();
        f5031d = f0Var;
    }

    public f0() {
        this(10);
    }

    private static String d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof h) {
            return ((h) obj).x();
        }
        return a0.j((byte[]) obj);
    }

    public void A(h hVar) {
        b();
        this.f5032b.add(hVar);
        this.modCount++;
    }

    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    /* renamed from: c */
    public void add(int i10, String str) {
        b();
        this.f5032b.add(i10, str);
        this.modCount++;
    }

    public void clear() {
        b();
        this.f5032b.clear();
        this.modCount++;
    }

    /* renamed from: e */
    public f0 mutableCopyWithCapacity(int i10) {
        if (i10 >= size()) {
            ArrayList arrayList = new ArrayList(i10);
            arrayList.addAll(this.f5032b);
            return new f0((ArrayList<Object>) arrayList);
        }
        throw new IllegalArgumentException();
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* renamed from: f */
    public String remove(int i10) {
        b();
        Object remove = this.f5032b.remove(i10);
        this.modCount++;
        return d(remove);
    }

    /* renamed from: g */
    public String set(int i10, String str) {
        b();
        return d(this.f5032b.set(i10, str));
    }

    public Object getRaw(int i10) {
        return this.f5032b.get(i10);
    }

    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.f5032b);
    }

    public g0 getUnmodifiableView() {
        if (isModifiable()) {
            return new q1(this);
        }
        return this;
    }

    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    public int size() {
        return this.f5032b.size();
    }

    public f0(int i10) {
        this((ArrayList<Object>) new ArrayList(i10));
    }

    public boolean addAll(int i10, Collection<? extends String> collection) {
        b();
        if (collection instanceof g0) {
            collection = ((g0) collection).getUnderlyingElements();
        }
        boolean addAll = this.f5032b.addAll(i10, collection);
        this.modCount++;
        return addAll;
    }

    public String get(int i10) {
        Object obj = this.f5032b.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            String x10 = hVar.x();
            if (hVar.k()) {
                this.f5032b.set(i10, x10);
            }
            return x10;
        }
        byte[] bArr = (byte[]) obj;
        String j10 = a0.j(bArr);
        if (a0.g(bArr)) {
            this.f5032b.set(i10, j10);
        }
        return j10;
    }

    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    private f0(ArrayList<Object> arrayList) {
        this.f5032b = arrayList;
    }
}
