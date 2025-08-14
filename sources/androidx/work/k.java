package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public abstract class k {

    class a extends k {
        a() {
        }

        @Nullable
        public j a(@NonNull String str) {
            return null;
        }
    }

    @NonNull
    public static k c() {
        return new a();
    }

    @Nullable
    public abstract j a(@NonNull String str);

    @Nullable
    public final j b(@NonNull String str) {
        j a10 = a(str);
        if (a10 == null) {
            return j.a(str);
        }
        return a10;
    }
}
