package com.pokerstars.mf;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

public final class s8 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final s8 f31657a = new s8();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f31658b;

    private s8() {
    }

    private final SharedPreferences a(Context context) {
        return context.getSharedPreferences("update_preferences", 0);
    }

    public static final boolean d(Context context) {
        if (context == null || r8.b(f31657a.b(context)) == 0) {
            return false;
        }
        return true;
    }

    public static final void f(@NotNull Context context, @NotNull JsonObject jsonObject) {
        f31657a.a(context).edit().putString("KEY_UPDATE_PAYLOAD", jsonObject.toString()).putInt("KEY_UPDATE_PAYLOAD_APP_VERSION", w.f31748c.i()).apply();
    }

    public final JsonObject b(@NotNull Context context) {
        SharedPreferences a10 = a(context);
        JsonObject jsonObject = null;
        if (a10.getInt("KEY_UPDATE_PAYLOAD_APP_VERSION", 0) == w.f31748c.i()) {
            String string = a10.getString("KEY_UPDATE_PAYLOAD", (String) null);
            if (string != null) {
                jsonObject = w1.G(string);
            }
        } else {
            a(context).edit().remove("KEY_UPDATE_PAYLOAD").remove("KEY_UPDATE_PAYLOAD_APP_VERSION").apply();
        }
        if (jsonObject != null) {
            r8.h(jsonObject);
        }
        return jsonObject;
    }

    public final boolean c() {
        return f31658b;
    }

    public final void e() {
        f31658b = true;
    }
}
