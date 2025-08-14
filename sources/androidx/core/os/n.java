package androidx.core.os;

import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;

@RequiresApi
final class n implements m {

    /* renamed from: a  reason: collision with root package name */
    private final LocaleList f4554a;

    n(Object obj) {
        this.f4554a = (LocaleList) obj;
    }

    public String a() {
        return this.f4554a.toLanguageTags();
    }

    public Object b() {
        return this.f4554a;
    }

    @Nullable
    public Locale c(@NonNull String[] strArr) {
        return this.f4554a.getFirstMatch(strArr);
    }

    public boolean equals(Object obj) {
        return this.f4554a.equals(((m) obj).b());
    }

    public Locale get(int i10) {
        return this.f4554a.get(i10);
    }

    public int hashCode() {
        return this.f4554a.hashCode();
    }

    public boolean isEmpty() {
        return this.f4554a.isEmpty();
    }

    public int size() {
        return this.f4554a.size();
    }

    public String toString() {
        return this.f4554a.toString();
    }
}
