package we;

import android.content.Context;
import android.content.res.Resources;
import android.webkit.URLUtil;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.e1;
import ld.h1;
import org.jetbrains.annotations.NotNull;

public final class c2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c2 f28641a = new c2();

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f28642l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            String arrays = Arrays.toString(e1.f26600a);
            return "Test Version Urls: " + arrays;
        }
    }

    private c2() {
    }

    public static final boolean a(@NotNull List<String> list) {
        for (String isValidUrl : list) {
            if (!URLUtil.isValidUrl(isValidUrl)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean b() {
        boolean z10;
        f4 a10 = f4.f31157e.a();
        int m10 = a10.m("mfprefs_app_version_code");
        if (m10 == 0 || w.f31748c.i() == m10) {
            z10 = false;
        } else {
            z10 = true;
        }
        a10.A("mfprefs_app_version_code", w.f31748c.i());
        return z10;
    }

    @NotNull
    public static final ArrayList<String> c(@NotNull Context context) {
        String[] strArr;
        Resources resources = context.getResources();
        if (w.f31748c.o()) {
            a3.f(a3.f30956a, f28641a, (f) null, (e) null, (f[]) null, a.f28642l, 7, (Object) null);
            strArr = e1.f26600a;
        } else {
            strArr = resources.getStringArray(h1.update_urls);
        }
        return new ArrayList<>(r.m(Arrays.copyOf(strArr, strArr.length)));
    }

    public static final void d(@NotNull Context context) {
    }
}
