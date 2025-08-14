package com.pokerstars.casinog.fragments;

import com.pokerstars.mpbba.api.FragmentDelegate;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class n1 extends pb {
    @NotNull
    public static final a B0 = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final n1 a(@NotNull String str, String str2, @NotNull String str3) {
            return (n1) fe.l1(new n1(), str, str2, str3, 110);
        }
    }

    @NotNull
    public static final n1 Q1(@NotNull String str, String str2, @NotNull String str3) {
        return B0.a(str, str2, str3);
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NotNull FragmentDelegate.DrawerType drawerType) {
        return false;
    }

    /* access modifiers changed from: protected */
    public float J1(boolean z10) {
        return z10 ? 0.8f : 0.55f;
    }

    public boolean shouldClose() {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean x1() {
        return false;
    }
}
