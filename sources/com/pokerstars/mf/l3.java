package com.pokerstars.mf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class l3 extends j3 {

    /* renamed from: f  reason: collision with root package name */
    private static l3 f31326f;

    private l3() {
        super("free_spin_bonuses", false, new ArrayList(), new ArrayList());
    }

    @NonNull
    public static synchronized l3 j() {
        l3 l3Var;
        synchronized (l3.class) {
            if (f31326f == null) {
                f31326f = new l3();
            }
            l3Var = f31326f;
        }
        return l3Var;
    }

    public boolean c(@NonNull o3 o3Var) {
        return o3Var.F;
    }

    @NonNull
    public List<String> f() {
        ArrayList arrayList = new ArrayList();
        for (Set<o3> it : s1.w().values()) {
            for (o3 o3Var : it) {
                if (o3Var.F) {
                    arrayList.add(o3Var.E());
                }
            }
        }
        return arrayList;
    }

    public void i(@Nullable LinkedHashSet<String> linkedHashSet) {
    }
}
