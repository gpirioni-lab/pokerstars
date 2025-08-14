package com.pokerstars.mf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import hf.i;
import hf.u0;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class e3 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e3 f31133a = new e3();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static MfDialogServiceDelegate f31134b;

    /* renamed from: c  reason: collision with root package name */
    private static String f31135c;

    public static final class a extends MfDialogServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f31136a;

        a(String str) {
            this.f31136a = str;
        }

        public void c(int i10, @NotNull String str) {
            if (i10 == 109) {
                if (Intrinsics.a(str, "EVENT_LEAVE_ACCEPTED")) {
                    String A = w1.A(MfLobbyService.n1().h2("migrate-success"), "migration", this.f31136a);
                    if (p1.u(A)) {
                        f0.A0().w1(A);
                    }
                }
                if (!Intrinsics.a(str, "EVENT_DIALOG_RESUMED")) {
                    b();
                    e3.f31134b = null;
                }
            }
        }
    }

    private e3() {
    }

    public static final void c(Fragment fragment, @NotNull String str) {
        f31135c = str;
        JsonObject I = u0.I("sn.prompt-migrate-success");
        I.addProperty("caller_id", (Number) 109);
        i.j().g(fragment, I);
        f31134b = new a(str);
    }

    public final String b() {
        return f31135c;
    }
}
