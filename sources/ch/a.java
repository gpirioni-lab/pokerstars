package ch;

import com.sumsub.sns.core.analytics.l;

public final /* synthetic */ class a {
    public static /* synthetic */ void a(l lVar, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            lVar.a(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: send");
    }
}
