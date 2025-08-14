package com.fasterxml.jackson.core.util;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class m {

    /* renamed from: a  reason: collision with root package name */
    private final Object f9383a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Map<SoftReference<a>, Boolean> f9384b = new ConcurrentHashMap();

    /* renamed from: c  reason: collision with root package name */
    private final ReferenceQueue<a> f9385c = new ReferenceQueue<>();

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final m f9386a = new m();
    }

    m() {
    }

    public static m a() {
        return a.f9386a;
    }

    private void b() {
        while (true) {
            SoftReference softReference = (SoftReference) this.f9385c.poll();
            if (softReference != null) {
                this.f9384b.remove(softReference);
            } else {
                return;
            }
        }
    }

    public SoftReference<a> c(a aVar) {
        SoftReference<a> softReference = new SoftReference<>(aVar, this.f9385c);
        this.f9384b.put(softReference, Boolean.TRUE);
        b();
        return softReference;
    }
}
