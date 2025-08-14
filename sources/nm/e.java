package nm;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class e {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f44058a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                nm.k[] r0 = nm.k.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                nm.k r1 = nm.k.BEGINNING     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                nm.k r1 = nm.k.AFTER_DOT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                nm.k r1 = nm.k.MIDDLE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f44058a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: nm.e.a.<clinit>():void");
        }
    }

    public static final <V> V a(@NotNull c cVar, @NotNull Map<c, ? extends V> map) {
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<c, ? extends V>> it = map.entrySet().iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry next = it.next();
            c cVar2 = (c) next.getKey();
            if (!Intrinsics.a(cVar, cVar2) && !b(cVar, cVar2)) {
                z10 = false;
            }
            if (z10) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        if (!(!linkedHashMap.isEmpty())) {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return null;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        if (!it2.hasNext()) {
            obj = null;
        } else {
            obj = it2.next();
            if (it2.hasNext()) {
                int length = g((c) ((Map.Entry) obj).getKey(), cVar).b().length();
                do {
                    Object next2 = it2.next();
                    int length2 = g((c) ((Map.Entry) next2).getKey(), cVar).b().length();
                    if (length > length2) {
                        obj = next2;
                        length = length2;
                    }
                } while (it2.hasNext());
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return entry.getValue();
        }
        return null;
    }

    public static final boolean b(@NotNull c cVar, @NotNull c cVar2) {
        return Intrinsics.a(f(cVar), cVar2);
    }

    private static final boolean c(String str, String str2) {
        return r.R(str, str2, false, 2, (Object) null) && str.charAt(str2.length()) == '.';
    }

    public static final boolean d(@NotNull c cVar, @NotNull c cVar2) {
        if (!Intrinsics.a(cVar, cVar2) && !cVar2.d()) {
            return c(cVar.b(), cVar2.b());
        }
        return true;
    }

    public static final boolean e(String str) {
        if (str == null) {
            return false;
        }
        k kVar = k.BEGINNING;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            int i11 = a.f44058a[kVar.ordinal()];
            if (i11 == 1 || i11 == 2) {
                if (!Character.isJavaIdentifierStart(charAt)) {
                    return false;
                }
                kVar = k.MIDDLE;
            } else if (i11 != 3) {
                continue;
            } else if (charAt == '.') {
                kVar = k.AFTER_DOT;
            } else if (!Character.isJavaIdentifierPart(charAt)) {
                return false;
            }
        }
        if (kVar != k.AFTER_DOT) {
            return true;
        }
        return false;
    }

    public static final c f(@NotNull c cVar) {
        if (cVar.d()) {
            return null;
        }
        return cVar.e();
    }

    @NotNull
    public static final c g(@NotNull c cVar, @NotNull c cVar2) {
        if (!d(cVar, cVar2) || cVar2.d()) {
            return cVar;
        }
        if (Intrinsics.a(cVar, cVar2)) {
            return c.f44048c;
        }
        return new c(cVar.b().substring(cVar2.b().length() + 1));
    }
}
