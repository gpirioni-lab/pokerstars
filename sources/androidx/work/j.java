package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7719a = p.i("InputMerger");

    @Nullable
    public static j a(@NonNull String str) {
        try {
            return (j) Class.forName(str).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e10) {
            p e11 = p.e();
            String str2 = f7719a;
            e11.d(str2, "Trouble instantiating + " + str, e10);
            return null;
        }
    }

    @NonNull
    public abstract e b(@NonNull List<e> list);
}
