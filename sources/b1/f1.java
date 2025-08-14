package b1;

import android.graphics.Rect;
import android.util.Size;
import java.util.Comparator;

public final /* synthetic */ class f1 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Rect f7805a;

    public /* synthetic */ f1(Rect rect) {
        this.f7805a = rect;
    }

    public final int compare(Object obj, Object obj2) {
        return g1.o0(this.f7805a, (Size) obj, (Size) obj2);
    }
}
