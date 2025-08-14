package com.pokerstars.mf;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class f3 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final f3 f31155a = new f3();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f31156b = new ArrayList();

    private f3() {
    }

    public static final void b(@NotNull List<o3> list) {
        f31156b.clear();
        ArrayList<String> e10 = f31155a.e(false);
        for (o3 c10 : list) {
            c(c10);
        }
        List<String> list2 = f31156b;
        list2.addAll(e10);
        f31155a.g(list2);
    }

    public static final void c(@NotNull o3 o3Var) {
        T t10;
        String E = o3Var.E();
        if (E != null) {
            Iterator<T> it = d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    t10 = null;
                    break;
                }
                t10 = it.next();
                if (Intrinsics.a((String) t10, E)) {
                    break;
                }
            }
            if (((String) t10) == null) {
                List<String> list = f31156b;
                list.add(E);
                f31155a.g(list);
            }
        }
    }

    @NotNull
    public static final ArrayList<String> d() {
        return f31155a.e(true);
    }

    private final ArrayList<String> e(boolean z10) {
        String[] split = TextUtils.split(f4.f31157e.a().r("mfprefs_my_games"), ";");
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(Arrays.copyOf(split, split.length)));
        if (arrayList.size() == 0) {
            arrayList = f();
        }
        if (z10) {
            return s1.M(arrayList);
        }
        return arrayList;
    }

    private final ArrayList<String> f() {
        ArrayList<String> g22 = MfLobbyService.n1().g2("my_games");
        g(g22);
        return g22;
    }

    private final void g(List<String> list) {
        f4.f31157e.a().C("mfprefs_my_games", TextUtils.join(";", list));
    }

    public final void a(@NotNull o3 o3Var) {
        ArrayList<String> e10 = e(false);
        int indexOf = e10.indexOf(o3Var.E());
        if (indexOf == -1) {
            e10.add(0, o3Var.E());
            g(e10);
        } else if (indexOf != 0) {
            e10.remove(o3Var.E());
            e10.add(0, o3Var.E());
            g(e10);
        }
    }
}
