package n7;

import com.liveperson.infra.i;
import s9.m;

public class e {
    public static String a(m mVar, String str) {
        if (mVar == m.VERSION_1) {
            return i.instance.getDBEncryptionService().e(str);
        }
        return str;
    }

    public static String b(m mVar, String str) {
        if (mVar == m.VERSION_1) {
            return i.instance.getDBEncryptionService().h(str);
        }
        return str;
    }
}
