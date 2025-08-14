package de;

import android.os.Bundle;
import android.view.View;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import vf.r0;

public final class q extends w0 {
    @NotNull

    /* renamed from: w0  reason: collision with root package name */
    public static final a f25084w0 = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final q a(@NotNull String str) {
            q qVar = new q();
            Bundle bundle = new Bundle();
            bundle.putString("payload_key", str);
            bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, "sn.tournament.blinds");
            bundle.putString("ARG_TOURNAMENT_DESC", r0.l2());
            bundle.putBoolean("showRegisterButton", true);
            bundle.putBoolean("ARG_SHOW_OVERLAY", true);
            bundle.putBoolean("ARG_SHOW_MAINTENANCE", true);
            bundle.putBoolean("secondary", true);
            qVar.setArguments(bundle);
            return qVar;
        }
    }

    @NotNull
    public static final q Q1(@NotNull String str) {
        return f25084w0.a(str);
    }

    @NotNull
    public String i0() {
        return "sn.tournament.blinds";
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        y1(true);
    }

    /* access modifiers changed from: protected */
    public void y1(boolean z10) {
        super.y1(z10);
    }
}
