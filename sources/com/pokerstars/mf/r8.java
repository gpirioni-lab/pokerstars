package com.pokerstars.mf;

import android.os.Build;
import android.util.Patterns;
import androidx.annotation.VisibleForTesting;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.json.matchers.VersionMatcher;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import zf.b;
import zf.l;
import zf.o;

public final class r8 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final r8 f31626a = new r8();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<o> f31627b = q.e(new l());

    public static final class a<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.a(Integer.valueOf(w1.r((JsonElement) t10, VersionMatcher.ALTERNATE_VERSION_KEY, 0)), Integer.valueOf(w1.r((JsonElement) t11, VersionMatcher.ALTERNATE_VERSION_KEY, 0)));
        }
    }

    private r8() {
    }

    private final boolean a(JsonObject jsonObject) {
        JsonArray n10 = w1.n(jsonObject, "urls");
        if (n10.size() == 0) {
            return false;
        }
        Iterator<JsonElement> it = n10.iterator();
        while (it.hasNext()) {
            if (Patterns.WEB_URL.matcher(r.L(w1.O(it.next(), ""), StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, "%20", false, 4, (Object) null)).matches()) {
                return true;
            }
        }
        return false;
    }

    public static final int b(JsonObject jsonObject) {
        w.a aVar = w.f31748c;
        if (!aVar.r()) {
            return 0;
        }
        JsonObject c10 = f31626a.c(jsonObject);
        if (g(c10, aVar.k(), aVar.i())) {
            return 1;
        }
        if (f(c10, aVar.i())) {
            return 2;
        }
        return 0;
    }

    private final JsonObject c(JsonObject jsonObject) {
        return d(jsonObject, w.f31753h, Build.VERSION.SDK_INT);
    }

    @NotNull
    public static final List<URL> e(JsonObject jsonObject) {
        ArrayList arrayList = new ArrayList();
        r8 r8Var = f31626a;
        JsonObject c10 = r8Var.c(jsonObject);
        if (r8Var.a(c10)) {
            Iterator<JsonElement> it = w1.n(c10, "urls").iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(new URL(w1.O(it.next(), "")));
                } catch (MalformedURLException unused) {
                }
            }
        }
        return arrayList;
    }

    @VisibleForTesting
    public static final boolean f(@NotNull JsonObject jsonObject, int i10) {
        if (!f31626a.a(jsonObject) || w1.r(jsonObject, "cutoff", 0) <= i10) {
            return false;
        }
        return true;
    }

    @VisibleForTesting
    public static final boolean g(@NotNull JsonObject jsonObject, boolean z10, int i10) {
        if (f31626a.a(jsonObject)) {
            int r10 = w1.r(jsonObject, "cutoff", 0);
            if (i10 < w1.r(jsonObject, "build", w.f31748c.i())) {
                if (i10 >= r10) {
                    return true;
                }
                return z10;
            }
        }
        return false;
    }

    public static final void h(@NotNull JsonObject jsonObject) {
        b.f40949a.n(jsonObject, f31627b);
    }

    @NotNull
    @VisibleForTesting
    public final JsonObject d(JsonObject jsonObject, @NotNull String str, int i10) {
        JsonObject u10 = w1.u(jsonObject, str);
        JsonArray H = w1.H(u10.get("apis"));
        int size = H.size();
        JsonObject jsonObject2 = null;
        int i11 = 0;
        for (Object next : z.L0(H, new a())) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.t();
            }
            JsonElement jsonElement = (JsonElement) next;
            if (jsonObject2 == null) {
                if (i10 <= w1.r(jsonElement, VersionMatcher.ALTERNATE_VERSION_KEY, 0)) {
                    jsonObject2 = w1.u(jsonElement, "sh");
                } else if (i11 == size - 1 && i10 > w1.r(jsonElement, VersionMatcher.ALTERNATE_VERSION_KEY, 0)) {
                    jsonObject2 = w1.u(jsonElement, "sh");
                }
            }
            i11 = i12;
        }
        if (jsonObject2 == null) {
            return w1.u(u10, "sh");
        }
        return jsonObject2;
    }
}
