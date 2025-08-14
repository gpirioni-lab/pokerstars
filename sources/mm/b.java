package mm;

import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;
import xk.c;

public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f43986a = new b();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f43987b = z.r0(r.m('k', 'o', 't', 'l', 'i', 'n'), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, String> f43988c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List m10 = r.m("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", mpsrvConstants.PYRGenderFemale, "Long", "J", "Double", "D");
        int c10 = c.c(0, m10.size() - 1, 2);
        if (c10 >= 0) {
            int i10 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f43987b;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) m10.get(i10));
                int i11 = i10 + 1;
                linkedHashMap.put(sb2.toString(), m10.get(i11));
                linkedHashMap.put(str + '/' + ((String) m10.get(i10)) + "Array", '[' + ((String) m10.get(i11)));
                if (i10 == c10) {
                    break;
                }
                i10 += 2;
            }
        }
        linkedHashMap.put(f43987b + "/Unit", "V");
        a(linkedHashMap, "Any", "java/lang/Object");
        a(linkedHashMap, "Nothing", "java/lang/Void");
        a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : r.m("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : r.m("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            a(linkedHashMap, "collections/" + str3, "java/util/" + str3);
            a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i12 = 0; i12 < 23; i12++) {
            StringBuilder sb3 = new StringBuilder();
            String str4 = f43987b;
            sb3.append(str4);
            sb3.append("/jvm/functions/Function");
            sb3.append(i12);
            a(linkedHashMap, "Function" + i12, sb3.toString());
            a(linkedHashMap, "reflect/KFunction" + i12, str4 + "/reflect/KFunction");
        }
        for (String str5 : r.m("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            a(linkedHashMap, str5 + ".Companion", f43987b + "/jvm/internal/" + str5 + "CompanionObject");
        }
        f43988c = linkedHashMap;
    }

    private b() {
    }

    private static final void a(Map<String, String> map, String str, String str2) {
        map.put(f43987b + '/' + str, Matrix.MATRIX_TYPE_RANDOM_LT + str2 + ';');
    }

    @NotNull
    public static final String b(@NotNull String str) {
        String str2 = f43988c.get(str);
        if (str2 != null) {
            return str2;
        }
        return Matrix.MATRIX_TYPE_RANDOM_LT + r.K(str, '.', '$', false, 4, (Object) null) + ';';
    }
}
