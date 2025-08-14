package androidx.fragment.app;

import android.view.View;
import androidx.collection.a;
import androidx.core.app.q1;
import androidx.transition.e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class t0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final t0 f5801a;

    /* renamed from: b  reason: collision with root package name */
    public static final v0 f5802b = new u0();

    /* renamed from: c  reason: collision with root package name */
    public static final v0 f5803c;

    static {
        t0 t0Var = new t0();
        f5801a = t0Var;
        f5803c = t0Var.c();
    }

    private t0() {
    }

    public static final void a(@NotNull Fragment fragment, @NotNull Fragment fragment2, boolean z10, @NotNull a<String, View> aVar, boolean z11) {
        q1 q1Var;
        if (z10) {
            q1Var = fragment2.getEnterTransitionCallback();
        } else {
            q1Var = fragment.getEnterTransitionCallback();
        }
        if (q1Var != null) {
            ArrayList arrayList = new ArrayList(aVar.size());
            for (Map.Entry<String, View> value : aVar.entrySet()) {
                arrayList.add((View) value.getValue());
            }
            ArrayList arrayList2 = new ArrayList(aVar.size());
            for (Map.Entry<String, View> key : aVar.entrySet()) {
                arrayList2.add((String) key.getKey());
            }
            if (z11) {
                q1Var.g(arrayList2, arrayList, (List<View>) null);
            } else {
                q1Var.f(arrayList2, arrayList, (List<View>) null);
            }
        }
    }

    public static final String b(@NotNull a<String, String> aVar, @NotNull String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : aVar.entrySet()) {
            if (Intrinsics.a(next.getValue(), str)) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry key : linkedHashMap.entrySet()) {
            arrayList.add((String) key.getKey());
        }
        return (String) z.j0(arrayList);
    }

    private final v0 c() {
        try {
            return e.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void d(@NotNull a<String, String> aVar, @NotNull a<String, View> aVar2) {
        int size = aVar.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!aVar2.containsKey(aVar.m(size))) {
                aVar.k(size);
            }
        }
    }

    public static final void e(@NotNull List<? extends View> list, int i10) {
        for (View visibility : list) {
            visibility.setVisibility(i10);
        }
    }

    public static final boolean f() {
        return (f5802b == null && f5803c == null) ? false : true;
    }
}
