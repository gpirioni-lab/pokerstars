package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class u {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Object> f7033a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public View f7034b;

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<n> f7035c = new ArrayList<>();

    @Deprecated
    public u() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f7034b != uVar.f7034b || !this.f7033a.equals(uVar.f7033a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.f7034b.hashCode() * 31) + this.f7033a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f7034b + "\n") + "    values:";
        for (String next : this.f7033a.keySet()) {
            str = str + "    " + next + ": " + this.f7033a.get(next) + "\n";
        }
        return str;
    }

    public u(@NonNull View view) {
        this.f7034b = view;
    }
}
