package com.plaid.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.plaid.internal.xd;
import com.plaid.link.configuration.PlaidEnvironment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class gc implements s3 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f22212a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final m f22213b = o.a(new a(this));

    public static final class a extends t implements Function0<SharedPreferences> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gc f22214a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(gc gcVar) {
            super(0);
            this.f22214a = gcVar;
        }

        public Object invoke() {
            return this.f22214a.f22212a.getApplicationContext().getSharedPreferences("plaid_environment_values", 0);
        }
    }

    public gc(@NotNull Context context) {
        this.f22212a = context;
    }

    @NotNull
    public String a() {
        return b().name();
    }

    @NotNull
    public final PlaidEnvironment b() {
        String json = PlaidEnvironment.SANDBOX.getJson();
        String string = ((SharedPreferences) this.f22213b.getValue()).getString("plaid_environment", json);
        if (string != null) {
            json = string;
        }
        try {
            return PlaidEnvironment.Companion.fromJson(json);
        } catch (Exception e10) {
            xd.a.b(xd.f23627a, Intrinsics.i("Unknown value was stored in shared prefs: ", json), new Object[]{e10}, false, 4);
            return PlaidEnvironment.SANDBOX;
        }
    }

    @NotNull
    public final String c() {
        int i10 = fc.f22162a[b().ordinal()];
        if (i10 == 1) {
            return "https://production.plaid.com/";
        }
        if (i10 == 2) {
            return "https://development.plaid.com/";
        }
        if (i10 != 3) {
            return "https://production.plaid.com/";
        }
        return "https://sandbox.plaid.com/";
    }
}
