package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.io.JsonStringEncoder;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.lang.ref.SoftReference;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final m f9349a;

    /* renamed from: b  reason: collision with root package name */
    protected static final ThreadLocal<SoftReference<a>> f9350b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    protected static final ThreadLocal<SoftReference<JsonStringEncoder>> f9351c = new ThreadLocal<>();

    static {
        m mVar;
        if (mpsrvConstants.PYRC2LTrue.equals(System.getProperty("com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers"))) {
            mVar = m.a();
        } else {
            mVar = null;
        }
        f9349a = mVar;
    }

    public static byte[] a(String str) {
        return c().a(str);
    }

    public static a b() {
        a aVar;
        SoftReference<a> softReference;
        ThreadLocal<SoftReference<a>> threadLocal = f9350b;
        SoftReference softReference2 = threadLocal.get();
        if (softReference2 == null) {
            aVar = null;
        } else {
            aVar = (a) softReference2.get();
        }
        if (aVar == null) {
            aVar = new a();
            m mVar = f9349a;
            if (mVar != null) {
                softReference = mVar.c(aVar);
            } else {
                softReference = new SoftReference<>(aVar);
            }
            threadLocal.set(softReference);
        }
        return aVar;
    }

    public static JsonStringEncoder c() {
        JsonStringEncoder jsonStringEncoder;
        ThreadLocal<SoftReference<JsonStringEncoder>> threadLocal = f9351c;
        SoftReference softReference = threadLocal.get();
        if (softReference == null) {
            jsonStringEncoder = null;
        } else {
            jsonStringEncoder = (JsonStringEncoder) softReference.get();
        }
        if (jsonStringEncoder != null) {
            return jsonStringEncoder;
        }
        JsonStringEncoder jsonStringEncoder2 = new JsonStringEncoder();
        threadLocal.set(new SoftReference(jsonStringEncoder2));
        return jsonStringEncoder2;
    }

    public static char[] d(String str) {
        return c().b(str);
    }

    public static byte[] e(String str) {
        return c().c(str);
    }
}
