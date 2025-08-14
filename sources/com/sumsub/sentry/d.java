package com.sumsub.sentry;

import com.sumsub.sns.core.common.u;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import sk.y;
import wn.c;
import wn.j;
import wn.n;
import zn.l;

@Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 12\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0002\b\u0016B\t\b\u0016¢\u0006\u0004\b-\u0010.B\u0011\b\u0016\u0012\u0006\u0010/\u001a\u00020\u0000¢\u0006\u0004\b-\u00100J-\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0002¢\u0006\u0004\b\b\u0010\tR(\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8F@FX\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\b\u0010\u000eR(\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108F@FX\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0012\"\u0004\b\b\u0010\u0013R(\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00148F@FX\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\b\u0010\u0018R(\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198F@FX\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\b\u0010\u001dR(\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8F@FX\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\b\u0010\"R(\u0010$\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#8F@FX\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b\b\u0010'R(\u0010)\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(8F@FX\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b\b\u0010,¨\u00062"}, d2 = {"Lcom/sumsub/sentry/d;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "T", "key", "Ljava/lang/Class;", "clazz", "a", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "Lcom/sumsub/sentry/n0;", "traceContext", "j", "()Lcom/sumsub/sentry/n0;", "(Lcom/sumsub/sentry/n0;)V", "trace", "Lcom/sumsub/sentry/a;", "app", "()Lcom/sumsub/sentry/a;", "(Lcom/sumsub/sentry/a;)V", "Lcom/sumsub/sentry/c;", "browser", "b", "()Lcom/sumsub/sentry/c;", "(Lcom/sumsub/sentry/c;)V", "Lcom/sumsub/sentry/Device;", "device", "c", "()Lcom/sumsub/sentry/Device;", "(Lcom/sumsub/sentry/Device;)V", "Lcom/sumsub/sentry/q;", "operatingSystem", "g", "()Lcom/sumsub/sentry/q;", "(Lcom/sumsub/sentry/q;)V", "Lcom/sumsub/sentry/f0;", "runtime", "h", "()Lcom/sumsub/sentry/f0;", "(Lcom/sumsub/sentry/f0;)V", "Lcom/sumsub/sentry/j;", "gpu", "e", "()Lcom/sumsub/sentry/j;", "(Lcom/sumsub/sentry/j;)V", "<init>", "()V", "contexts", "(Lcom/sumsub/sentry/d;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j(with = b.class)
public final class d extends ConcurrentHashMap<String, Object> {
    @NotNull
    public static final a Companion = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/d$a;", "", "Lwn/c;", "Lcom/sumsub/sentry/d;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<d> serializer() {
            return b.f32797a;
        }
    }

    public d() {
    }

    public /* bridge */ boolean a(String str) {
        return super.containsKey(str);
    }

    public /* bridge */ Object b(String str) {
        return super.get(str);
    }

    public /* bridge */ Object c(String str) {
        return super.remove(str);
    }

    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return a((String) obj);
    }

    public /* bridge */ Set<Map.Entry<String, Object>> d() {
        return super.entrySet();
    }

    public final j e() {
        return (j) a(j.f32871j, j.class);
    }

    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return d();
    }

    public /* bridge */ Set<String> f() {
        return super.keySet();
    }

    public final q g() {
        return (q) a(q.f32953g, q.class);
    }

    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return b((String) obj);
    }

    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof String) ? obj2 : a((String) obj, obj2);
    }

    public final f0 h() {
        return (f0) a(f0.f32824d, f0.class);
    }

    public /* bridge */ int i() {
        return super.size();
    }

    public final n0 j() {
        return (n0) a(n0.f32921i, n0.class);
    }

    public /* bridge */ Collection<Object> k() {
        return super.values();
    }

    public final /* bridge */ Set<String> keySet() {
        return f();
    }

    public final /* bridge */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return c((String) obj);
    }

    public final /* bridge */ int size() {
        return i();
    }

    public final /* bridge */ Collection<Object> values() {
        return k();
    }

    public d(@NotNull d dVar) {
        for (Map.Entry next : dVar.entrySet()) {
            Object value = next.getValue();
            if (a.f32726h.equals(next.getKey()) && (value instanceof a)) {
                a(new a((a) value));
            } else if (c.f32782c.equals(next.getKey()) && (value instanceof c)) {
                a(new c((c) value));
            } else if (Device.F.equals(next.getKey()) && (value instanceof Device)) {
                a(new Device((Device) value));
            } else if (q.f32953g.equals(next.getKey()) && (value instanceof q)) {
                a(new q((q) value));
            } else if (f0.f32824d.equals(next.getKey()) && (value instanceof f0)) {
                a(new f0((f0) value));
            } else if (j.f32871j.equals(next.getKey()) && (value instanceof j)) {
                a(new j((j) value));
            } else if (!n0.f32921i.equals(next.getKey()) || !(value instanceof n0)) {
                put(next.getKey(), value);
            } else {
                a(new n0((n0) value));
            }
        }
    }

    public /* bridge */ Object a(String str, Object obj) {
        return super.getOrDefault(str, obj);
    }

    public /* bridge */ boolean b(String str, Object obj) {
        return super.remove(str, obj);
    }

    public final Device c() {
        return (Device) a(Device.F, Device.class);
    }

    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return false;
        }
        return b((String) obj, obj2);
    }

    private final <T> T a(String str, Class<T> cls) {
        Object obj = get(str);
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }

    public final c b() {
        return (c) a(c.f32782c, c.class);
    }

    public final void a(n0 n0Var) {
        Objects.requireNonNull(n0Var, "traceContext is required");
        put(n0.f32921i, n0Var);
    }

    public final a a() {
        return (a) a(a.f32726h, a.class);
    }

    public final void a(a aVar) {
        put(a.f32726h, aVar);
    }

    public final void a(c cVar) {
        put(c.f32782c, cVar);
    }

    public final void a(Device device) {
        put(Device.F, device);
    }

    public final void a(q qVar) {
        put(q.f32953g, qVar);
    }

    public final void a(f0 f0Var) {
        put(f0.f32824d, f0Var);
    }

    public final void a(j jVar) {
        put(j.f32871j, jVar);
    }

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016R\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sentry/d$b;", "Lwn/c;", "Lcom/sumsub/sentry/d;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "Lzn/a;", "c", "Lzn/a;", "json", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements c<d> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f32797a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static final f f32798b = h.a("ContextsSerializer", e.i.f43434a);
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private static final zn.a f32799c = u.a();

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        public static final class a<T> implements Comparator {
            public final int compare(T t10, T t11) {
                return b.a((String) ((Map.Entry) t10).getKey(), (String) ((Map.Entry) t11).getKey());
            }
        }

        private b() {
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.d deserialize(@org.jetbrains.annotations.NotNull yn.e r7) {
            /*
                r6 = this;
                boolean r0 = r7 instanceof zn.g
                if (r0 != 0) goto L_0x000a
                com.sumsub.sentry.d r7 = new com.sumsub.sentry.d
                r7.<init>()
                return r7
            L_0x000a:
                com.sumsub.sentry.d r0 = new com.sumsub.sentry.d
                r0.<init>()
                zn.g r7 = (zn.g) r7
                kotlinx.serialization.json.JsonElement r7 = r7.g()
                boolean r1 = r7 instanceof kotlinx.serialization.json.JsonObject
                if (r1 == 0) goto L_0x0148
                kotlinx.serialization.json.JsonObject r7 = (kotlinx.serialization.json.JsonObject) r7
                java.util.Set r1 = r7.keySet()
                java.util.Iterator r1 = r1.iterator()
            L_0x0023:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L_0x0148
                java.lang.Object r2 = r1.next()
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object r3 = r7.get(r2)
                kotlinx.serialization.json.JsonElement r3 = (kotlinx.serialization.json.JsonElement) r3
                if (r3 != 0) goto L_0x0038
                goto L_0x0023
            L_0x0038:
                int r4 = r2.hashCode()
                switch(r4) {
                    case -1335157162: goto L_0x011b;
                    case 3556: goto L_0x00f7;
                    case 96801: goto L_0x00d3;
                    case 102572: goto L_0x00ae;
                    case 110620997: goto L_0x0089;
                    case 150940456: goto L_0x0065;
                    case 1550962648: goto L_0x0041;
                    default: goto L_0x003f;
                }
            L_0x003f:
                goto L_0x013f
            L_0x0041:
                java.lang.String r4 = "runtime"
                boolean r4 = r2.equals(r4)
                if (r4 != 0) goto L_0x004b
                goto L_0x013f
            L_0x004b:
                zn.a r2 = f32799c
                bo.d r4 = r2.a()
                java.lang.Class<com.sumsub.sentry.f0> r5 = com.sumsub.sentry.f0.class
                kotlin.reflect.p r5 = kotlin.jvm.internal.n0.n(r5)
                wn.c r4 = wn.n.c(r4, r5)
                java.lang.Object r2 = r2.d(r4, r3)
                com.sumsub.sentry.f0 r2 = (com.sumsub.sentry.f0) r2
                r0.a((com.sumsub.sentry.f0) r2)
                goto L_0x0023
            L_0x0065:
                java.lang.String r4 = "browser"
                boolean r4 = r2.equals(r4)
                if (r4 != 0) goto L_0x006f
                goto L_0x013f
            L_0x006f:
                zn.a r2 = f32799c
                bo.d r4 = r2.a()
                java.lang.Class<com.sumsub.sentry.c> r5 = com.sumsub.sentry.c.class
                kotlin.reflect.p r5 = kotlin.jvm.internal.n0.n(r5)
                wn.c r4 = wn.n.c(r4, r5)
                java.lang.Object r2 = r2.d(r4, r3)
                com.sumsub.sentry.c r2 = (com.sumsub.sentry.c) r2
                r0.a((com.sumsub.sentry.c) r2)
                goto L_0x0023
            L_0x0089:
                java.lang.String r4 = "trace"
                boolean r4 = r2.equals(r4)
                if (r4 != 0) goto L_0x0093
                goto L_0x013f
            L_0x0093:
                zn.a r2 = f32799c
                bo.d r4 = r2.a()
                java.lang.Class<com.sumsub.sentry.n0> r5 = com.sumsub.sentry.n0.class
                kotlin.reflect.p r5 = kotlin.jvm.internal.n0.n(r5)
                wn.c r4 = wn.n.c(r4, r5)
                java.lang.Object r2 = r2.d(r4, r3)
                com.sumsub.sentry.n0 r2 = (com.sumsub.sentry.n0) r2
                r0.a((com.sumsub.sentry.n0) r2)
                goto L_0x0023
            L_0x00ae:
                java.lang.String r4 = "gpu"
                boolean r4 = r2.equals(r4)
                if (r4 != 0) goto L_0x00b8
                goto L_0x013f
            L_0x00b8:
                zn.a r2 = f32799c
                bo.d r4 = r2.a()
                java.lang.Class<com.sumsub.sentry.j> r5 = com.sumsub.sentry.j.class
                kotlin.reflect.p r5 = kotlin.jvm.internal.n0.n(r5)
                wn.c r4 = wn.n.c(r4, r5)
                java.lang.Object r2 = r2.d(r4, r3)
                com.sumsub.sentry.j r2 = (com.sumsub.sentry.j) r2
                r0.a((com.sumsub.sentry.j) r2)
                goto L_0x0023
            L_0x00d3:
                java.lang.String r4 = "app"
                boolean r4 = r2.equals(r4)
                if (r4 != 0) goto L_0x00dc
                goto L_0x013f
            L_0x00dc:
                zn.a r2 = f32799c
                bo.d r4 = r2.a()
                java.lang.Class<com.sumsub.sentry.a> r5 = com.sumsub.sentry.a.class
                kotlin.reflect.p r5 = kotlin.jvm.internal.n0.n(r5)
                wn.c r4 = wn.n.c(r4, r5)
                java.lang.Object r2 = r2.d(r4, r3)
                com.sumsub.sentry.a r2 = (com.sumsub.sentry.a) r2
                r0.a((com.sumsub.sentry.a) r2)
                goto L_0x0023
            L_0x00f7:
                java.lang.String r4 = "os"
                boolean r4 = r2.equals(r4)
                if (r4 != 0) goto L_0x0100
                goto L_0x013f
            L_0x0100:
                zn.a r2 = f32799c
                bo.d r4 = r2.a()
                java.lang.Class<com.sumsub.sentry.q> r5 = com.sumsub.sentry.q.class
                kotlin.reflect.p r5 = kotlin.jvm.internal.n0.n(r5)
                wn.c r4 = wn.n.c(r4, r5)
                java.lang.Object r2 = r2.d(r4, r3)
                com.sumsub.sentry.q r2 = (com.sumsub.sentry.q) r2
                r0.a((com.sumsub.sentry.q) r2)
                goto L_0x0023
            L_0x011b:
                java.lang.String r4 = "device"
                boolean r4 = r2.equals(r4)
                if (r4 != 0) goto L_0x0124
                goto L_0x013f
            L_0x0124:
                zn.a r2 = f32799c
                bo.d r4 = r2.a()
                java.lang.Class<com.sumsub.sentry.Device> r5 = com.sumsub.sentry.Device.class
                kotlin.reflect.p r5 = kotlin.jvm.internal.n0.n(r5)
                wn.c r4 = wn.n.c(r4, r5)
                java.lang.Object r2 = r2.d(r4, r3)
                com.sumsub.sentry.Device r2 = (com.sumsub.sentry.Device) r2
                r0.a((com.sumsub.sentry.Device) r2)
                goto L_0x0023
            L_0x013f:
                java.lang.String r3 = com.sumsub.sns.core.common.u.a(r3)
                r0.put(r2, r3)
                goto L_0x0023
            L_0x0148:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.d.b.deserialize(yn.e):com.sumsub.sentry.d");
        }

        @NotNull
        public f getDescriptor() {
            return f32798b;
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull d dVar) {
            if (fVar instanceof l) {
                List<Map.Entry> L0 = z.L0(dVar.entrySet(), new a());
                LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(L0, 10)), 16));
                for (Map.Entry entry : L0) {
                    Pair a10 = y.a(String.valueOf(entry.getKey()), f32799c.e(n.d(entry.getValue().getClass()), entry.getValue()));
                    linkedHashMap.put(a10.c(), a10.d());
                }
                ((l) fVar).A(new JsonObject(n0.z(linkedHashMap)));
            }
        }
    }
}
