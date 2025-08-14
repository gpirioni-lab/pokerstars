package bj;

import android.content.Context;
import android.text.Spanned;
import androidx.annotation.NonNull;

public abstract class e {

    public interface a {
        @NonNull
        a a(@NonNull i iVar);

        @NonNull
        e build();
    }

    public interface b {
    }

    @NonNull
    public static a a(@NonNull Context context) {
        return new f(context).a(cj.a.h());
    }

    @NonNull
    public abstract Spanned b(@NonNull String str);
}
