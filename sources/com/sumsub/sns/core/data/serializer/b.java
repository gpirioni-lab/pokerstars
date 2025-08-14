package com.sumsub.sns.core.data.serializer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import wn.c;
import zn.g;
import zn.l;
import zn.s;

@Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\u0006\u001a\u00020\u0005*\u00020\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0002J\u001c\u0010\u0006\u001a\u00020\u0005*\u00020\n2\u000e\u0010\f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0002J\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u0002*\u00020\rH\u0002J\u0012\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f*\u00020\u000eH\u0002J\u0018\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00020\u000b*\u00020\u0010H\u0002J\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/serializer/b;", "Lwn/c;", "", "Lzn/l;", "encoder", "", "a", "Lzn/b;", "", "list", "Lzn/s;", "", "map", "Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/json/JsonArray;", "", "Lkotlinx/serialization/json/JsonObject;", "", "Lyn/f;", "value", "serialize", "Lyn/e;", "decoder", "deserialize", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b implements c<Object> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f34141a = new b();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f34142b = h.a("JsonAsAnySerializer", e.i.f43434a);

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzn/b;", "", "a", "(Lzn/b;)V"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<zn.b, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f34143a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Object obj) {
            super(1);
            this.f34143a = obj;
        }

        public final void a(@NotNull zn.b bVar) {
            b.f34141a.a(bVar, (Collection<?>) (Collection) this.f34143a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((zn.b) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzn/s;", "", "a", "(Lzn/s;)V"}, k = 3, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.data.serializer.b$b  reason: collision with other inner class name */
    static final class C0565b extends t implements Function1<s, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f34144a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0565b(Object obj) {
            super(1);
            this.f34144a = obj;
        }

        public final void a(@NotNull s sVar) {
            b.f34141a.a(sVar, (Map<?, ?>) (Map) this.f34144a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((s) obj);
            return Unit.f39065a;
        }
    }

    private b() {
    }

    @NotNull
    public Object deserialize(@NotNull yn.e eVar) {
        if (eVar instanceof g) {
            JsonElement g10 = ((g) eVar).g();
            Object a10 = a(g10);
            if (a10 == null) {
                return g10.toString();
            }
            return a10;
        }
        throw new IllegalStateException("JsonAsAnySerializer decoder is not JsonDecoder".toString());
    }

    @NotNull
    public f getDescriptor() {
        return f34142b;
    }

    public void serialize(@NotNull yn.f fVar, @NotNull Object obj) {
        l lVar = fVar instanceof l ? (l) fVar : null;
        if (lVar != null) {
            a(obj, lVar);
        }
    }

    private final void a(Object obj, l lVar) {
        if (obj instanceof String) {
            lVar.G((String) obj);
        } else if (obj instanceof Integer) {
            lVar.B(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            lVar.m(((Number) obj).longValue());
        } else if (obj instanceof Float) {
            lVar.t(((Number) obj).floatValue());
        } else if (obj instanceof Double) {
            lVar.g(((Number) obj).doubleValue());
        } else if (obj instanceof Short) {
            lVar.q(((Number) obj).shortValue());
        } else if (obj instanceof Boolean) {
            lVar.r(((Boolean) obj).booleanValue());
        } else if (obj instanceof Collection) {
            zn.b bVar = new zn.b();
            f34141a.a(bVar, (Collection<?>) (Collection) obj);
            lVar.A(bVar.b());
        } else if (obj instanceof Map) {
            s sVar = new s();
            f34141a.a(sVar, (Map<?, ?>) (Map) obj);
            lVar.A(sVar.a());
        }
    }

    /* access modifiers changed from: private */
    public final void a(zn.b bVar, Collection<?> collection) {
        for (Object next : z.e0(collection)) {
            if (next instanceof String) {
                zn.h.c(bVar, (String) next);
            } else if (next instanceof Number) {
                zn.h.b(bVar, (Number) next);
            } else if (next instanceof Boolean) {
                zn.h.a(bVar, (Boolean) next);
            } else if (next instanceof Collection) {
                zn.b bVar2 = new zn.b();
                f34141a.a(bVar2, (Collection<?>) (Collection) next);
                bVar.a(bVar2.b());
            } else if (next instanceof Map) {
                s sVar = new s();
                f34141a.a(sVar, (Map<?, ?>) (Map) next);
                bVar.a(sVar.a());
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0023, code lost:
        r0 = zn.i.h(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0029, code lost:
        r0 = zn.i.e(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001d, code lost:
        r0 = zn.i.n(r7);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object a(kotlinx.serialization.json.JsonElement r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof kotlinx.serialization.json.JsonNull
            if (r0 == 0) goto L_0x0006
            goto L_0x0074
        L_0x0006:
            boolean r0 = r7 instanceof kotlinx.serialization.json.JsonPrimitive
            if (r0 == 0) goto L_0x005e
            kotlinx.serialization.json.JsonPrimitive r7 = (kotlinx.serialization.json.JsonPrimitive) r7
            boolean r0 = r7.c()
            if (r0 == 0) goto L_0x0017
            java.lang.String r7 = r7.b()
            goto L_0x0035
        L_0x0017:
            java.lang.Integer r0 = zn.i.k(r7)
            if (r0 != 0) goto L_0x0034
            java.lang.Long r0 = zn.i.n(r7)
            if (r0 != 0) goto L_0x0034
            java.lang.Double r0 = zn.i.h(r7)
            if (r0 != 0) goto L_0x0034
            java.lang.Boolean r0 = zn.i.e(r7)
            if (r0 != 0) goto L_0x0034
            java.lang.String r7 = r7.b()
            goto L_0x0035
        L_0x0034:
            r7 = r0
        L_0x0035:
            boolean r0 = r7 instanceof java.lang.Double
            if (r0 == 0) goto L_0x0075
            r0 = r7
            java.lang.Number r0 = (java.lang.Number) r0
            double r1 = r0.doubleValue()
            r3 = 5183643170566569984(0x47efffffe0000000, double:3.4028234663852886E38)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 > 0) goto L_0x0075
            double r1 = r0.doubleValue()
            r3 = 3936146074321813504(0x36a0000000000000, double:1.401298464324817E-45)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x0075
            double r0 = r0.doubleValue()
            float r7 = (float) r0
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            goto L_0x0075
        L_0x005e:
            boolean r0 = r7 instanceof kotlinx.serialization.json.JsonObject
            if (r0 == 0) goto L_0x0069
            kotlinx.serialization.json.JsonObject r7 = (kotlinx.serialization.json.JsonObject) r7
            java.util.Map r7 = r6.a((kotlinx.serialization.json.JsonObject) r7)
            goto L_0x0075
        L_0x0069:
            boolean r0 = r7 instanceof kotlinx.serialization.json.JsonArray
            if (r0 == 0) goto L_0x0074
            kotlinx.serialization.json.JsonArray r7 = (kotlinx.serialization.json.JsonArray) r7
            java.util.List r7 = r6.a((kotlinx.serialization.json.JsonArray) r7)
            goto L_0x0075
        L_0x0074:
            r7 = 0
        L_0x0075:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.serializer.b.a(kotlinx.serialization.json.JsonElement):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void a(s sVar, Map<?, ?> map) {
        for (Map.Entry next : map.entrySet()) {
            Object key = next.getKey();
            Object value = next.getValue();
            if (key instanceof String) {
                if (value instanceof String) {
                    zn.h.f(sVar, (String) key, (String) value);
                } else if (value instanceof Number) {
                    zn.h.e(sVar, (String) key, (Number) value);
                } else if (value instanceof Boolean) {
                    zn.h.d(sVar, (String) key, (Boolean) value);
                } else if (value instanceof Collection) {
                    zn.h.g(sVar, (String) key, new a(value));
                } else if (value instanceof Map) {
                    zn.h.h(sVar, (String) key, new C0565b(value));
                }
            }
        }
    }

    private final List<Object> a(JsonArray jsonArray) {
        ArrayList arrayList = new ArrayList();
        Iterator it = jsonArray.iterator();
        while (it.hasNext()) {
            Object a10 = f34141a.a((JsonElement) it.next());
            if (a10 != null) {
                arrayList.add(a10);
            }
        }
        return arrayList;
    }

    private final Map<String, Object> a(JsonObject jsonObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(m0.e(jsonObject.size()));
        for (Map.Entry entry : jsonObject.entrySet()) {
            linkedHashMap.put(entry.getKey(), f34141a.a((JsonElement) entry.getValue()));
        }
        return com.sumsub.sns.core.common.h.a(linkedHashMap);
    }
}
