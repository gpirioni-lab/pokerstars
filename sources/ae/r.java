package ae;

import android.view.View;
import android.widget.TableLayout;
import androidx.annotation.NonNull;
import j3.a;

public final class r implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TableLayout f20110a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TableLayout f20111b;

    private r(@NonNull TableLayout tableLayout, @NonNull TableLayout tableLayout2) {
        this.f20110a = tableLayout;
        this.f20111b = tableLayout2;
    }

    @NonNull
    public static r a(@NonNull View view) {
        if (view != null) {
            TableLayout tableLayout = (TableLayout) view;
            return new r(tableLayout, tableLayout);
        }
        throw new NullPointerException("rootView");
    }
}
