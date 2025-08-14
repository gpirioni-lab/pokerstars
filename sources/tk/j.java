package tk;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class j<E> extends f<E> implements Serializable {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final a f40051b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final j f40052c = new j(d.f40024m.e());
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<E, ?> f40053a;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public j(@NotNull d<E, ?> dVar) {
        this.f40053a = dVar;
    }

    private final Object writeReplace() {
        if (this.f40053a.E()) {
            return new h(this, 1);
        }
        throw new NotSerializableException("The set cannot be serialized while it is being built.");
    }

    public boolean add(E e10) {
        return this.f40053a.i(e10) >= 0;
    }

    public boolean addAll(@NotNull Collection<? extends E> collection) {
        this.f40053a.l();
        return super.addAll(collection);
    }

    public int b() {
        return this.f40053a.size();
    }

    @NotNull
    public final Set<E> c() {
        this.f40053a.k();
        if (size() > 0) {
            return this;
        }
        return f40052c;
    }

    public void clear() {
        this.f40053a.clear();
    }

    public boolean contains(Object obj) {
        return this.f40053a.containsKey(obj);
    }

    public boolean isEmpty() {
        return this.f40053a.isEmpty();
    }

    @NotNull
    public Iterator<E> iterator() {
        return this.f40053a.F();
    }

    public boolean remove(Object obj) {
        return this.f40053a.M(obj) >= 0;
    }

    public boolean removeAll(@NotNull Collection<? extends Object> collection) {
        this.f40053a.l();
        return super.removeAll(collection);
    }

    public boolean retainAll(@NotNull Collection<? extends Object> collection) {
        this.f40053a.l();
        return super.retainAll(collection);
    }

    public j() {
        this(new d());
    }

    public j(int i10) {
        this(new d(i10));
    }
}
