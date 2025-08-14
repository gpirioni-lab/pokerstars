package com.urbanairship.channel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TagGroupsMutation implements JsonSerializable {
    public final Map<String, Set<String>> addTags;
    public final Map<String, Set<String>> removeTags;
    public final Map<String, Set<String>> setTags;

    private TagGroupsMutation(@Nullable Map<String, Set<String>> map, @Nullable Map<String, Set<String>> map2, @Nullable Map<String, Set<String>> map3) {
        this.addTags = map == null ? Collections.emptyMap() : map;
        this.removeTags = map2 == null ? Collections.emptyMap() : map2;
        this.setTags = map3 == null ? Collections.emptyMap() : map3;
    }

    @NonNull
    public static List<TagGroupsMutation> collapseMutations(@Nullable List<TagGroupsMutation> list) {
        HashSet hashSet;
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        for (TagGroupsMutation next : list) {
            Map<String, Set<String>> map = next.addTags;
            if (map != null) {
                for (Map.Entry next2 : map.entrySet()) {
                    Set set = (Set) next2.getValue();
                    String trim = ((String) next2.getKey()).trim();
                    if (!trim.isEmpty() && set != null && !set.isEmpty()) {
                        Set set2 = (Set) hashMap3.get(trim);
                        if (set2 != null) {
                            set2.addAll(set);
                        } else {
                            Set set3 = (Set) hashMap2.get(trim);
                            if (set3 != null) {
                                set3.removeAll(set);
                                if (set3.isEmpty()) {
                                    hashMap2.remove(trim);
                                }
                            }
                            Set set4 = (Set) hashMap.get(trim);
                            if (set4 == null) {
                                set4 = new HashSet();
                                hashMap.put(trim, set4);
                            }
                            set4.addAll(set);
                        }
                    }
                }
            }
            Map<String, Set<String>> map2 = next.removeTags;
            if (map2 != null) {
                for (Map.Entry next3 : map2.entrySet()) {
                    Set set5 = (Set) next3.getValue();
                    String trim2 = ((String) next3.getKey()).trim();
                    if (!trim2.isEmpty() && set5 != null && !set5.isEmpty()) {
                        Set set6 = (Set) hashMap3.get(trim2);
                        if (set6 != null) {
                            set6.removeAll(set5);
                        } else {
                            Set set7 = (Set) hashMap.get(trim2);
                            if (set7 != null) {
                                set7.removeAll(set5);
                                if (set7.isEmpty()) {
                                    hashMap.remove(trim2);
                                }
                            }
                            Set set8 = (Set) hashMap2.get(trim2);
                            if (set8 == null) {
                                set8 = new HashSet();
                                hashMap2.put(trim2, set8);
                            }
                            set8.addAll(set5);
                        }
                    }
                }
            }
            Map<String, Set<String>> map3 = next.setTags;
            if (map3 != null) {
                for (Map.Entry next4 : map3.entrySet()) {
                    Set set9 = (Set) next4.getValue();
                    String trim3 = ((String) next4.getKey()).trim();
                    if (!trim3.isEmpty()) {
                        if (set9 == null) {
                            hashSet = new HashSet();
                        } else {
                            hashSet = new HashSet(set9);
                        }
                        hashMap3.put(trim3, hashSet);
                        hashMap2.remove(trim3);
                        hashMap.remove(trim3);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        if (!hashMap3.isEmpty()) {
            arrayList.add(new TagGroupsMutation((Map<String, Set<String>>) null, (Map<String, Set<String>>) null, hashMap3));
        }
        if (!hashMap.isEmpty() || !hashMap2.isEmpty()) {
            arrayList.add(new TagGroupsMutation(hashMap, hashMap2, (Map<String, Set<String>>) null));
        }
        return arrayList;
    }

    @NonNull
    public static List<TagGroupsMutation> fromJsonList(@NonNull JsonList jsonList) {
        ArrayList arrayList = new ArrayList();
        Iterator<JsonValue> it = jsonList.iterator();
        while (it.hasNext()) {
            arrayList.add(fromJsonValue(it.next()));
        }
        return arrayList;
    }

    @NonNull
    public static TagGroupsMutation fromJsonValue(@NonNull JsonValue jsonValue) {
        JsonMap optMap = jsonValue.optMap();
        return new TagGroupsMutation(d.a(optMap.opt(ProductAction.ACTION_ADD)), d.a(optMap.opt("remove")), d.a(optMap.opt(AttributeMutation.ATTRIBUTE_ACTION_SET)));
    }

    @NonNull
    public static TagGroupsMutation newAddTagsMutation(@NonNull String str, @NonNull Set<String> set) {
        HashMap hashMap = new HashMap();
        hashMap.put(str, new HashSet(set));
        return new TagGroupsMutation(hashMap, (Map<String, Set<String>>) null, (Map<String, Set<String>>) null);
    }

    @NonNull
    public static TagGroupsMutation newRemoveTagsMutation(@NonNull String str, @NonNull Set<String> set) {
        HashMap hashMap = new HashMap();
        hashMap.put(str, new HashSet(set));
        return new TagGroupsMutation((Map<String, Set<String>>) null, hashMap, (Map<String, Set<String>>) null);
    }

    @NonNull
    public static TagGroupsMutation newSetTagsMutation(@NonNull String str, @NonNull Set<String> set) {
        HashMap hashMap = new HashMap();
        hashMap.put(str, new HashSet(set));
        return new TagGroupsMutation((Map<String, Set<String>>) null, (Map<String, Set<String>>) null, hashMap);
    }

    public void apply(@NonNull Map<String, Set<String>> map) {
        Map<String, Set<String>> map2 = this.addTags;
        if (map2 != null) {
            for (Map.Entry next : map2.entrySet()) {
                Set set = map.get(next.getKey());
                if (set == null) {
                    set = new HashSet();
                    map.put((String) next.getKey(), set);
                }
                set.addAll((Collection) next.getValue());
            }
        }
        Map<String, Set<String>> map3 = this.removeTags;
        if (map3 != null) {
            for (Map.Entry next2 : map3.entrySet()) {
                Set set2 = map.get(next2.getKey());
                if (set2 != null) {
                    set2.removeAll((Collection) next2.getValue());
                }
            }
        }
        Map<String, Set<String>> map4 = this.setTags;
        if (map4 != null) {
            for (Map.Entry next3 : map4.entrySet()) {
                map.put((String) next3.getKey(), (Set) next3.getValue());
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TagGroupsMutation tagGroupsMutation = (TagGroupsMutation) obj;
        Map<String, Set<String>> map = this.addTags;
        if (map == null ? tagGroupsMutation.addTags != null : !map.equals(tagGroupsMutation.addTags)) {
            return false;
        }
        Map<String, Set<String>> map2 = this.removeTags;
        if (map2 == null ? tagGroupsMutation.removeTags != null : !map2.equals(tagGroupsMutation.removeTags)) {
            return false;
        }
        Map<String, Set<String>> map3 = this.setTags;
        Map<String, Set<String>> map4 = tagGroupsMutation.setTags;
        if (map3 != null) {
            return map3.equals(map4);
        }
        if (map4 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int i11;
        Map<String, Set<String>> map = this.addTags;
        int i12 = 0;
        if (map != null) {
            i10 = map.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = i10 * 31;
        Map<String, Set<String>> map2 = this.removeTags;
        if (map2 != null) {
            i11 = map2.hashCode();
        } else {
            i11 = 0;
        }
        int i14 = (i13 + i11) * 31;
        Map<String, Set<String>> map3 = this.setTags;
        if (map3 != null) {
            i12 = map3.hashCode();
        }
        return i14 + i12;
    }

    @NonNull
    public JsonValue toJsonValue() {
        JsonMap.Builder newBuilder = JsonMap.newBuilder();
        Map<String, Set<String>> map = this.addTags;
        if (map != null && !map.isEmpty()) {
            newBuilder.put(ProductAction.ACTION_ADD, (JsonSerializable) JsonValue.wrapOpt(this.addTags));
        }
        Map<String, Set<String>> map2 = this.removeTags;
        if (map2 != null && !map2.isEmpty()) {
            newBuilder.put("remove", (JsonSerializable) JsonValue.wrapOpt(this.removeTags));
        }
        Map<String, Set<String>> map3 = this.setTags;
        if (map3 != null && !map3.isEmpty()) {
            newBuilder.put(AttributeMutation.ATTRIBUTE_ACTION_SET, (JsonSerializable) JsonValue.wrapOpt(this.setTags));
        }
        return newBuilder.build().toJsonValue();
    }

    public String toString() {
        return "TagGroupsMutation{addTags=" + this.addTags + ", removeTags=" + this.removeTags + ", setTags=" + this.setTags + '}';
    }
}
