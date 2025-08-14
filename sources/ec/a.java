package ec;

import android.content.Context;
import androidx.annotation.Nullable;
import bc.c;
import dc.b;
import java.util.List;

public class a {
    public static void a(Context context, @Nullable List<c> list, b bVar, fc.a aVar) {
        b(context, list, bVar, (k7.a) null, aVar);
    }

    public static void b(Context context, @Nullable List<c> list, b bVar, k7.a aVar, fc.a aVar2) {
        wb.b bVar2 = wb.b.f28574a;
        if (!bVar2.d()) {
            u7.c.f17176a.p("LivepersonMonitoring", "getEngagement: not initialized");
            if (aVar2 != null) {
                aVar2.c(fc.c.NOT_INITIALIZED, (Exception) null);
            }
        } else if (context == null) {
            u7.c.f17176a.p("LivepersonMonitoring", "Context is null. Aborting.");
            if (aVar2 != null) {
                aVar2.c(fc.c.PARAMETER_MISSING, new Exception("Context parameter is missing"));
            }
        } else {
            bVar2.a(context, list, bVar, aVar, aVar2);
        }
    }
}
