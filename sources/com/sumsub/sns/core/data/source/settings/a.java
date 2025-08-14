package com.sumsub.sns.core.data.source.settings;

import android.content.SharedPreferences;
import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0007\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0002H\u0016R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/data/source/settings/a;", "Lcom/sumsub/sns/core/data/source/settings/b;", "", "a", "d", "id", "", "c", "b", "", "g", "Ljava/util/UUID;", "e", "f", "type", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "preferences", "<init>", "(Landroid/content/SharedPreferences;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a implements b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SharedPreferences f34472a;

    public a(@NotNull SharedPreferences sharedPreferences) {
        this.f34472a = sharedPreferences;
    }

    @NotNull
    public String a() {
        String string = this.f34472a.getString("device_id", (String) null);
        if (string == null || string.length() == 0) {
            string = UUID.randomUUID().toString();
        }
        SharedPreferences.Editor edit = this.f34472a.edit();
        edit.putString("device_id", string);
        edit.commit();
        return string;
    }

    public void b(String str) {
        SharedPreferences.Editor edit = this.f34472a.edit();
        edit.putString("key_external_id", str);
        edit.commit();
    }

    public void c(@NotNull String str) {
        SharedPreferences.Editor edit = this.f34472a.edit();
        edit.putString("applicant_id", str);
        edit.commit();
    }

    @NotNull
    public String d() {
        String string = this.f34472a.getString("applicant_id", "");
        return string == null ? "" : string;
    }

    public UUID e() {
        try {
            return UUID.fromString(this.f34472a.getString("key_session_id", ""));
        } catch (Throwable unused) {
            return null;
        }
    }

    @NotNull
    public String f() {
        return this.f34472a.getString("key_network_type", "");
    }

    public void g() {
        SharedPreferences.Editor edit = this.f34472a.edit();
        edit.putBoolean("dont_show_settings_dialog", true);
        edit.commit();
    }

    public boolean c() {
        return this.f34472a.getBoolean("dont_show_settings_dialog", false);
    }

    public void a(@NotNull UUID uuid) {
        SharedPreferences.Editor edit = this.f34472a.edit();
        edit.putString("key_session_id", uuid.toString());
        edit.commit();
    }

    public void a(@NotNull String str) {
        SharedPreferences.Editor edit = this.f34472a.edit();
        edit.putString("key_network_type", str);
        edit.commit();
    }
}
