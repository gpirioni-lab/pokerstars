package rb;

import android.content.ContentValues;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0014\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¨\u0006\t"}, d2 = {"Landroid/content/SharedPreferences$Editor;", "", "key", "", "value", "b", "Landroid/content/ContentValues;", "contentValues", "a", "messaging_release"}, k = 2, mv = {1, 6, 0})
public final class c {
    @NotNull
    public static final SharedPreferences.Editor a(@NotNull SharedPreferences.Editor editor, @NotNull ContentValues contentValues) {
        for (Map.Entry entry : contentValues.valueSet()) {
            b(editor, (String) entry.getKey(), entry.getValue());
        }
        return editor;
    }

    @NotNull
    public static final SharedPreferences.Editor b(@NotNull SharedPreferences.Editor editor, @NotNull String str, Object obj) {
        if (obj == null) {
            editor.remove(str);
        } else if (obj instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Integer) {
            editor.putInt(str, ((Number) obj).intValue());
        } else if (obj instanceof Long) {
            editor.putLong(str, ((Number) obj).longValue());
        } else if (obj instanceof Float) {
            editor.putFloat(str, ((Number) obj).floatValue());
        } else if (obj instanceof String) {
            editor.putString(str, (String) obj);
        } else if (obj instanceof Set) {
            Iterable<Object> iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(s.u(iterable, 10));
            for (Object valueOf : iterable) {
                arrayList.add(String.valueOf(valueOf));
            }
            editor.putStringSet(str, z.X0(arrayList));
        } else {
            throw new UnsupportedOperationException();
        }
        return editor;
    }
}
