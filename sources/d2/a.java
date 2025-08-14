package d2;

import d2.d;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0018\b\u0002\u0010$\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\f0 \u0012\b\b\u0002\u0010(\u001a\u00020\u001a¢\u0006\u0004\b)\u0010*J\u000f\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0004J&\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\f0\u000bH\u0016J,\u0010\u000f\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\u00020\u00022\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J)\u0010\u0015\u001a\u00020\u00022\u001a\u0010\u0014\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012\"\u0006\u0012\u0002\b\u00030\u0013¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u0017\u0010\nJ\u0006\u0010\u0018\u001a\u00020\u0002J\u0013\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016R*\u0010$\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\f0 8\u0000X\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010&¨\u0006+"}, d2 = {"Ld2/a;", "Ld2/d;", "", "e", "()V", "g", "T", "Ld2/d$a;", "key", "b", "(Ld2/d$a;)Ljava/lang/Object;", "", "", "a", "value", "j", "(Ld2/d$a;Ljava/lang/Object;)V", "k", "", "Ld2/d$b;", "pairs", "h", "([Ld2/d$b;)V", "i", "f", "other", "", "equals", "", "hashCode", "", "toString", "", "Ljava/util/Map;", "getPreferencesMap$datastore_preferences_core", "()Ljava/util/Map;", "preferencesMap", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "frozen", "startFrozen", "<init>", "(Ljava/util/Map;Z)V", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1})
public final class a extends d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<d.a<?>, Object> f10840a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f10841b;

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n"}, d2 = {"", "Ld2/d$a;", "", "entry", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    /* renamed from: d2.a$a  reason: collision with other inner class name */
    static final class C0137a extends t implements Function1<Map.Entry<d.a<?>, Object>, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0137a f10842l = new C0137a();

        C0137a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull Map.Entry<d.a<?>, Object> entry) {
            return "  " + entry.getKey().a() + " = " + entry.getValue();
        }
    }

    public a() {
        this((Map) null, false, 3, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Map map, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : map, (i10 & 2) != 0 ? true : z10);
    }

    @NotNull
    public Map<d.a<?>, Object> a() {
        return Collections.unmodifiableMap(this.f10840a);
    }

    public <T> T b(@NotNull d.a<T> aVar) {
        return this.f10840a.get(aVar);
    }

    public final void e() {
        if (!(!this.f10841b.get())) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.".toString());
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return Intrinsics.a(this.f10840a, ((a) obj).f10840a);
        }
        return false;
    }

    public final void f() {
        e();
        this.f10840a.clear();
    }

    public final void g() {
        this.f10841b.set(true);
    }

    public final void h(@NotNull d.b<?>... bVarArr) {
        e();
        for (d.b<?> bVar : bVarArr) {
            k(bVar.a(), bVar.b());
        }
    }

    public int hashCode() {
        return this.f10840a.hashCode();
    }

    public final <T> T i(@NotNull d.a<T> aVar) {
        e();
        return this.f10840a.remove(aVar);
    }

    public final <T> void j(@NotNull d.a<T> aVar, T t10) {
        k(aVar, t10);
    }

    public final void k(@NotNull d.a<?> aVar, Object obj) {
        e();
        if (obj == null) {
            i(aVar);
        } else if (obj instanceof Set) {
            this.f10840a.put(aVar, Collections.unmodifiableSet(z.X0((Iterable) obj)));
        } else {
            this.f10840a.put(aVar, obj);
        }
    }

    @NotNull
    public String toString() {
        return z.r0(this.f10840a.entrySet(), ",\n", "{\n", "\n}", 0, (CharSequence) null, C0137a.f10842l, 24, (Object) null);
    }

    public a(@NotNull Map<d.a<?>, Object> map, boolean z10) {
        this.f10840a = map;
        this.f10841b = new AtomicBoolean(z10);
    }
}
