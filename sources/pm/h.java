package pm;

import java.util.Comparator;
import pl.e;
import pl.e1;
import pl.l;
import pl.m;
import pl.u0;
import pl.y;

public class h implements Comparator<m> {

    /* renamed from: a  reason: collision with root package name */
    public static final h f45577a = new h();

    private h() {
    }

    private static Integer b(m mVar, m mVar2) {
        int c10 = c(mVar2) - c(mVar);
        if (c10 != 0) {
            return Integer.valueOf(c10);
        }
        if (e.B(mVar) && e.B(mVar2)) {
            return 0;
        }
        int d10 = mVar.getName().compareTo(mVar2.getName());
        if (d10 != 0) {
            return Integer.valueOf(d10);
        }
        return null;
    }

    private static int c(m mVar) {
        if (e.B(mVar)) {
            return 8;
        }
        if (mVar instanceof l) {
            return 7;
        }
        if (mVar instanceof u0) {
            if (((u0) mVar).L() == null) {
                return 6;
            }
            return 5;
        } else if (mVar instanceof y) {
            if (((y) mVar).L() == null) {
                return 4;
            }
            return 3;
        } else if (mVar instanceof e) {
            return 2;
        } else {
            if (mVar instanceof e1) {
                return 1;
            }
            return 0;
        }
    }

    /* renamed from: a */
    public int compare(m mVar, m mVar2) {
        Integer b10 = b(mVar, mVar2);
        if (b10 != null) {
            return b10.intValue();
        }
        return 0;
    }
}
