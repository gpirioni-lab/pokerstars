package com.urbanairship;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.h;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Fonts {

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f36244d = {"serif", "sans-serif", "sans-serif-light", "sans-serif-condensed", "sans-serif-thin", "sans-serif-medium"};

    /* renamed from: e  reason: collision with root package name */
    private static final String[] f36245e = {"sans-serif-medium", "sans-serif-black", "cursive", "casual"};

    /* renamed from: f  reason: collision with root package name */
    private static final String[] f36246f = {"sans-serif-smallcaps", "serif-monospace", StyleConstants.SystemFontNames.MONOSPACE};
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: g  reason: collision with root package name */
    private static Fonts f36247g;

    /* renamed from: a  reason: collision with root package name */
    private final Set<String> f36248a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Typeface> f36249b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Context f36250c;

    private Fonts(@NonNull Context context) {
        HashSet hashSet = new HashSet();
        this.f36248a = hashSet;
        this.f36250c = context.getApplicationContext();
        Collections.addAll(hashSet, f36244d);
        Collections.addAll(hashSet, f36245e);
        if (Build.VERSION.SDK_INT >= 23) {
            Collections.addAll(hashSet, f36246f);
        }
    }

    @NonNull
    public static Fonts shared(@NonNull Context context) {
        synchronized (Fonts.class) {
            if (f36247g == null) {
                f36247g = new Fonts(context);
            }
        }
        return f36247g;
    }

    public synchronized void addFontFamily(@NonNull String str, @NonNull Typeface typeface) {
        this.f36249b.put(str, typeface);
    }

    @Nullable
    public synchronized Typeface getFontFamily(@NonNull String str) {
        if (this.f36249b.containsKey(str)) {
            return this.f36249b.get(str);
        }
        int identifier = this.f36250c.getResources().getIdentifier(str, StyleConstants.PropertyNames.FONT, this.f36250c.getPackageName());
        if (identifier != 0) {
            try {
                Typeface h10 = h.h(this.f36250c, identifier);
                if (h10 != null) {
                    this.f36249b.put(str, h10);
                    return h10;
                }
            } catch (Resources.NotFoundException e10) {
                UALog.e(e10, "Unable to load font from resources: %s", str);
            }
        }
        if (!isSystemFont(str)) {
            return null;
        }
        Typeface create = Typeface.create(str, 0);
        this.f36249b.put(str, create);
        return create;
    }

    public boolean isSystemFont(@NonNull String str) {
        return this.f36248a.contains(str);
    }
}
