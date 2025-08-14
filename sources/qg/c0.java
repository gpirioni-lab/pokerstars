package qg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;

public class c0 implements d0 {

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, p> f39507a = new HashMap<>();

    @Nullable
    public o a(@NonNull String str) {
        p c10 = c(str);
        if (c10 == null) {
            return null;
        }
        return c10.a();
    }

    @NonNull
    public synchronized d0 b() {
        c0 c0Var;
        c0Var = new c0();
        c0Var.f39507a = new HashMap<>(this.f39507a);
        return c0Var;
    }

    @Nullable
    public synchronized p c(@NonNull String str) {
        return this.f39507a.get(str);
    }

    public synchronized void d(@NonNull String str, @NonNull p pVar) {
        this.f39507a.put(str, pVar);
    }

    public void e(@NonNull String str) {
        this.f39507a.remove(str);
    }
}
