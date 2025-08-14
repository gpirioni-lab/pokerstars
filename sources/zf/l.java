package zf;

import ag.q;
import androidx.annotation.NonNull;
import com.urbanairship.util.Attributes;
import ld.f0;
import we.p1;

public class l implements o {
    @NonNull
    public String getKey() {
        return "system";
    }

    public boolean staticTransformer() {
        return true;
    }

    @NonNull
    public String transform(@NonNull String str) {
        str.hashCode();
        if (!str.equals(Attributes.COUNTRY)) {
            return str;
        }
        String o10 = q.o(f0.y0());
        if (p1.u(o10)) {
            return o10;
        }
        return str;
    }
}
