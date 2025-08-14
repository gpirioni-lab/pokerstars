package com.liveperson.infra;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import s9.a0;
import u7.c;

public class e implements f {

    /* renamed from: d  reason: collision with root package name */
    private static volatile e f10749d;

    /* renamed from: a  reason: collision with root package name */
    private HashSet<String> f10750a = new HashSet<>();

    /* renamed from: b  reason: collision with root package name */
    private Map<String, Long> f10751b = new ConcurrentHashMap();

    /* renamed from: c  reason: collision with root package name */
    private HashSet<String> f10752c = new HashSet<>();

    private e() {
    }

    public static e b() {
        if (f10749d == null) {
            synchronized (e.class) {
                if (f10749d == null) {
                    f10749d = new e();
                }
            }
        }
        return f10749d;
    }

    public boolean a(String str) {
        return this.f10750a.contains(str);
    }

    public long c(String str) {
        Long l10 = this.f10751b.get(str);
        if (l10 != null) {
            return l10.longValue();
        }
        return -1;
    }

    public boolean d() {
        return !this.f10750a.isEmpty();
    }

    public boolean e(String str) {
        return this.f10752c.contains(str);
    }

    public void f(String str, String str2) {
        boolean z10;
        c cVar = c.f17176a;
        cVar.i("ForegroundService", "register with brand " + str);
        if (TextUtils.isEmpty(str2) || this.f10752c.contains(str2)) {
            z10 = false;
        } else {
            this.f10752c.add(str2);
            z10 = true;
        }
        if (!TextUtils.isEmpty(str) && !this.f10750a.contains(str)) {
            this.f10750a.add(str);
            z10 = true;
        }
        if (z10) {
            this.f10751b.put(str, Long.valueOf(System.currentTimeMillis()));
            Bundle bundle = new Bundle();
            bundle.putString(i.KEY_BRAND_ID, str);
            bundle.putString("target_id", str2);
            bundle.putBoolean("is_foreground", true);
            a0.b("SCREEN_FOREGROUND_ACTION", bundle);
        }
    }

    public void g() {
        h();
    }

    public void h() {
        Iterator<String> it = this.f10750a.iterator();
        while (it.hasNext()) {
            i(it.next());
        }
        Iterator<String> it2 = this.f10752c.iterator();
        while (it2.hasNext()) {
            i(it2.next());
        }
        this.f10750a.clear();
    }

    public void i(String str) {
        c cVar = c.f17176a;
        cVar.i("ForegroundService", "unregister with brand " + str);
        if (!TextUtils.isEmpty(str) && this.f10750a.contains(str)) {
            this.f10750a.remove(str);
            Bundle bundle = new Bundle();
            bundle.putString(i.KEY_BRAND_ID, str);
            bundle.putBoolean("is_foreground", false);
            a0.b("SCREEN_FOREGROUND_ACTION", bundle);
        }
    }

    public void j(String str) {
        c cVar = c.f17176a;
        cVar.i("ForegroundService", "unregister with target " + str);
        if (!TextUtils.isEmpty(str)) {
            this.f10752c.remove(str);
        }
    }
}
