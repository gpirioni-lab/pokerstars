package b5;

import b5.c;
import b5.o;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00032\u00020\u0001:\u0002\u001a\u001bB1\b\u0002\u0012\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000e\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR$\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0018\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00138VX\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lb5/i;", "Lb5/o$c;", "Lb5/i$a;", "f", "Lb5/c;", "c", "Lb5/c;", "e", "()Lb5/c;", "adapterContext", "", "d", "Z", "unsafe", "", "", "Lb5/b;", "Ljava/util/Map;", "adaptersMap", "Lb5/o$d;", "getKey", "()Lb5/o$d;", "key", "customScalarAdapters", "<init>", "(Ljava/util/Map;Lb5/c;Z)V", "a", "b", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class i implements o.c {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final b f8095f = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final i f8096g = new a().c();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final i f8097h = new a().d(true).c();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final c f8098c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f8099d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final Map<String, b<?>> f8100e;

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tR$\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0015"}, d2 = {"Lb5/i$a;", "", "Lb5/i;", "customScalarAdapters", "b", "", "unsafe", "d", "c", "Lb5/c;", "adapterContext", "a", "", "", "Lb5/b;", "Ljava/util/Map;", "adaptersMap", "Lb5/c;", "Z", "<init>", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, b<?>> f8101a = new LinkedHashMap();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private c f8102b = new c.a().a();

        /* renamed from: c  reason: collision with root package name */
        private boolean f8103c;

        @NotNull
        public final a a(@NotNull c cVar) {
            this.f8102b = cVar;
            return this;
        }

        @NotNull
        public final a b(@NotNull i iVar) {
            this.f8101a.putAll(iVar.f8100e);
            return this;
        }

        @NotNull
        public final i c() {
            return new i(this.f8101a, this.f8102b, this.f8103c, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final a d(boolean z10) {
            this.f8103c = z10;
            return this;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u0012\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lb5/i$b;", "Lb5/o$d;", "Lb5/i;", "Empty", "Lb5/i;", "PassThrough", "getPassThrough$annotations", "()V", "<init>", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class b implements o.d<i> {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private i(Map<String, ? extends b<?>> map, c cVar, boolean z10) {
        this.f8098c = cVar;
        this.f8099d = z10;
        this.f8100e = map;
    }

    public /* synthetic */ i(Map map, c cVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, cVar, z10);
    }

    public <E extends o.c> E a(@NotNull o.d<E> dVar) {
        return o.c.a.b(this, dVar);
    }

    @NotNull
    public o b(@NotNull o oVar) {
        return o.c.a.d(this, oVar);
    }

    @NotNull
    public o c(@NotNull o.d<?> dVar) {
        return o.c.a.c(this, dVar);
    }

    @NotNull
    public final c e() {
        return this.f8098c;
    }

    @NotNull
    public final a f() {
        return new a().b(this);
    }

    public <R> R fold(R r10, @NotNull Function2<? super R, ? super o.c, ? extends R> function2) {
        return o.c.a.a(this, r10, function2);
    }

    @NotNull
    public o.d<?> getKey() {
        return f8095f;
    }
}
