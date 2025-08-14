package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public class x extends AbstractList<String> implements RandomAccess, o {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final o f42780a;

    class a implements ListIterator<String> {

        /* renamed from: a  reason: collision with root package name */
        ListIterator<String> f42781a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f42782b;

        a(int i10) {
            this.f42782b = i10;
            this.f42781a = x.this.f42780a.listIterator(i10);
        }

        /* renamed from: a */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        public String next() {
            return this.f42781a.next();
        }

        /* renamed from: c */
        public String previous() {
            return this.f42781a.previous();
        }

        /* renamed from: d */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        public boolean hasNext() {
            return this.f42781a.hasNext();
        }

        public boolean hasPrevious() {
            return this.f42781a.hasPrevious();
        }

        public int nextIndex() {
            return this.f42781a.nextIndex();
        }

        public int previousIndex() {
            return this.f42781a.previousIndex();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    class b implements Iterator<String> {

        /* renamed from: a  reason: collision with root package name */
        Iterator<String> f42784a;

        b() {
            this.f42784a = x.this.f42780a.iterator();
        }

        /* renamed from: a */
        public String next() {
            return this.f42784a.next();
        }

        public boolean hasNext() {
            return this.f42784a.hasNext();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public x(o oVar) {
        this.f42780a = oVar;
    }

    public d getByteString(int i10) {
        return this.f42780a.getByteString(i10);
    }

    public List<?> getUnderlyingElements() {
        return this.f42780a.getUnderlyingElements();
    }

    public o getUnmodifiableView() {
        return this;
    }

    public Iterator<String> iterator() {
        return new b();
    }

    public ListIterator<String> listIterator(int i10) {
        return new a(i10);
    }

    public void m(d dVar) {
        throw new UnsupportedOperationException();
    }

    public int size() {
        return this.f42780a.size();
    }

    public String get(int i10) {
        return (String) this.f42780a.get(i10);
    }
}
