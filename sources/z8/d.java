package z8;

import b9.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010%\n\u0002\b\f\u0018\u0000 \u00162\u00020\u0001:\u0001\u0010B!\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0006J\u0014\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\bJ\u0006\u0010\u0016\u001a\u00020\u000eJ\u0006\u0010\u0017\u001a\u00020\u000eJ\u0006\u0010\u0018\u001a\u00020\u000eR\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\"\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R$\u0010(\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lz8/d;", "Lz8/e;", "Lz8/c;", "lpSpan", "Lb9/f;", "k", "Lz8/f;", "dataType", "", "Lb9/a;", "attributes", "c", "", "id", "", "b", "a", "traceType", "h", "La9/a;", "exporters", "j", "f", "g", "e", "Ljava/util/List;", "", "I", "autoExportThreshold", "", "completedSpans", "", "d", "Ljava/util/Map;", "spansMap", "Lz8/c;", "getActiveSpan", "()Lz8/c;", "i", "(Lz8/c;)V", "activeSpan", "<init>", "(Ljava/util/List;I)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class d implements e {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f18984f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private List<? extends a9.a> f18985a;

    /* renamed from: b  reason: collision with root package name */
    private final int f18986b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<c> f18987c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private Map<String, c> f18988d;

    /* renamed from: e  reason: collision with root package name */
    private c f18989e;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lz8/d$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz8/c;", "lpTraceSpan", "", "a", "(Lz8/c;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0})
    static final class b extends t implements Function1<c, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f f18990l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(f fVar) {
            super(1);
            this.f18990l = fVar;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull c cVar) {
            return Boolean.valueOf(Intrinsics.a(cVar.g(), this.f18990l.getValue()));
        }
    }

    public d(@NotNull List<? extends a9.a> list, int i10) {
        this.f18985a = list;
        this.f18986b = i10;
        this.f18987c = Collections.synchronizedList(new ArrayList());
        this.f18988d = new ConcurrentHashMap();
    }

    public static /* synthetic */ c d(d dVar, f fVar, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = r.j();
        }
        return dVar.c(fVar, list);
    }

    private final f k(c cVar) {
        return new f(cVar.g(), cVar.j(), cVar.f(), cVar.i(), cVar.k(), cVar.e(), cVar.h(), cVar.d());
    }

    public void a(@NotNull String str) {
        this.f18988d.remove(str);
    }

    public void b(@NotNull String str) {
        c cVar = this.f18988d.get(str);
        if (cVar != null && cVar.e() == null) {
            cVar.l(Long.valueOf(g.f18991a.g()));
            this.f18987c.add(cVar);
            c cVar2 = c.f17176a;
            cVar2.a("LPTraceSpanCollector", "ended span has id = " + cVar.i());
            if (this.f18986b > 0 && this.f18987c.size() > this.f18986b) {
                f();
            }
            this.f18988d.remove(str);
        }
    }

    @NotNull
    public final c c(@NotNull f fVar, @NotNull List<b9.a> list) {
        String str;
        String str2;
        c cVar = this.f18989e;
        if (cVar != null) {
            str2 = cVar.k();
            str = this.f18989e.i();
        } else {
            str2 = g.f18991a.f();
            str = null;
        }
        g gVar = g.f18991a;
        String e10 = gVar.e();
        c cVar2 = new c(fVar.getValue(), gVar.g(), e10, str2, (Long) null, 3, str, list, this);
        this.f18988d.put(cVar2.i(), cVar2);
        c cVar3 = c.f17176a;
        cVar3.a("LPTraceSpanCollector", "begin span has id = " + e10);
        return cVar2;
    }

    public final void e() {
        c cVar = this.f18989e;
        if (cVar != null) {
            cVar.c();
        }
        this.f18989e = null;
    }

    public final void f() {
        if (!this.f18985a.isEmpty() && !this.f18987c.isEmpty()) {
            Object[] array = this.f18987c.toArray(new c[0]);
            ArrayList arrayList = new ArrayList(array.length);
            for (Object obj : array) {
                arrayList.add(k((c) obj));
            }
            this.f18987c.clear();
            for (a9.a a10 : this.f18985a) {
                a10.a(arrayList);
            }
        }
    }

    public final void g() {
        this.f18988d.clear();
        this.f18987c.clear();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: z8.c} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final z8.c h(@org.jetbrains.annotations.NotNull z8.f r8) {
        /*
            r7 = this;
            java.util.Map<java.lang.String, z8.c> r0 = r7.f18988d
            java.util.Collection r0 = r0.values()
            kotlin.sequences.Sequence r0 = kotlin.collections.z.V(r0)
            z8.d$b r1 = new z8.d$b
            r1.<init>(r8)
            kotlin.sequences.Sequence r8 = kotlin.sequences.q.r(r0, r1)
            java.util.Iterator r8 = r8.iterator()
            boolean r0 = r8.hasNext()
            if (r0 != 0) goto L_0x001f
            r8 = 0
            goto L_0x004a
        L_0x001f:
            java.lang.Object r0 = r8.next()
            boolean r1 = r8.hasNext()
            if (r1 != 0) goto L_0x002b
        L_0x0029:
            r8 = r0
            goto L_0x004a
        L_0x002b:
            r1 = r0
            z8.c r1 = (z8.c) r1
            long r1 = r1.j()
        L_0x0032:
            java.lang.Object r3 = r8.next()
            r4 = r3
            z8.c r4 = (z8.c) r4
            long r4 = r4.j()
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x0043
            r0 = r3
            r1 = r4
        L_0x0043:
            boolean r3 = r8.hasNext()
            if (r3 != 0) goto L_0x0032
            goto L_0x0029
        L_0x004a:
            z8.c r8 = (z8.c) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: z8.d.h(z8.f):z8.c");
    }

    public final void i(c cVar) {
        this.f18989e = cVar;
    }

    public final void j(@NotNull List<? extends a9.a> list) {
        this.f18985a = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(List list, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? r.j() : list, (i11 & 2) != 0 ? -1 : i10);
    }
}
