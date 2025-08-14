package we;

import android.graphics.Color;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;
import ld.j1;
import org.jetbrains.annotations.NotNull;

public final class r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final r f28771a = new r();

    private r() {
    }

    public static /* synthetic */ int c(r rVar, int i10, ArrayList arrayList, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            arrayList = null;
        }
        return rVar.b(i10, arrayList);
    }

    @VisibleForTesting
    public final boolean a(int i10, int i11, int i12) {
        return (((((double) i10) * 0.299d) + (((double) i11) * 0.587d)) + (((double) i12) * 0.114d)) / ((double) 255) > 0.6d;
    }

    public final int b(int i10, ArrayList<Integer> arrayList) {
        int i11 = 0;
        List list = arrayList;
        if (arrayList == null) {
            list = r.m(Integer.valueOf(j1.warning_green), Integer.valueOf(j1.white), Integer.valueOf(j1.starsRed));
        }
        if (i10 >= 1) {
            if (i10 >= 11 && (i10 < 19 || i10 >= 29)) {
                i11 = 2 - (i10 & 1);
            } else {
                i11 = (i10 & 1) + 1;
            }
        }
        return list.get(i11).intValue();
    }

    public final boolean d(int i10) {
        return a(Color.red(i10), Color.green(i10), Color.blue(i10));
    }
}
