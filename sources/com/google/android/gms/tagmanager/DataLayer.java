package com.google.android.gms.tagmanager;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@VisibleForTesting
public class DataLayer {
    @NonNull
    public static final String EVENT_KEY = "event";
    @NonNull
    public static final Object OBJECT_NOT_PRESENT = new Object();
    static final String[] zza = "gtm.lifetime".split("\\.");
    private static final Pattern zzb = Pattern.compile("(\\d+)\\s*([smhd]?)");
    private final ConcurrentHashMap zzc;
    private final Map zzd;
    private final ReentrantLock zze;
    private final LinkedList zzf;
    private final zzaw zzg;
    /* access modifiers changed from: private */
    public final CountDownLatch zzh;

    @VisibleForTesting
    DataLayer() {
        this(new zzar());
    }

    @VisibleForTesting
    @NonNull
    public static List<Object> listOf(@NonNull Object... objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object add : objArr) {
            arrayList.add(add);
        }
        return arrayList;
    }

    @VisibleForTesting
    @NonNull
    public static Map<String, Object> mapOf(@NonNull Object... objArr) {
        if ((objArr.length & 1) == 0) {
            HashMap hashMap = new HashMap();
            int i10 = 0;
            while (i10 < objArr.length) {
                String str = objArr[i10];
                if (str instanceof String) {
                    hashMap.put(str, objArr[i10 + 1]);
                    i10 += 2;
                } else {
                    throw new IllegalArgumentException("key is not a string: ".concat(String.valueOf(str)));
                }
            }
            return hashMap;
        }
        throw new IllegalArgumentException("expected even number of key-value pairs");
    }

    private final void zzh(Map map, String str, Collection collection) {
        String str2;
        for (Map.Entry entry : map.entrySet()) {
            int length = str.length();
            String str3 = (String) entry.getKey();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            if (length == 0) {
                str2 = "";
            } else {
                str2 = ".";
            }
            sb2.append(str2);
            sb2.append(str3);
            String sb3 = sb2.toString();
            if (entry.getValue() instanceof Map) {
                zzh((Map) entry.getValue(), sb3, collection);
            } else if (!sb3.equals("gtm.lifetime")) {
                collection.add(new zzat(sb3, entry.getValue()));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void zzi(Map map) {
        Long l10;
        long j10;
        this.zze.lock();
        try {
            this.zzf.offer(map);
            if (this.zze.getHoldCount() == 1) {
                int i10 = 0;
                while (true) {
                    Map map2 = (Map) this.zzf.poll();
                    if (map2 == null) {
                        break;
                    }
                    synchronized (this.zzd) {
                        for (String str : map2.keySet()) {
                            zzf(zza(str, map2.get(str)), this.zzd);
                        }
                    }
                    for (zzau zza2 : this.zzc.keySet()) {
                        zza2.zza(map2);
                    }
                    i10++;
                    if (i10 > 500) {
                        this.zzf.clear();
                        throw new RuntimeException("Seems like an infinite loop of pushing to the data layer");
                    }
                }
            }
            String[] strArr = zza;
            int length = strArr.length;
            Object obj = map;
            int i11 = 0;
            while (true) {
                l10 = null;
                if (i11 >= length) {
                    break;
                }
                String str2 = strArr[i11];
                if (!(obj instanceof Map)) {
                    obj = null;
                    break;
                } else {
                    obj = ((Map) obj).get(str2);
                    i11++;
                }
            }
            if (obj != null) {
                String obj2 = obj.toString();
                Matcher matcher = zzb.matcher(obj2);
                if (!matcher.matches()) {
                    zzdg.zzb.zzb("unknown _lifetime: ".concat(String.valueOf(obj2)));
                } else {
                    try {
                        String group = matcher.group(1);
                        Preconditions.checkNotNull(group);
                        j10 = Long.parseLong(group);
                    } catch (NumberFormatException unused) {
                        Log.w("GoogleTagManager", "illegal number in _lifetime value: ".concat(String.valueOf(obj2)));
                        j10 = 0;
                    }
                    if (j10 <= 0) {
                        zzdg.zzb.zzb("non-positive _lifetime: ".concat(String.valueOf(obj2)));
                    } else {
                        String group2 = matcher.group(2);
                        Preconditions.checkNotNull(group2);
                        if (group2.length() == 0) {
                            l10 = Long.valueOf(j10);
                        } else {
                            char charAt = group2.charAt(0);
                            if (charAt == 'd') {
                                l10 = Long.valueOf(j10 * 86400000);
                            } else if (charAt == 'h') {
                                l10 = Long.valueOf(j10 * 3600000);
                            } else if (charAt == 'm') {
                                l10 = Long.valueOf(j10 * 60000);
                            } else if (charAt != 's') {
                                Log.w("GoogleTagManager", "unknown units in _lifetime: ".concat(String.valueOf(obj2)));
                            } else {
                                l10 = Long.valueOf(j10 * 1000);
                            }
                        }
                    }
                }
            }
            if (l10 != null) {
                ArrayList arrayList = new ArrayList();
                zzh(map, "", arrayList);
                this.zzg.zzc(arrayList, l10.longValue());
            }
            this.zze.unlock();
        } catch (Throwable th2) {
            this.zze.unlock();
            throw th2;
        }
    }

    @Nullable
    public Object get(@NonNull String str) {
        synchronized (this.zzd) {
            Object obj = this.zzd;
            for (String str2 : str.split("\\.")) {
                if (!(obj instanceof Map)) {
                    return null;
                }
                obj = ((Map) obj).get(str2);
                if (obj == null) {
                    return null;
                }
            }
            return obj;
        }
    }

    public void push(@NonNull String str, @Nullable Object obj) {
        push(zza(str, obj));
    }

    public void pushEvent(@NonNull String str, @NonNull Map<String, Object> map) {
        HashMap hashMap = new HashMap(map);
        hashMap.put(EVENT_KEY, str);
        push(hashMap);
    }

    @NonNull
    public String toString() {
        String sb2;
        synchronized (this.zzd) {
            StringBuilder sb3 = new StringBuilder();
            for (Map.Entry entry : this.zzd.entrySet()) {
                sb3.append(String.format("{\n\tKey: %s\n\tValue: %s\n}\n", new Object[]{entry.getKey(), entry.getValue()}));
            }
            sb2 = sb3.toString();
        }
        return sb2;
    }

    /* access modifiers changed from: package-private */
    public final Map zza(String str, @Nullable Object obj) {
        HashMap hashMap = new HashMap();
        String[] split = str.toString().split("\\.");
        int i10 = 0;
        HashMap hashMap2 = hashMap;
        while (true) {
            int length = split.length - 1;
            if (i10 < length) {
                HashMap hashMap3 = new HashMap();
                hashMap2.put(split[i10], hashMap3);
                i10++;
                hashMap2 = hashMap3;
            } else {
                hashMap2.put(split[length], obj);
                return hashMap;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzd(String str) {
        push(str, (Object) null);
        this.zzg.zza(str);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zze(List list, List list2) {
        while (list2.size() < list.size()) {
            list2.add((Object) null);
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            Object obj = list.get(i10);
            if (obj instanceof List) {
                if (!(list2.get(i10) instanceof List)) {
                    list2.set(i10, new ArrayList());
                }
                Object obj2 = list2.get(i10);
                Preconditions.checkNotNull(obj2);
                zze((List) obj, (List) obj2);
            } else if (obj instanceof Map) {
                if (!(list2.get(i10) instanceof Map)) {
                    list2.set(i10, new HashMap());
                }
                Object obj3 = list2.get(i10);
                Preconditions.checkNotNull(obj3);
                zzf((Map) obj, (Map) obj3);
            } else if (obj != OBJECT_NOT_PRESENT) {
                list2.set(i10, obj);
            }
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzf(Map map, Map map2) {
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof List) {
                if (!(map2.get(str) instanceof List)) {
                    map2.put(str, new ArrayList());
                }
                Object obj2 = map2.get(str);
                Preconditions.checkNotNull(obj2);
                zze((List) obj, (List) obj2);
            } else if (obj instanceof Map) {
                if (!(map2.get(str) instanceof Map)) {
                    map2.put(str, new HashMap());
                }
                Object obj3 = map2.get(str);
                Preconditions.checkNotNull(obj3);
                zzf((Map) obj, (Map) obj3);
            } else {
                map2.put(str, obj);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzg(zzau zzau) {
        this.zzc.put(zzau, 0);
    }

    DataLayer(zzaw zzaw) {
        this.zzg = zzaw;
        this.zzc = new ConcurrentHashMap();
        this.zzd = new HashMap();
        this.zze = new ReentrantLock();
        this.zzf = new LinkedList();
        this.zzh = new CountDownLatch(1);
        zzaw.zzb(new zzas(this));
    }

    public void push(@NonNull Map<String, Object> map) {
        try {
            this.zzh.await();
        } catch (InterruptedException unused) {
            Log.w("GoogleTagManager", "DataLayer.push: unexpected InterruptedException");
        }
        zzi(map);
    }
}
