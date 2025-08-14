package androidx.appcompat.app;

import androidx.annotation.RequiresApi;
import androidx.core.os.k;
import java.util.LinkedHashSet;
import java.util.Locale;

@RequiresApi
final class t {
    private static k a(k kVar, k kVar2) {
        Locale locale;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i10 = 0; i10 < kVar.h() + kVar2.h(); i10++) {
            if (i10 < kVar.h()) {
                locale = kVar.d(i10);
            } else {
                locale = kVar2.d(i10 - kVar.h());
            }
            if (locale != null) {
                linkedHashSet.add(locale);
            }
        }
        return k.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static k b(k kVar, k kVar2) {
        if (kVar == null || kVar.g()) {
            return k.e();
        }
        return a(kVar, kVar2);
    }
}
