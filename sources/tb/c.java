package tb;

import android.content.ContentValues;
import android.content.SharedPreferences;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b#\u0010$J\u0012\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u0002H\u0016J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016J(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00032\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u000bH\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\rH\u0016J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u000fH\u0016J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0011H\u0016J\u0011\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Ltb/c;", "Landroid/content/SharedPreferences;", "", "", "getAll", "key", "defValue", "getString", "", "defValues", "getStringSet", "", "getInt", "", "getLong", "", "getFloat", "", "getBoolean", "contains", "Landroid/content/SharedPreferences$Editor;", "edit", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "listener", "", "registerOnSharedPreferenceChangeListener", "unregisterOnSharedPreferenceChangeListener", "Ltb/b;", "a", "Ltb/b;", "editorHelper", "Ltb/d;", "b", "Ltb/d;", "valueReader", "<init>", "(Ltb/b;Ltb/d;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class c implements SharedPreferences {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f28385a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d f28386b;

    public c(@NotNull b bVar, @NotNull d dVar) {
        this.f28385a = bVar;
        this.f28386b = dVar;
    }

    public boolean contains(@NotNull String str) {
        return this.f28386b.b(str);
    }

    @NotNull
    public SharedPreferences.Editor edit() {
        return new a(new ContentValues(), this.f28385a);
    }

    @NotNull
    public Map<String, ?> getAll() {
        return this.f28386b.c();
    }

    public boolean getBoolean(@NotNull String str, boolean z10) {
        return ((Boolean) this.f28386b.a(str, Boolean.valueOf(z10))).booleanValue();
    }

    public float getFloat(@NotNull String str, float f10) {
        return ((Number) this.f28386b.a(str, Float.valueOf(f10))).floatValue();
    }

    public int getInt(@NotNull String str, int i10) {
        return ((Number) this.f28386b.a(str, Integer.valueOf(i10))).intValue();
    }

    public long getLong(@NotNull String str, long j10) {
        return ((Number) this.f28386b.a(str, Long.valueOf(j10))).longValue();
    }

    public String getString(@NotNull String str, String str2) {
        return (String) this.f28386b.a(str, str2);
    }

    public Set<String> getStringSet(@NotNull String str, Set<String> set) {
        return (Set) this.f28386b.a(str, set);
    }

    public void registerOnSharedPreferenceChangeListener(@NotNull SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    public void unregisterOnSharedPreferenceChangeListener(@NotNull SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }
}
