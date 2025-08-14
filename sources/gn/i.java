package gn;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class i extends c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final i f41738a = new i();

    public static final class a implements Iterator, dl.a {
        a() {
        }

        @NotNull
        /* renamed from: b */
        public Void next() {
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            return false;
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private i() {
        super((DefaultConstructorMarker) null);
    }

    public int b() {
        return 0;
    }

    /* renamed from: d */
    public Void get(int i10) {
        return null;
    }

    /* renamed from: e */
    public void c(int i10, @NotNull Void voidR) {
        throw new IllegalStateException();
    }

    @NotNull
    public Iterator iterator() {
        return new a();
    }
}
