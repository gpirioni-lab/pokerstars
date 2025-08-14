package com.urbanairship.contacts;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.urbanairship.channel.AttributeMutation;
import com.urbanairship.channel.TagGroupsMutation;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonMap;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¨\u0006\u0004"}, d2 = {"", "Lcom/urbanairship/channel/TagGroupsMutation;", "Lcom/urbanairship/json/JsonMap;", "a", "urbanairship-core_release"}, k = 2, mv = {1, 7, 1})
public final class ContactApiClientKt {
    /* access modifiers changed from: private */
    public static final JsonMap a(List<? extends TagGroupsMutation> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (TagGroupsMutation tagGroupsMutation : list) {
            for (Map.Entry next : tagGroupsMutation.addTags.entrySet()) {
                Object key = next.getKey();
                Object obj = linkedHashMap.get(key);
                if (obj == null) {
                    obj = new LinkedHashSet();
                    linkedHashMap.put(key, obj);
                }
                ((Set) obj).addAll((Collection) next.getValue());
            }
            for (Map.Entry next2 : tagGroupsMutation.removeTags.entrySet()) {
                Object key2 = next2.getKey();
                Object obj2 = linkedHashMap2.get(key2);
                if (obj2 == null) {
                    obj2 = new LinkedHashSet();
                    linkedHashMap2.put(key2, obj2);
                }
                ((Set) obj2).addAll((Collection) next2.getValue());
            }
            for (Map.Entry next3 : tagGroupsMutation.setTags.entrySet()) {
                Object key3 = next3.getKey();
                Object obj3 = linkedHashMap3.get(key3);
                if (obj3 == null) {
                    obj3 = new LinkedHashSet();
                    linkedHashMap3.put(key3, obj3);
                }
                ((Set) obj3).addAll((Collection) next3.getValue());
            }
        }
        if (linkedHashMap.isEmpty() && linkedHashMap2.isEmpty() && linkedHashMap3.isEmpty()) {
            return null;
        }
        Pair[] pairArr = new Pair[3];
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = null;
        }
        pairArr[0] = y.a(ProductAction.ACTION_ADD, linkedHashMap);
        if (linkedHashMap2.isEmpty()) {
            linkedHashMap2 = null;
        }
        pairArr[1] = y.a("remove", linkedHashMap2);
        if (linkedHashMap3.isEmpty()) {
            linkedHashMap3 = null;
        }
        pairArr[2] = y.a(AttributeMutation.ATTRIBUTE_ACTION_SET, linkedHashMap3);
        return JsonExtensionsKt.jsonMapOf(pairArr);
    }
}
