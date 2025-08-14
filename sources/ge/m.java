package ge;

import android.content.Intent;
import android.view.View;
import com.pokerstars.mpbba.api.Navigator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public interface m {

    public static final class a {
        public static /* synthetic */ void a(m mVar, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    onCompletedListener = null;
                }
                mVar.b(onCompletedListener);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismiss");
        }
    }

    void a(String str);

    void b(Navigator.OnCompletedListener onCompletedListener);

    void c(View view, boolean z10);

    void d();

    void e(boolean z10);

    void f(String str);

    void g(@NotNull List<String> list);

    void h(@NotNull Intent intent);

    void i(boolean z10);

    void j();

    void k(boolean z10);

    void updateNavigationElements();
}
