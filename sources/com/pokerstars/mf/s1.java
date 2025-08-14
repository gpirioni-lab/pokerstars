package com.pokerstars.mf;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import ld.f0;
import tf.q;
import we.f1;
import we.p1;
import we.z;

public final class s1 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, JsonArray> f31640a = new HashMap();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<String, Set<String>> f31641b = new HashMap();
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private static final HashMap<String, o3> f31642c = new LinkedHashMap();
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<String, LinkedHashSet<String>> f31643d = new LinkedHashMap();
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private static final Map<String, String> f31644e = new HashMap();
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private static final Map<String, Integer> f31645f = new ConcurrentHashMap();
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private static final Map<j3, Set<o3>> f31646g = new LinkedHashMap();

    /* renamed from: h  reason: collision with root package name */
    private static boolean f31647h = false;

    /* renamed from: i  reason: collision with root package name */
    private static final Runnable f31648i = new p1();

    /* renamed from: j  reason: collision with root package name */
    private static final t6 f31649j = new a();

    class a extends t6 {
        a() {
        }

        public void H(@NonNull String str) {
            s1.N();
        }

        public void J() {
            s1.N();
        }
    }

    private s1() {
    }

    public static boolean A(@NonNull String str, @NonNull String str2) {
        boolean z10;
        HashMap<String, LinkedHashSet<String>> hashMap = f31643d;
        synchronized (hashMap) {
            Collection collection = hashMap.get(str);
            if (collection == null || !collection.contains(str2)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean B() {
        return f31647h;
    }

    public static boolean C(@Nullable o3 o3Var) {
        boolean z10;
        boolean z11;
        boolean z12;
        s3 d10;
        String b10;
        boolean z13;
        boolean z14 = true;
        if (o3Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (o3Var.k() != 999) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (MfRAMService.R1().B3() || !k1.LEGAL_AGE_REQUIREMENT.on()) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (z12 && (d10 = s3.d(MfLobbyService.n1().p1())) != null && o3Var.o().p(d10.c()) && ((b10 = d10.b()) == null || b10.equalsIgnoreCase(q.l().o()))) {
                z10 = false;
            }
        }
        if (z10) {
            boolean c32 = MfRAMService.R1().c3();
            if (o3Var.e() == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!c32 && z11) {
                z14 = false;
            }
            z10 = z14;
        }
        if (z10 && k1.CANADA_FIX.on() && b2.B()) {
            JsonArray O0 = MfLobbyService.n1().O0();
            for (int i10 = 0; i10 < O0.size(); i10++) {
                if (O0.get(i10).getAsLong() == o3Var.k()) {
                    return false;
                }
            }
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String D() {
        return "Mf - Clearing games cache. One should not be seeing this message very often.";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit E() {
        if (!MfRAMService.R1().O4()) {
            return null;
        }
        ke.a.f26474a.c();
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void F() {
        if (MfRAMService.R1().O4()) {
            g();
            t1.f31678a.j();
        }
    }

    private static boolean G(@NonNull String str, @NonNull o3 o3Var) {
        for (String lowerCase : o3Var.K()) {
            if (lowerCase.toLowerCase(Locale.ROOT).contains(str)) {
                return true;
            }
        }
        return false;
    }

    private static boolean H(@NonNull String str, @NonNull j3 j3Var) {
        return str.equals(p1.w(MfLobbyService.n1().V0(j3Var.a())));
    }

    private static boolean I(@NonNull String str, @NonNull o3 o3Var) {
        return o3Var.y().contains(str);
    }

    private static boolean J(@NonNull String str, @NonNull o3 o3Var) {
        for (String lowerCase : o3Var.o().j()) {
            if (lowerCase.toLowerCase(Locale.ROOT).contains(str)) {
                return true;
            }
        }
        return false;
    }

    public static void K() {
        R();
        P();
    }

    private static JsonObject L(@NonNull JsonObject jsonObject) {
        if (!jsonObject.has("games")) {
            return jsonObject;
        }
        JsonArray n10 = w1.n(jsonObject, "games");
        String z10 = w1.z(jsonObject, "title");
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("data", n10);
        jsonObject2.addProperty("supp", p1.C(z10));
        return jsonObject2;
    }

    @NonNull
    static ArrayList<String> M(@NonNull List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (String p10 : list) {
            o3 p11 = p(p10);
            if (p11 != null) {
                arrayList.add(p11.E());
            }
        }
        return arrayList;
    }

    public static void N() {
        long j10;
        z.b(new q1());
        t1.r(false);
        Handler handler = f0.M;
        Runnable runnable = f31648i;
        handler.removeCallbacks(runnable);
        if (q.l().E0()) {
            j10 = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        } else {
            j10 = 300;
        }
        handler.postDelayed(runnable, j10);
    }

    @NonNull
    public static Map<j3, Set<o3>> O(@NonNull String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MfLobbyService n12 = MfLobbyService.n1();
        List<j3> T = n12.T();
        Set<Map.Entry<j3, LinkedHashSet<String>>> entrySet = u(T).entrySet();
        List<j3> U = n12.U();
        String w10 = p1.w(str);
        for (Map.Entry next : entrySet) {
            j3 j3Var = (j3) next.getKey();
            if (H(w10, j3Var)) {
                for (String p10 : (Set) next.getValue()) {
                    o3 p11 = p(p10);
                    if (p11 != null && I(w10, p11)) {
                        d(linkedHashMap, j3Var, p11, T, U);
                    }
                }
            }
        }
        for (Map.Entry next2 : entrySet) {
            j3 j3Var2 = (j3) next2.getKey();
            if (H(w10, j3Var2)) {
                for (String p12 : (Set) next2.getValue()) {
                    o3 p13 = p(p12);
                    if (p13 != null) {
                        d(linkedHashMap, j3Var2, p13, T, U);
                    }
                }
            }
        }
        for (Map.Entry next3 : entrySet) {
            j3 j3Var3 = (j3) next3.getKey();
            for (String p14 : (Set) next3.getValue()) {
                o3 p15 = p(p14);
                if (p15 != null && I(w10, p15)) {
                    d(linkedHashMap, j3Var3, p15, T, U);
                }
            }
        }
        if (str.length() > 0) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            for (Map.Entry next4 : entrySet) {
                j3 j3Var4 = (j3) next4.getKey();
                for (String p16 : (Set) next4.getValue()) {
                    o3 p17 = p(p16);
                    if (p17 != null && (J(lowerCase, p17) || G(lowerCase, p17))) {
                        d(linkedHashMap, j3Var4, p17, T, U);
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            for (Map.Entry next5 : entrySet) {
                j3 j3Var5 = (j3) next5.getKey();
                for (String p18 : (Set) next5.getValue()) {
                    o3 p19 = p(p18);
                    if (p19 != null) {
                        d(linkedHashMap, j3Var5, p19, T, U);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static void P() {
        HashMap<String, LinkedHashSet<String>> hashMap = f31643d;
        synchronized (hashMap) {
            HashSet<String> hashSet = new HashSet<>(hashMap.keySet());
            f31645f.clear();
            for (String str : hashSet) {
                f31645f.put(str, Integer.valueOf(m(str)));
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x009c, code lost:
        r4 = r3.next();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void Q(@androidx.annotation.NonNull java.lang.String r8, @androidx.annotation.NonNull com.google.gson.JsonObject r9, int r10) {
        /*
            com.google.gson.JsonObject r9 = L(r9)
            java.lang.String r0 = "data"
            com.google.gson.JsonArray r0 = com.pokerstars.mf.w1.n(r9, r0)
            r1 = 0
        L_0x000b:
            if (r1 >= r10) goto L_0x0019
            int r2 = r0.size()
            if (r2 <= r1) goto L_0x0016
            r0.remove((int) r1)
        L_0x0016:
            int r1 = r1 + 1
            goto L_0x000b
        L_0x0019:
            java.util.Map<java.lang.String, com.google.gson.JsonArray> r10 = f31640a
            r10.put(r8, r0)
            com.pokerstars.mf.MfLobbyService r10 = com.pokerstars.mf.MfLobbyService.n1()
            java.util.List r10 = r10.S()
            java.util.List r0 = r(r0)
            S(r0)
            f(r0)
            java.util.Iterator r1 = r10.iterator()
        L_0x0034:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00b7
            java.lang.Object r2 = r1.next()
            com.pokerstars.mf.j3 r2 = (com.pokerstars.mf.j3) r2
            java.lang.String r3 = r2.a()
            java.util.Map<java.lang.String, java.util.Set<java.lang.String>> r4 = f31641b
            java.lang.Object r5 = r4.get(r3)
            java.util.Set r5 = (java.util.Set) r5
            if (r5 != 0) goto L_0x0056
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            r4.put(r3, r5)
        L_0x0056:
            boolean r4 = r2.d(r8, r5)
            if (r4 == 0) goto L_0x0034
            java.lang.String r4 = "supp"
            java.lang.String r4 = com.pokerstars.mf.w1.z(r9, r4)
            if (r4 == 0) goto L_0x007d
            boolean r6 = we.p1.u(r4)
            if (r6 == 0) goto L_0x007d
            java.lang.String r6 = "casino_"
            java.lang.String r7 = ""
            java.lang.String r6 = r3.replace(r6, r7)
            boolean r6 = r8.contains(r6)
            if (r6 == 0) goto L_0x007d
            java.util.Map<java.lang.String, java.lang.String> r6 = f31644e
            r6.put(r3, r4)
        L_0x007d:
            e(r0, r2)
            r5.add(r8)
            java.lang.String r4 = "player_recent_games"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x008e
            com.pokerstars.mf.f3.b(r0)
        L_0x008e:
            java.util.List r3 = r2.e(r8)
            java.util.Iterator r3 = r3.iterator()
        L_0x0096:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0034
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.util.Map<java.lang.String, com.google.gson.JsonArray> r6 = f31640a
            java.lang.Object r6 = r6.get(r4)
            com.google.gson.JsonArray r6 = (com.google.gson.JsonArray) r6
            if (r6 == 0) goto L_0x0034
            java.util.List r6 = r(r6)
            e(r6, r2)
            r5.add(r4)
            goto L_0x0096
        L_0x00b7:
            java.util.Iterator r8 = r10.iterator()
        L_0x00bb:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x00dc
            java.lang.Object r9 = r8.next()
            com.pokerstars.mf.j3 r9 = (com.pokerstars.mf.j3) r9
            java.lang.String r10 = r9.a()
            java.util.HashMap<java.lang.String, java.util.LinkedHashSet<java.lang.String>> r0 = f31643d
            java.lang.Object r10 = r0.get(r10)
            java.util.LinkedHashSet r10 = (java.util.LinkedHashSet) r10
            monitor-enter(r0)
            r9.i(r10)     // Catch:{ all -> 0x00d9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00d9 }
            goto L_0x00bb
        L_0x00d9:
            r8 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00d9 }
            throw r8
        L_0x00dc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.s1.Q(java.lang.String, com.google.gson.JsonObject, int):void");
    }

    private static void R() {
        Map<j3, Set<o3>> w10 = w();
        Map<j3, Set<o3>> map = f31646g;
        synchronized (map) {
            map.putAll(w10);
        }
    }

    private static void S(@NonNull List<o3> list) {
        s0 i10 = s0.i();
        for (o3 next : list) {
            if (next.P()) {
                String E = next.E();
                if (p1.u(E)) {
                    i10.h(next.s(), E);
                }
            }
        }
    }

    public static void T() {
        ArrayList<String> L1 = MfRAMService.R1().L1();
        boolean z10 = false;
        for (o3 next : l().values()) {
            if (next.F && !L1.contains(next.E())) {
                next.F = false;
            } else if (!next.F && L1.contains(next.E())) {
                next.F = true;
            }
            z10 = true;
        }
        if (z10) {
            f31647h = true;
            MfRAMService.R1().L5();
        }
    }

    private static void d(@NonNull Map<j3, Set<o3>> map, @NonNull j3 j3Var, @NonNull o3 o3Var, @NonNull List<j3> list, @NonNull List<j3> list2) {
        boolean z10;
        Iterator<j3> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            j3 next = it.next();
            if (!next.equals(j3Var)) {
                Set set = map.get(next);
                if (set != null && set.contains(o3Var)) {
                    z10 = true;
                    break;
                }
            } else {
                break;
            }
        }
        z10 = false;
        if (!z10 || list2.contains(j3Var)) {
            Set set2 = map.get(j3Var);
            if (set2 == null) {
                set2 = new LinkedHashSet();
                map.put(j3Var, set2);
            }
            set2.add(o3Var);
        }
    }

    private static void e(@NonNull List<o3> list, @NonNull j3 j3Var) {
        String a10 = j3Var.a();
        for (o3 next : list) {
            String E = next.E();
            if (p1.u(E) && j3Var.c(next)) {
                HashMap<String, LinkedHashSet<String>> hashMap = f31643d;
                synchronized (hashMap) {
                    LinkedHashSet linkedHashSet = hashMap.get(a10);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                        hashMap.put(a10, linkedHashSet);
                    }
                    linkedHashSet.add(E);
                }
            }
        }
    }

    private static void f(List<o3> list) {
        for (o3 next : list) {
            String E = next.E();
            if (p1.u(E)) {
                HashMap<String, o3> hashMap = f31642c;
                synchronized (hashMap) {
                    hashMap.put(E.toLowerCase(Locale.US), next);
                }
            }
        }
    }

    public static synchronized void g() {
        Class<s1> cls = s1.class;
        synchronized (cls) {
            a3.f30956a.e(cls, new r1());
            f31640a.clear();
            f31641b.clear();
            HashMap<String, o3> hashMap = f31642c;
            synchronized (hashMap) {
                hashMap.clear();
            }
            HashMap<String, LinkedHashSet<String>> hashMap2 = f31643d;
            synchronized (hashMap2) {
                hashMap2.clear();
            }
            Map<j3, Set<o3>> map = f31646g;
            synchronized (map) {
                map.clear();
            }
        }
    }

    public static void h(@NonNull String str) {
        Map<String, JsonArray> map = f31640a;
        map.remove("query." + str);
        f31641b.remove(str);
        f31643d.remove(str);
    }

    public static boolean i(@NonNull String str) {
        return f31640a.containsKey(str);
    }

    public static int j(String str) {
        Integer num = f31645f.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @NonNull
    public static ArrayList<String> k(@NonNull String str) {
        ArrayList<String> arrayList;
        HashMap<String, LinkedHashSet<String>> hashMap = f31643d;
        synchronized (hashMap) {
            if (hashMap.isEmpty() || hashMap.get(str) == null) {
                arrayList = new ArrayList<>();
            } else {
                arrayList = new ArrayList<>(hashMap.get(str));
            }
        }
        return arrayList;
    }

    private static HashMap<String, o3> l() {
        HashMap<String, o3> hashMap;
        HashMap<String, o3> hashMap2 = f31642c;
        synchronized (hashMap2) {
            hashMap = new HashMap<>(hashMap2);
        }
        return hashMap;
    }

    public static int m(String str) {
        if ("my_games".equals(str)) {
            return f3.d().size();
        }
        LinkedHashSet<String> t10 = t(str);
        if (t10 != null) {
            return t10.size();
        }
        return 0;
    }

    @Nullable
    public static String n(@NonNull String str) {
        HashMap<String, o3> l10 = l();
        String[] F = p1.F(str.replace("_", "-"), "-");
        if (F.length != 2) {
            return null;
        }
        long b10 = f1.b(F[0], -1);
        long b11 = f1.b(F[1], -1);
        if (b10 < 0 || b11 < 0) {
            return null;
        }
        for (o3 next : l10.values()) {
            if (next.k() == b10 && next.H() == b11) {
                return next.E();
            }
        }
        return null;
    }

    @Nullable
    public static String o(@NonNull String str) {
        String str2;
        o3 next;
        HashMap<String, o3> l10 = l();
        String replaceAll = str.replaceAll("[^\\w_]", "");
        Iterator<o3> it = l10.values().iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                return null;
            }
            next = it.next();
            if (next.o().k() != null) {
                str2 = next.o().k().replaceAll("[^\\w_]", "");
            }
        } while (!replaceAll.equalsIgnoreCase(str2));
        return next.E();
    }

    @Nullable
    public static o3 p(@NonNull String str) {
        return f31642c.get(str.toLowerCase(Locale.US));
    }

    /* JADX WARNING: Removed duplicated region for block: B:1:0x0009 A[LOOP:0: B:1:0x0009->B:4:0x0019, LOOP_START, PHI: r1 
      PHI: (r1v1 com.pokerstars.mf.o3) = (r1v0 com.pokerstars.mf.o3), (r1v5 com.pokerstars.mf.o3) binds: [B:0:0x0000, B:4:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.pokerstars.mf.o3 q(long r0, long r2) {
        /*
            java.util.LinkedHashSet r0 = y(r0, r2)
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x0009:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x001b
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.pokerstars.mf.o3 r1 = p(r1)
            if (r1 == 0) goto L_0x0009
        L_0x001b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.s1.q(long, long):com.pokerstars.mf.o3");
    }

    private static List<o3> r(@NonNull JsonArray jsonArray) {
        LinkedList linkedList = new LinkedList();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (next.isJsonObject()) {
                for (o3 next2 : new m3(w1.L(next)).l()) {
                    if (C(next2)) {
                        linkedList.add(next2);
                    }
                }
            }
        }
        return linkedList;
    }

    @Nullable
    public static String s(@NonNull String str) {
        return f31644e.get(str);
    }

    @Nullable
    private static LinkedHashSet<String> t(String str) {
        LinkedHashSet<String> linkedHashSet;
        HashMap<String, LinkedHashSet<String>> hashMap = f31643d;
        synchronized (hashMap) {
            linkedHashSet = hashMap.get(str);
            if (linkedHashSet != null) {
                linkedHashSet = new LinkedHashSet<>(linkedHashSet);
            }
        }
        return linkedHashSet;
    }

    @NonNull
    private static Map<j3, LinkedHashSet<String>> u(@NonNull List<j3> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (j3 next : list) {
            linkedHashMap.put(next, v(next.a()));
        }
        return linkedHashMap;
    }

    @NonNull
    private static LinkedHashSet<String> v(@NonNull String str) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        str.hashCode();
        if (str.equals("free_spin_bonuses")) {
            for (o3 next : l().values()) {
                if (next.F) {
                    linkedHashSet.add(next.E());
                }
            }
        } else if (!str.equals("my_games")) {
            LinkedHashSet<String> t10 = t(str);
            if (t10 != null && !t10.isEmpty()) {
                linkedHashSet.addAll(t10);
            }
        } else {
            linkedHashSet.addAll(f3.d());
        }
        return linkedHashSet;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0042, code lost:
        if (r1.hasNext() == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0044, code lost:
        r2 = r1.next();
        r4 = new java.util.LinkedHashSet(32, 0.75f);
        r0.put((com.pokerstars.mf.j3) r2.getKey(), r4);
        r2 = ((java.util.Set) r2.getValue()).iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x006a, code lost:
        if (r2.hasNext() == false) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x006c, code lost:
        r3 = p((java.lang.String) r2.next());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0076, code lost:
        if (r3 == null) goto L_0x0066;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0078, code lost:
        r4.add(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x007c, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0011, code lost:
        r0 = new java.util.LinkedHashMap();
        r1 = com.pokerstars.mf.MfLobbyService.n1().S();
        r2 = u(r1);
        new com.pokerstars.mf.z0().a(r2);
        r2.putAll(new com.pokerstars.mf.z0().d(r1, r2));
        r1 = r2.entrySet().iterator();
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.Map<com.pokerstars.mf.j3, java.util.Set<com.pokerstars.mf.o3>> w() {
        /*
            java.util.Map<com.pokerstars.mf.j3, java.util.Set<com.pokerstars.mf.o3>> r0 = f31646g
            monitor-enter(r0)
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x007d }
            if (r1 != 0) goto L_0x0010
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap     // Catch:{ all -> 0x007d }
            r1.<init>(r0)     // Catch:{ all -> 0x007d }
            monitor-exit(r0)     // Catch:{ all -> 0x007d }
            return r1
        L_0x0010:
            monitor-exit(r0)     // Catch:{ all -> 0x007d }
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.pokerstars.mf.MfLobbyService r1 = com.pokerstars.mf.MfLobbyService.n1()
            java.util.List r1 = r1.S()
            java.util.Map r2 = u(r1)
            com.pokerstars.mf.z0 r3 = new com.pokerstars.mf.z0
            r3.<init>()
            r3.a(r2)
            com.pokerstars.mf.z0 r3 = new com.pokerstars.mf.z0
            r3.<init>()
            java.util.Map r1 = r3.d(r1, r2)
            r2.putAll(r1)
            java.util.Set r1 = r2.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x003e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x007c
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            com.pokerstars.mf.j3 r3 = (com.pokerstars.mf.j3) r3
            java.lang.Object r2 = r2.getValue()
            java.util.Set r2 = (java.util.Set) r2
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r5 = 32
            r6 = 1061158912(0x3f400000, float:0.75)
            r4.<init>(r5, r6)
            r0.put(r3, r4)
            java.util.Iterator r2 = r2.iterator()
        L_0x0066:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x003e
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            com.pokerstars.mf.o3 r3 = p(r3)
            if (r3 == 0) goto L_0x0066
            r4.add(r3)
            goto L_0x0066
        L_0x007c:
            return r0
        L_0x007d:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x007d }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.s1.w():java.util.Map");
    }

    @NonNull
    public static LinkedHashSet<o3> x(String str) {
        o3 p10;
        LinkedHashSet<String> v10 = v(str);
        LinkedHashSet<o3> linkedHashSet = new LinkedHashSet<>(v10.size());
        Iterator<String> it = v10.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!(next == null || (p10 = p(next)) == null)) {
                linkedHashSet.add(p10);
            }
        }
        return linkedHashSet;
    }

    @NonNull
    public static LinkedHashSet<String> y(long j10, long j11) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        for (Map.Entry<String, o3> value : l().entrySet()) {
            o3 o3Var = (o3) value.getValue();
            if (!o3Var.A() && ((0 == j11 || o3Var.H() == j11) && o3Var.k() == j10 && p1.u(o3Var.E()))) {
                linkedHashSet.add(o3Var.E());
            }
        }
        return linkedHashSet;
    }

    @NonNull
    public static ArrayList<o3> z(@NonNull Collection<String> collection) {
        ArrayList<o3> arrayList = new ArrayList<>();
        for (String p10 : collection) {
            o3 p11 = p(p10);
            if (p11 != null) {
                arrayList.add(p11);
            }
        }
        return arrayList;
    }
}
