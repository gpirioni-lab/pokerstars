package k4;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import okio.g;
import org.jetbrains.annotations.NotNull;
import z3.f;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a+\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0004*\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\r\u001a\u00020\f\"\b\b\u0000\u0010\u0004*\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lv3/b;", "", "data", "a", "T", "La4/g;", "c", "(Lv3/b;Ljava/lang/Object;)La4/g;", "Lokio/g;", "source", "", "mimeType", "Lz3/f;", "b", "(Lv3/b;Ljava/lang/Object;Lokio/g;Ljava/lang/String;)Lz3/f;", "coil-base_release"}, k = 2, mv = {1, 4, 0})
public final class b {
    @NotNull
    public static final Object a(@NotNull v3.b bVar, @NotNull Object obj) {
        List<Pair<c4.b<? extends Object, ?>, Class<? extends Object>>> d10 = bVar.d();
        int size = d10.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair pair = d10.get(i10);
            c4.b bVar2 = (c4.b) pair.a();
            if (((Class) pair.b()).isAssignableFrom(obj.getClass())) {
                if (bVar2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>");
                } else if (bVar2.a(obj)) {
                    obj = bVar2.b(obj);
                }
            }
        }
        return obj;
    }

    @NotNull
    public static final <T> f b(@NotNull v3.b bVar, @NotNull T t10, @NotNull g gVar, String str) {
        f fVar;
        List<f> a10 = bVar.a();
        int size = a10.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                fVar = null;
                break;
            }
            fVar = a10.get(i10);
            if (fVar.b(gVar, str)) {
                break;
            }
            i10++;
        }
        f fVar2 = fVar;
        if (fVar2 != null) {
            return fVar2;
        }
        throw new IllegalStateException(("Unable to decode data. No decoder supports: " + t10).toString());
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003f A[LOOP:0: B:1:0x000a->B:12:0x003f, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0043 A[EDGE_INSN: B:26:0x0043->B:14:0x0043 ?: BREAK  , SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> a4.g<T> c(@org.jetbrains.annotations.NotNull v3.b r7, @org.jetbrains.annotations.NotNull T r8) {
        /*
            java.util.List r7 = r7.b()
            int r0 = r7.size()
            r1 = 0
            r2 = 0
        L_0x000a:
            if (r2 >= r0) goto L_0x0042
            java.lang.Object r3 = r7.get(r2)
            r4 = r3
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r5 = r4.a()
            a4.g r5 = (a4.g) r5
            java.lang.Object r4 = r4.b()
            java.lang.Class r4 = (java.lang.Class) r4
            java.lang.Class r6 = r8.getClass()
            boolean r4 = r4.isAssignableFrom(r6)
            if (r4 == 0) goto L_0x003b
            if (r5 == 0) goto L_0x0033
            boolean r4 = r5.a(r8)
            if (r4 == 0) goto L_0x003b
            r4 = 1
            goto L_0x003c
        L_0x0033:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "null cannot be cast to non-null type coil.fetch.Fetcher<kotlin.Any>"
            r7.<init>(r8)
            throw r7
        L_0x003b:
            r4 = 0
        L_0x003c:
            if (r4 == 0) goto L_0x003f
            goto L_0x0043
        L_0x003f:
            int r2 = r2 + 1
            goto L_0x000a
        L_0x0042:
            r3 = 0
        L_0x0043:
            kotlin.Pair r3 = (kotlin.Pair) r3
            if (r3 == 0) goto L_0x0058
            java.lang.Object r7 = r3.c()
            if (r7 == 0) goto L_0x0050
            a4.g r7 = (a4.g) r7
            return r7
        L_0x0050:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "null cannot be cast to non-null type coil.fetch.Fetcher<T>"
            r7.<init>(r8)
            throw r7
        L_0x0058:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Unable to fetch data. No fetcher supports: "
            r7.append(r0)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: k4.b.c(v3.b, java.lang.Object):a4.g");
    }
}
