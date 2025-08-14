package ge;

import android.view.View;
import com.pokerstars.mpbba.api.Navigator;

public interface f {

    public static final class a {
        public static /* synthetic */ void a(f fVar, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    onCompletedListener = null;
                }
                fVar.b(onCompletedListener);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismiss");
        }
    }

    void a(String str);

    void b(Navigator.OnCompletedListener onCompletedListener);

    void c(View view, boolean z10);

    void e(boolean z10);

    void e0();

    void f0(boolean z10);

    void i(boolean z10);

    void l(Integer num);

    void updateNavigationElements();
}
