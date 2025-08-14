package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import com.google.gson.JsonObject;
import com.pokerstars.mf.r8;
import com.pokerstars.mf.s8;
import com.pokerstars.mpbba.api.FragmentDelegate;
import jf.u0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class zd extends pb {
    @NotNull
    public static final a D0 = new a((DefaultConstructorMarker) null);
    private JsonObject B0;
    private Integer C0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final zd a(@NotNull String str, String str2, @NotNull String str3) {
            return (zd) fe.k1(new zd(), str, str2, str3);
        }
    }

    @NotNull
    public static final zd Q1(@NotNull String str, String str2, @NotNull String str3) {
        return D0.a(str, str2, str3);
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NotNull FragmentDelegate.DrawerType drawerType) {
        return false;
    }

    /* access modifiers changed from: protected */
    public float J1(boolean z10) {
        return z10 ? 0.8f : 0.55f;
    }

    @NotNull
    public Class<u0> getStateToFinishOnDismiss() {
        return u0.class;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        JsonObject b10 = s8.f31657a.b(requireContext());
        this.B0 = b10;
        this.C0 = Integer.valueOf(r8.b(b10));
    }

    public boolean shouldClose() {
        Integer num = this.C0;
        return num == null || num.intValue() != 2;
    }

    /* access modifiers changed from: protected */
    public boolean x1() {
        Integer num = this.C0;
        return num == null || num.intValue() != 2;
    }
}
