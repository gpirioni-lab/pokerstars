package tb;

import android.content.ContentValues;
import android.content.SharedPreferences;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u001c\u0010\u0005\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016J\"\u0010\b\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0016J\u001a\u0010\n\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\tH\u0016J\u001a\u0010\f\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u000bH\u0016J\u001a\u0010\u000e\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\rH\u0016J\u001a\u0010\u0010\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0012\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Ltb/a;", "Landroid/content/SharedPreferences$Editor;", "", "key", "value", "putString", "", "values", "putStringSet", "", "putInt", "", "putLong", "", "putFloat", "", "putBoolean", "remove", "clear", "commit", "", "apply", "Landroid/content/ContentValues;", "a", "Landroid/content/ContentValues;", "contentValues", "Ltb/b;", "b", "Ltb/b;", "editorHelper", "<init>", "(Landroid/content/ContentValues;Ltb/b;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class a implements SharedPreferences.Editor {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ContentValues f28383a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b f28384b;

    public a(@NotNull ContentValues contentValues, @NotNull b bVar) {
        this.f28383a = contentValues;
        this.f28384b = bVar;
    }

    public void apply() {
        this.f28384b.b(this.f28383a);
    }

    @NotNull
    public SharedPreferences.Editor clear() {
        this.f28384b.clear();
        return this;
    }

    public boolean commit() {
        return this.f28384b.a(this.f28383a);
    }

    @NotNull
    public SharedPreferences.Editor putBoolean(String str, boolean z10) {
        this.f28383a.put(str, Boolean.valueOf(z10));
        return this;
    }

    @NotNull
    public SharedPreferences.Editor putFloat(String str, float f10) {
        this.f28383a.put(str, Float.valueOf(f10));
        return this;
    }

    @NotNull
    public SharedPreferences.Editor putInt(String str, int i10) {
        this.f28383a.put(str, Integer.valueOf(i10));
        return this;
    }

    @NotNull
    public SharedPreferences.Editor putLong(String str, long j10) {
        this.f28383a.put(str, Long.valueOf(j10));
        return this;
    }

    @NotNull
    public SharedPreferences.Editor putString(String str, String str2) {
        this.f28383a.put(str, str2);
        return this;
    }

    @NotNull
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        JSONArray jSONArray = new JSONArray();
        if (set != null) {
            for (String put : set) {
                jSONArray.put(put);
            }
        }
        this.f28383a.put(str, jSONArray.toString());
        return this;
    }

    @NotNull
    public SharedPreferences.Editor remove(@NotNull String str) {
        this.f28384b.remove(str);
        return this;
    }
}
