package u6;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

enum i {
    ADD(ProductAction.ACTION_ADD),
    REMOVE("remove"),
    REPLACE("replace"),
    MOVE("move"),
    COPY("copy"),
    TEST("test");
    
    private static final Map<String, i> OPS = null;
    private String rfcName;

    static {
        OPS = createImmutableMap();
    }

    private i(String str) {
        this.rfcName = str;
    }

    private static Map<String, i> createImmutableMap() {
        HashMap hashMap = new HashMap();
        i iVar = ADD;
        hashMap.put(iVar.rfcName, iVar);
        i iVar2 = REMOVE;
        hashMap.put(iVar2.rfcName, iVar2);
        i iVar3 = REPLACE;
        hashMap.put(iVar3.rfcName, iVar3);
        i iVar4 = MOVE;
        hashMap.put(iVar4.rfcName, iVar4);
        i iVar5 = COPY;
        hashMap.put(iVar5.rfcName, iVar5);
        i iVar6 = TEST;
        hashMap.put(iVar6.rfcName, iVar6);
        return Collections.unmodifiableMap(hashMap);
    }

    public static i fromRfcName(String str) throws c {
        if (str != null) {
            i iVar = OPS.get(str.toLowerCase());
            if (iVar != null) {
                return iVar;
            }
            throw new c("unknown / unsupported operation " + str);
        }
        throw new c("rfcName cannot be null");
    }

    public String rfcName() {
        return this.rfcName;
    }
}
