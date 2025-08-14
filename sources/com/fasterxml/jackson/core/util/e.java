package com.fasterxml.jackson.core.util;

import com.plaid.internal.f;
import java.util.concurrent.ConcurrentHashMap;

public final class e extends ConcurrentHashMap<String, String> {

    /* renamed from: b  reason: collision with root package name */
    public static final e f9357b = new e();
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    private final Object f9358a = new Object();

    private e() {
        super(f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE, 0.8f, 4);
    }

    public String a(String str) {
        String str2 = (String) get(str);
        if (str2 != null) {
            return str2;
        }
        if (size() >= 180) {
            synchronized (this.f9358a) {
                if (size() >= 180) {
                    clear();
                }
            }
        }
        String intern = str.intern();
        put(intern, intern);
        return intern;
    }
}
