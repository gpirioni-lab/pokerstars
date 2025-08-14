package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public class q1 extends AbstractList<String> implements g0, RandomAccess {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final g0 f5157a;

    class a implements ListIterator<String> {

        /* renamed from: a  reason: collision with root package name */
        ListIterator<String> f5158a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5159b;

        a(int i10) {
            this.f5159b = i10;
            this.f5158a = q1.this.f5157a.listIterator(i10);
        }

        /* renamed from: a */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        public String next() {
            return this.f5158a.next();
        }

        /* renamed from: c */
        public String previous() {
            return this.f5158a.previous();
        }

        /* renamed from: d */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        public boolean hasNext() {
            return this.f5158a.hasNext();
        }

        public boolean hasPrevious() {
            return this.f5158a.hasPrevious();
        }

        public int nextIndex() {
            return this.f5158a.nextIndex();
        }

        public int previousIndex() {
            return this.f5158a.previousIndex();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    class b implements Iterator<String> {

        /* renamed from: a  reason: collision with root package name */
        Iterator<String> f5161a;

        b() {
            this.f5161a = q1.this.f5157a.iterator();
        }

        /* renamed from: a */
        public String next() {
            return this.f5161a.next();
        }

        public boolean hasNext() {
            return this.f5161a.hasNext();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public q1(g0 g0Var) {
        this.f5157a = g0Var;
    }

    public void A(h hVar) {
        throw new UnsupportedOperationException();
    }

    public Object getRaw(int i10) {
        return this.f5157a.getRaw(i10);
    }

    public List<?> getUnderlyingElements() {
        return this.f5157a.getUnderlyingElements();
    }

    public g0 getUnmodifiableView() {
        return this;
    }

    public Iterator<String> iterator() {
        return new b();
    }

    public ListIterator<String> listIterator(int i10) {
        return new a(i10);
    }

    public int size() {
        return this.f5157a.size();
    }

    public String get(int i10) {
        return (String) this.f5157a.get(i10);
    }
}
