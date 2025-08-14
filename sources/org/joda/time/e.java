package org.joda.time;

import androidx.camera.view.h;
import java.text.DateFormatSymbols;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import po.u;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final a f45271a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile a f45272b;

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicReference<Map<String, f>> f45273c = new AtomicReference<>();

    public interface a {
        long getMillis();
    }

    static class b implements a {
        b() {
        }

        public long getMillis() {
            return System.currentTimeMillis();
        }
    }

    static {
        b bVar = new b();
        f45271a = bVar;
        f45272b = bVar;
    }

    private static Map<String, f> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f fVar = f.f45274b;
        linkedHashMap.put("UT", fVar);
        linkedHashMap.put("UTC", fVar);
        linkedHashMap.put("GMT", fVar);
        j(linkedHashMap, "EST", "America/New_York");
        j(linkedHashMap, "EDT", "America/New_York");
        j(linkedHashMap, "CST", "America/Chicago");
        j(linkedHashMap, "CDT", "America/Chicago");
        j(linkedHashMap, "MST", "America/Denver");
        j(linkedHashMap, "MDT", "America/Denver");
        j(linkedHashMap, "PST", "America/Los_Angeles");
        j(linkedHashMap, "PDT", "America/Los_Angeles");
        return Collections.unmodifiableMap(linkedHashMap);
    }

    public static final long b() {
        return f45272b.getMillis();
    }

    public static final a c(a aVar) {
        return aVar == null ? u.V() : aVar;
    }

    public static final DateFormatSymbols d(Locale locale) {
        try {
            return (DateFormatSymbols) DateFormatSymbols.class.getMethod("getInstance", new Class[]{Locale.class}).invoke((Object) null, new Object[]{locale});
        } catch (Exception unused) {
            return new DateFormatSymbols(locale);
        }
    }

    public static final Map<String, f> e() {
        AtomicReference<Map<String, f>> atomicReference = f45273c;
        Map<String, f> map = atomicReference.get();
        if (map != null) {
            return map;
        }
        Map<String, f> a10 = a();
        if (!h.a(atomicReference, (Object) null, a10)) {
            return atomicReference.get();
        }
        return a10;
    }

    public static final a f(s sVar) {
        if (sVar == null) {
            return u.V();
        }
        a chronology = sVar.getChronology();
        if (chronology == null) {
            return u.V();
        }
        return chronology;
    }

    public static final long g(s sVar) {
        if (sVar == null) {
            return b();
        }
        return sVar.getMillis();
    }

    public static final p h(p pVar) {
        return pVar == null ? p.j() : pVar;
    }

    public static final f i(f fVar) {
        return fVar == null ? f.k() : fVar;
    }

    private static void j(Map<String, f> map, String str, String str2) {
        try {
            map.put(str, f.g(str2));
        } catch (RuntimeException unused) {
        }
    }
}
