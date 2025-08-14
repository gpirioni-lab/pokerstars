package com.plaid.internal;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.plaid.internal.core.crashreporting.internal.models.Breadcrumb;
import com.plaid.internal.core.crashreporting.internal.models.CrashApiOptions;
import com.plaid.internal.core.crashreporting.internal.models.CrashApiOptionsKt;
import com.plaid.internal.core.crashreporting.internal.models.SentryProject;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class bc {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final o3 f21536a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final v3 f21537b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final c4 f21538c;

    public bc(@NotNull Context context, @NotNull SentryProject sentryProject, @NotNull String str, @NotNull u3 u3Var, @NotNull kd kdVar, @NotNull s3 s3Var, @NotNull t3 t3Var) {
        CrashApiOptions crashOptions = CrashApiOptionsKt.toCrashOptions(sentryProject, context.getResources(), str);
        o3 a10 = new q3(kdVar).a(u3Var.a());
        this.f21536a = a10;
        ((df) a10).a(crashOptions);
        v3 v3Var = new v3(context.getApplicationContext(), crashOptions, s3Var, (r4) null, 8);
        this.f21537b = v3Var;
        c4 c4Var = new c4(context.getApplicationContext(), w3.f23516e.a(context.getApplicationContext(), v3Var), u3Var.a(), crashOptions);
        this.f21538c = c4Var;
        new zb(v3Var, c4Var, t3Var).a();
    }

    public final void a(@NotNull r3 r3Var) {
        Breadcrumb breadcrumb;
        v3 v3Var = this.f21537b;
        if (r3Var instanceof l9) {
            breadcrumb = new Breadcrumb(Breadcrumb.Type.NAVIGATION, r3Var.f23211a, r3Var.a(r3Var.b()), r3Var.c(), (String) null, r3Var.a(), 16, (DefaultConstructorMarker) null);
        } else if (r3Var instanceof s5) {
            Breadcrumb.Type type = Breadcrumb.Type.DEFAULT;
            String c10 = r3Var.c();
            Map<String, String> a10 = r3Var.a();
            int b10 = r3Var.b();
            Map z10 = n0.z(a10);
            z10.put(FirebaseAnalytics.Param.LEVEL, r3Var.a(b10).name());
            breadcrumb = new Breadcrumb(type, r3Var.f23211a, r3Var.a(r3Var.b()), c10, (String) null, z10, 16, (DefaultConstructorMarker) null);
        } else {
            throw new r();
        }
        v3Var.getClass();
        ne<Breadcrumb> neVar = v3Var.f23425e;
        if (neVar.f22940a.get(neVar.f22942c) != null) {
            neVar.f22941b = (neVar.f22941b + 1) % 50;
        }
        neVar.f22940a.set(neVar.f22942c, breadcrumb);
        neVar.f22942c = (neVar.f22942c + 1) % 50;
        int i10 = neVar.f22943d;
        if (i10 != 50) {
            neVar.f22943d = i10 + 1;
        }
    }
}
