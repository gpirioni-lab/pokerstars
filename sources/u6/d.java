package u6;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.m;
import com.google.firebase.messaging.Constants;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.EnumSet;
import java.util.Iterator;

public final class d {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15610a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                u6.i[] r0 = u6.i.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f15610a = r0
                u6.i r1 = u6.i.REMOVE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15610a     // Catch:{ NoSuchFieldError -> 0x001d }
                u6.i r1 = u6.i.ADD     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15610a     // Catch:{ NoSuchFieldError -> 0x0028 }
                u6.i r1 = u6.i.REPLACE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15610a     // Catch:{ NoSuchFieldError -> 0x0033 }
                u6.i r1 = u6.i.MOVE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15610a     // Catch:{ NoSuchFieldError -> 0x003e }
                u6.i r1 = u6.i.COPY     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15610a     // Catch:{ NoSuchFieldError -> 0x0049 }
                u6.i r1 = u6.i.TEST     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: u6.d.a.<clinit>():void");
        }
    }

    public static void a(JsonNode jsonNode, JsonNode jsonNode2) {
        b(jsonNode, jsonNode2, a.defaults());
    }

    public static void b(JsonNode jsonNode, JsonNode jsonNode2, EnumSet<a> enumSet) {
        e(jsonNode, new b(jsonNode2, enumSet), enumSet);
    }

    private static JsonNode c(JsonNode jsonNode, String str) {
        JsonNode r10 = jsonNode.r(str);
        if (r10 != null) {
            return r10;
        }
        throw new c("Invalid JSON Patch payload (missing '" + str + "' field)");
    }

    private static JsonNode d(JsonNode jsonNode, String str, JsonNode jsonNode2) {
        JsonNode r10 = jsonNode.r(str);
        return r10 == null ? jsonNode2 : r10;
    }

    private static void e(JsonNode jsonNode, f fVar, EnumSet<a> enumSet) throws c {
        JsonNode jsonNode2;
        JsonNode jsonNode3;
        JsonNode jsonNode4;
        if (jsonNode.v()) {
            Iterator<JsonNode> it = jsonNode.iterator();
            while (it.hasNext()) {
                JsonNode next = it.next();
                if (next.B()) {
                    i fromRfcName = i.fromRfcName(c(next, "op").F());
                    g f10 = g.f(c(next, mpsrvConstants.PYRInfoParamPath).F());
                    try {
                        switch (a.f15610a[fromRfcName.ordinal()]) {
                            case 1:
                                fVar.f(f10);
                                break;
                            case 2:
                                if (!enumSet.contains(a.MISSING_VALUES_AS_NULLS)) {
                                    jsonNode2 = c(next, "value");
                                } else {
                                    jsonNode2 = d(next, "value", m.G());
                                }
                                fVar.b(f10, jsonNode2.k());
                                break;
                            case 3:
                                if (!enumSet.contains(a.MISSING_VALUES_AS_NULLS)) {
                                    jsonNode3 = c(next, "value");
                                } else {
                                    jsonNode3 = d(next, "value", m.G());
                                }
                                fVar.e(f10, jsonNode3.k());
                                break;
                            case 4:
                                fVar.a(g.f(c(next, Constants.MessagePayloadKeys.FROM).F()), f10);
                                break;
                            case 5:
                                fVar.c(g.f(c(next, Constants.MessagePayloadKeys.FROM).F()), f10);
                                break;
                            case 6:
                                if (!enumSet.contains(a.MISSING_VALUES_AS_NULLS)) {
                                    jsonNode4 = c(next, "value");
                                } else {
                                    jsonNode4 = d(next, "value", m.G());
                                }
                                fVar.d(f10, jsonNode4.k());
                                break;
                        }
                    } catch (h e10) {
                        throw new e(e10.getMessage(), fromRfcName, e10.a());
                    }
                } else {
                    throw new c("Invalid JSON Patch payload (not an object)");
                }
            }
            return;
        }
        throw new c("Invalid JSON Patch payload (not an array)");
    }
}
