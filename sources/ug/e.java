package ug;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import qg.o;

public class e implements o {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f40060a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final String f40061b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final String f40062c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f40063d;

    /* renamed from: e  reason: collision with root package name */
    private final int f40064e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final String f40065f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final String f40066g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private final Map<String, Object> f40067h;

    public e(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable String str4, int i10, @NonNull String str5, @NonNull String str6) {
        this.f40060a = str;
        this.f40061b = str2;
        this.f40062c = str3;
        this.f40063d = str4;
        this.f40064e = i10;
        this.f40065f = str5;
        this.f40066g = str6;
        HashMap hashMap = new HashMap();
        this.f40067h = hashMap;
        hashMap.put("firstEventId", str);
        hashMap.put("firstEventTimestamp", str2);
        hashMap.put("sessionId", str3);
        hashMap.put("previousSessionId", str4);
        hashMap.put("sessionIndex", Integer.valueOf(i10));
        hashMap.put("userId", str5);
        hashMap.put("storageMechanism", str6);
    }

    @Nullable
    public static e a(@NonNull Map<String, Object> map) {
        Object obj = map.get("firstEventId");
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        Object obj2 = map.get("firstEventTimestamp");
        if (!(obj2 instanceof String)) {
            return null;
        }
        String str2 = (String) obj2;
        Object obj3 = map.get("sessionId");
        if (!(obj3 instanceof String)) {
            return null;
        }
        String str3 = (String) obj3;
        Object obj4 = map.get("previousSessionId");
        if (!(obj4 instanceof String)) {
            obj4 = null;
        }
        String str4 = (String) obj4;
        Object obj5 = map.get("sessionIndex");
        if (!(obj5 instanceof Integer)) {
            return null;
        }
        int intValue = ((Integer) obj5).intValue();
        Object obj6 = map.get("userId");
        if (!(obj6 instanceof String)) {
            return null;
        }
        String str5 = (String) obj6;
        Object obj7 = map.get("storageMechanism");
        if (!(obj7 instanceof String)) {
            return null;
        }
        return new e(str, str2, str3, str4, intValue, str5, (String) obj7);
    }

    @NonNull
    public String b() {
        return this.f40062c;
    }

    public int c() {
        return this.f40064e;
    }

    @NonNull
    public Map<String, Object> d() {
        return this.f40067h;
    }

    @NonNull
    public String e() {
        return this.f40066g;
    }

    @NonNull
    public String f() {
        return this.f40065f;
    }
}
