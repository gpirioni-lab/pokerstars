package ap;

import com.google.firebase.analytics.FirebaseAnalytics;
import zo.c;

public class b implements a {
    public boolean a(String str, c cVar) {
        String b10 = cVar.b(FirebaseAnalytics.Param.DESTINATION);
        if (b10 == null) {
            return false;
        }
        return str.equals(b10);
    }
}
