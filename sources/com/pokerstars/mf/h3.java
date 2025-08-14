package com.pokerstars.mf;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class h3 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h3 f31218a = new h3();

    private h3() {
    }

    private final List<String> a() {
        String[] split = TextUtils.split(f4.f31157e.a().r("mfprefs_new_featured_games"), ";");
        return new ArrayList(r.m(Arrays.copyOf(split, split.length)));
    }

    public static final void b(@NotNull j3 j3Var) {
        List<String> f10 = j3Var.f();
        h3 h3Var = f31218a;
        if (!Intrinsics.a(h3Var.a(), f10)) {
            h3Var.c(f10);
        }
    }

    private final void c(List<String> list) {
        String join = TextUtils.join(";", list);
        f4 a10 = f4.f31157e.a();
        a10.C("mfprefs_new_featured_games", join);
        a10.z("mfprefs_show_new_featured_games", true);
    }
}
